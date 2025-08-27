package com.ebonycarp.stocky.inventory.events;

import com.ebonycarp.stocky.inventory.InventoryService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

import java.math.BigDecimal;

public class AddItemQuantity extends ApplicationEvent  {

    @Getter
    private Long inventoryId;
    @Getter
    private BigDecimal quantity;

    public AddItemQuantity(Object source, Long inventoryId, BigDecimal quantity ) {
        super(source);
        this.inventoryId = inventoryId;
        this.quantity = quantity;

        var abc = 1;
    }

}

@Component
@AllArgsConstructor
@Slf4j
class AddItemQuantityEventHandler implements ApplicationListener<AddItemQuantity> {

    @Autowired
    InventoryService inventoryService;

    @TransactionalEventListener
    @Async
    @Override
    public void onApplicationEvent(@NotNull AddItemQuantity event) {
        log.info("Event - Add Quantity to Inventory: {}", event.getInventoryId());
        inventoryService.increaseInventoryItemQuantity(event.getInventoryId(), event.getQuantity());
    }

}
