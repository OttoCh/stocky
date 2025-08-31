//package com.ebonycarp.stocky.inventory.listener;
//
//import com.ebonycarp.stocky.events.NewItemAddedToInventory;
//import com.ebonycarp.stocky.inventory.InventoryExternalService;
//import lombok.AllArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.jetbrains.annotations.NotNull;
//import org.springframework.context.ApplicationListener;
//import org.springframework.scheduling.annotation.Async;
//import org.springframework.stereotype.Component;
//import org.springframework.transaction.event.TransactionalEventListener;
//
//@Component
//@AllArgsConstructor
//@Slf4j
//class NewItemAddedToInventoryEventHandler implements ApplicationListener<NewItemAddedToInventory> {
//
//    private final InventoryExternalService inventoryExternalService;
//
//    @TransactionalEventListener
//    @Async
//    @Override
//    public void onApplicationEvent(@NotNull NewItemAddedToInventory event) {
//        log.info("Event - New Item Added to Inventory: {}", event.getInventoryId());
//        inventoryExternalService.increaseInventoryItemQuantity(event.getInventoryId(), event.getQuantity());
//    }
//
//}