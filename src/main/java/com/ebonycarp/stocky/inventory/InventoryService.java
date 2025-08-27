package com.ebonycarp.stocky.inventory;

import com.ebonycarp.stocky.dto.Inventory;
import com.ebonycarp.stocky.dto.Tag;
import com.ebonycarp.stocky.inventory.internal.InventoryInternalService;
import com.ebonycarp.stocky.tag.TagService;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Random;

@Service
@Slf4j
@AllArgsConstructor
public class InventoryService {


    private final TagService tagService;
    private final InventoryInternalService inventoryInternalService;
    private final ApplicationEventPublisher events;

    @PostConstruct
    public void initData() {
        Random random = new Random();
        // Create 5 random tags
        List<Tag> tags = List.of(
                new Tag(null, "TagA", "Description A"),
                new Tag(null, "TagB", "Description B"),
                new Tag(null, "TagC", "Description C"),
                new Tag(null, "TagD", "Description D"),
                new Tag(null, "TagE", "Description E")
        );
//        events.publishEvent(tags);
        List<Tag> allTags = tagService.createTag(tags);

        // Create 5 random inventory items, each with random tags
        for (int i = 1; i <= 5; i++) {
            Inventory inv = new Inventory();
            inv.setId(null);
            inv.setName("Item" + i);
            inv.setUnit("pcs");
            inv.setQuantity(BigDecimal.valueOf(random.nextInt(100) + 1));
            inv.setDescription("Random item " + i);
            inv.setTags(new HashSet<>(List.of(
                    allTags.get(random.nextInt(allTags.size()))
            )));
            log.info("Publishing inventory item: {}", inv);
            inventoryInternalService.addInventoryItem(inv);

//            NewInventory newInventory = new NewInventory(this, inv);
//            events.publishEvent(newInventory);
            // Seeing how it used, event should be very very business domain specific. unless
            // Dalam konteks ini, inventory perlu di publish jika. Ada kegiatan BUY atau SELL
        }
    }

/*
////    Synchronous version of event listerner
//    @Override
//    public void onApplicationEvent(NewInventory event) {
//        Inventory inventory = event.getInventory();
//        // Simulate some processing delay
//        try {
//            Thread.sleep(1000); // Simulate processing time
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//            log.error("Thread was interrupted", e);
//        }
//        log.info("Received inventory event: {}", inventory);
//        addInventoryItem(inventory);
//    }

//    Asynchronous version of event listener, that somehow doesn't work
//    @TransactionalEventListener
//    @Async
//    @Override
//    public void onApplicationEvent(@NotNull NewInventory event) {
//        // Simulate some processing delay
//        log.info("New inventory event received: {}", event);
//        try {
//            Thread.sleep(1000); // Simulate processing time
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//            log.error("Thread was interrupted", e);
//        }
//        inventoryInternalService.addInventoryItem(event.getInventory());
//    }

//    @TransactionalEventListener
//    @Async
//    @Override
//    public void onApplicationEvent(@NotNull UpdateInventory event) {
//        // Simulate some processing delay
//        log.info("Update inventory event received: {}", event);
//        try {
//            Thread.sleep(1000); // Simulate processing time
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//            log.error("Thread was interrupted", e);
//        }
//        inventoryInternalService.addInventoryItem(event.getInventory());
//    }

*/

    public void createItem(@NotNull Inventory inventory) {
        log.info("Add new inventory item to warehouse: {}", inventory);
        inventoryInternalService.addInventoryItem(inventory);
    }

    public void increaseInventoryItemQuantity(Long id, BigDecimal quantity) {
        Inventory inventory = inventoryInternalService.getOneInventoryItem(id);
        if (inventory == null) {
            log.warn("Inventory item with ID {} not found", id);
            return;
        }
        inventory.setQuantity(inventory.getQuantity().add(quantity));
        log.info("Add inventory item quantity for ID {} by {}", id, quantity);
        inventoryInternalService.updateInventoryItem(inventory);
    }

    public void reduceInventoryItemQuantity(Long id, BigDecimal quantity) {
        Inventory inventory = inventoryInternalService.getOneInventoryItem(id);
        if (inventory == null) {
            log.warn("Inventory item with ID {} not found", id);
            return;
        }
        inventory.setQuantity(inventory.getQuantity().subtract(quantity));
        log.info("Reduced inventory item quantity for ID {} by {}", id, quantity);
        inventoryInternalService.updateInventoryItem(inventory);
    }

    public Inventory getReferenceById(Long id) {
        return inventoryInternalService.getReferenceById(id);
    }


}
