package com.ebonycarp.stocky.inventory;

import com.ebonycarp.stocky.buysell.BuySellExternalDTO;

public interface InventoryExternalAPI {

    InventoryDTO addNewInventory(InventoryDTO newInventory);
    void handleNewTransaction(BuySellExternalDTO newTransaction);

}
