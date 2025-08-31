package com.ebonycarp.stocky.inventory;

import com.ebonycarp.stocky.buysell.BuySellExternalDTO;
import com.ebonycarp.stocky.inventory.model.Inventory;

import java.util.List;

public interface InventoryInternalAPI {

    Inventory getById(Long id);
    Inventory getReferenceById(Long id);
    Inventory save(Inventory inventory);
    List<Inventory> findAll();
    Inventory handleNewTransaction(BuySellExternalDTO newTransaction);

}
