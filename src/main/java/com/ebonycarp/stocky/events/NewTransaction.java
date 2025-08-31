package com.ebonycarp.stocky.events;

import com.ebonycarp.stocky.buysell.BuySellExternalDTO;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

public class NewTransaction extends ApplicationEvent {

    @Getter
    private BuySellExternalDTO buySell;

    public NewTransaction(Object source, BuySellExternalDTO buySell) {
        super(source);
        this.buySell = buySell;
    }

}
