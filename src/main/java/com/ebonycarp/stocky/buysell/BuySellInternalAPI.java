package com.ebonycarp.stocky.buysell;

import com.ebonycarp.stocky.buysell.model.BuySell;

import java.util.List;

public interface BuySellInternalAPI {

    BuySell getById(Long id);
    void deleteById(Long id);
    BuySell getReferenceById(Long id);
    BuySell save(BuySell buySell);
    List<BuySell> findAll();

    BuySell createNewTransaction(BuySell buySell);

}
