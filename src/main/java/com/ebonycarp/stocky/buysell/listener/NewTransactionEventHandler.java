package com.ebonycarp.stocky.buysell.listener;

import com.ebonycarp.stocky.buysell.BuySellExternalService;
import com.ebonycarp.stocky.events.NewTransaction;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@AllArgsConstructor
@Slf4j
public class NewTransactionEventHandler implements ApplicationListener<NewTransaction> {

    @Autowired
    BuySellExternalService buySellExternalService;

    @TransactionalEventListener
    @Async
    @Override
    public void onApplicationEvent(@NotNull NewTransaction event) {
        log.info("Event - New Transaction {}", event.getBuySell());
    }

}
