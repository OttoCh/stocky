package com.ebonycarp.stocky.inventory.listener;

import com.ebonycarp.stocky.events.NewTransaction;
import com.ebonycarp.stocky.inventory.InventoryExternalAPI;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.context.ApplicationListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@AllArgsConstructor
@Slf4j
public class InventoryNewTransactionEventHandler implements ApplicationListener<NewTransaction> {

    private final InventoryExternalAPI inventoryExternalAPI;

    @TransactionalEventListener
    @Async
    @Override
    public void onApplicationEvent(@NotNull NewTransaction event) {
        log.info("Event - New Transaction {}", event.getBuySell());
        inventoryExternalAPI.handleNewTransaction(event.getBuySell());
    }

}
