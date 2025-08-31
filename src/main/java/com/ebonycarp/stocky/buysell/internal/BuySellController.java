package com.ebonycarp.stocky.buysell.internal;

import com.ebonycarp.stocky.buysell.BuySellExternalDTO;
import com.ebonycarp.stocky.buysell.BuySellExternalService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@Slf4j
@RequestMapping("transaction")
public class BuySellController {

    private final BuySellExternalService buySellExternalService;

    @GetMapping("/init")
    public void triggerInitData() {
        buySellExternalService.initData();
    }


    @PostMapping(value = "/v1/create", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> createNewTransaction(@RequestBody BuySellExternalDTO buySellExternalDTO) {
        log.info("Create new transaction: {}", buySellExternalDTO);
        buySellExternalService.createNewTransaction(buySellExternalDTO);
        return new ResponseEntity<>(null, HttpStatus.OK);
    }


}
