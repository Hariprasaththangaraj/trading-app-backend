package com.trading.app.optionchain.service.Impl;

import com.trading.app.brokerConfig.service.impl.AliceBlueSessionStore;
import com.trading.app.brokerConfig.util.Constant;
import com.trading.app.optionchain.model.OptionChain;
import com.trading.app.optionchain.model.OptionChainResponse;
import com.trading.app.optionchain.service.OptionsGammaScanner;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class OptionsGammaScannerImpl implements OptionsGammaScanner {

    private final AliceBlueSessionStore aliceBlueSessionStore;
    private final RestTemplate restTemplate;

    public OptionsGammaScannerImpl(
            AliceBlueSessionStore aliceBlueSessionStore,
            RestTemplate restTemplate) {
        this.aliceBlueSessionStore = aliceBlueSessionStore;
        this.restTemplate = restTemplate;
    }


    @Override
    public OptionChainResponse getUnderLyingoptionChain(
            OptionChain optionChain) {

        if (optionChain == null ||
                optionChain.getExch() == null ||
                optionChain.getExch().isBlank()) {
            throw new IllegalArgumentException("Exchange is required");
        }

        String sessionToken = aliceBlueSessionStore.getSessionToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(java.util.List.of(MediaType.APPLICATION_JSON));

        // sessionToken must contain the complete Alice Blue auth value
        headers.setBearerAuth(sessionToken);

        Map<String, String> requestBody =
                Map.of("exch", optionChain.getExch());

        HttpEntity<Map<String, String>> entity =
                new HttpEntity<>(requestBody, headers);

        ResponseEntity<OptionChainResponse> response =
                restTemplate.exchange(
                        Constant.BASE_URL +
                                "/obrest/optionChain/getUnderlying",
                        HttpMethod.POST,
                        entity,
                        OptionChainResponse.class
                );

        return response.getBody();
    }
}
