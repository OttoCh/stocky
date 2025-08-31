package com.ebonycarp.stocky.inventory;

import com.ebonycarp.stocky.buysell.BuySellExternalDTO;
import com.ebonycarp.stocky.inventory.internal.InventoryInternalService;
import com.ebonycarp.stocky.inventory.model.Inventory;
import com.ebonycarp.stocky.inventory.tag.Tag;
import com.ebonycarp.stocky.inventory.tag.TagService;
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
public class InventoryExternalService implements InventoryExternalAPI{

    private final TagService tagService;
    private final InventoryInternalAPI inventoryInternalService;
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
            inv.setTagId(new HashSet<>(List.of(
                    Integer.valueOf(random.nextInt(allTags.size())).longValue()
            )));
            log.info("Publishing inventory item: {}", inv);
            inventoryInternalService.save(inv);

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
        inventoryInternalService.save(inventory);
    }


    public Inventory getReferenceById(Long id) {
        return inventoryInternalService.getReferenceById(id);
    }

    public InventoryDTO addNewInventory(InventoryDTO newInventory) {
        log.info("[EXTERNAL] Add new inventory item to warehouse: {}", newInventory);
        Inventory inventory = inventoryInternalService.save(Inventory.convert(newInventory));
        return Inventory.convert(inventory);
    }

    public void handleNewTransaction(BuySellExternalDTO buySellExternalDTO) {
        log.info("[EXTERNAL] Handle new transaction {}", buySellExternalDTO);
        inventoryInternalService.handleNewTransaction(buySellExternalDTO);
    }



}
