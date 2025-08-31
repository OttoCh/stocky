package com.ebonycarp.stocky.events;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.math.BigDecimal;

public class NewItemAddedToInventory extends ApplicationEvent  {

    @Getter
    private Long inventoryId;
    @Getter
    private BigDecimal quantity;

    public NewItemAddedToInventory(Object source, Long inventoryId, BigDecimal quantity ) {
        super(source);
        this.inventoryId = inventoryId;
        this.quantity = quantity;
    }

}