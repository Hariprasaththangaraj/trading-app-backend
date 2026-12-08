package com.trading.app.optionchain;

import com.trading.app.brokerConfig.service.BrokerService;
import com.trading.app.optionchain.model.OptionChain;
import com.trading.app.optionchain.model.OptionChainResponse;
import com.trading.app.optionchain.service.OptionsGammaScanner;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/optionChain")
public class OptionChainController {

    @Autowired
    BrokerService brokerService;

    @Autowired
    OptionsGammaScanner optionsGammaScanner;

    @PostMapping("/getUnderlying")
    public  ResponseEntity<OptionChainResponse> getUnderLaying(@RequestBody  OptionChain optionChain) {
        OptionChainResponse response = optionsGammaScanner.getUnderLyingoptionChain(optionChain);
        return ResponseEntity.ok(response);
    }



}