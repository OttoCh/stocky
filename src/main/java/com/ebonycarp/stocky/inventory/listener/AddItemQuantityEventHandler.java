//package com.ebonycarp.stocky.inventory.listener;
//
//
//import com.ebonycarp.stocky.events.AddItemQuantity;
//import com.ebonycarp.stocky.inventory.InventoryExternalAPI;
//import com.ebonycarp.stocky.inventory.InventoryExternalService;
//import lombok.AllArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.jetbrains.annotations.NotNull;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.ApplicationListener;
//import org.springframework.scheduling.annotation.Async;
//import org.springframework.stereotype.Component;
//import org.springframework.transaction.event.TransactionalEventListener;
//
//@Component
//@AllArgsConstructor
//@Slf4j
//public class AddItemQuantityEventHandler implements ApplicationListener<AddItemQuantity> {
//
//    private final InventoryExternalAPI inventoryExternalAPI;
//
//    @TransactionalEventListener
//    @Async
//    @Override
//    public void onApplicationEvent(@NotNull AddItemQuantity event) {
//        log.info("Event - Add Quantity to Inventory: {}", event.getInventoryId());
//        inventoryExternalAPI (event.getInventoryId(), event.getQuantity());
//    }
//
//}
