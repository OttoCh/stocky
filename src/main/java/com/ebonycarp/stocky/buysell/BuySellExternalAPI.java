package com.ebonycarp.stocky.buysell;

import java.util.List;

public interface BuySellExternalAPI {

    BuySellExternalDTO getById(Long id);
    List<BuySellExternalDTO> findAll();

    BuySellExternalDTO createNewTransaction(BuySellExternalDTO buySell);

}
