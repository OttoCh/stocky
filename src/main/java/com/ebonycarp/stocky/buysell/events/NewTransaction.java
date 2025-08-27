package com.ebonycarp.stocky.buysell.events;

import com.ebonycarp.stocky.buysell.BuySellService;
import com.ebonycarp.stocky.dto.BuySell;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

public class NewTransaction extends ApplicationEvent {

    @Getter
    private BuySell buySell;

    public NewTransaction(Object source, BuySell buySell) {
        super(source);
        this.buySell = buySell;
    }

}

@Component
@AllArgsConstructor
@Slf4j
class NewTransactionEventHandler implements ApplicationListener<NewTransaction> {

    @Autowired
    BuySellService buySellService;

    @TransactionalEventListener
    @Async
    @Override
    public void onApplicationEvent(@NotNull NewTransaction event) {
        log.info("Event - New Transaction {}", event.getBuySell());
    }

}
