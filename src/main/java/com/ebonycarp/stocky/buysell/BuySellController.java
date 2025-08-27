package com.ebonycarp.stocky.buysell;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/buysell")
public class BuySellController {

    @Autowired
    BuySellService buySellService;


    @GetMapping("/init")
    public void triggerInitData() {
        buySellService.initData();
    }


}
