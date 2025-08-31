package com.ebonycarp.stocky.events;

import com.ebonycarp.stocky.buysell.BuySellExternalDTO;
import lombok.Getter;

public class UpdateTransaction {

    @Getter
    private BuySellExternalDTO buySell;

    public UpdateTransaction(BuySellExternalDTO buySell) {
        this.buySell = buySell;
    }

}
