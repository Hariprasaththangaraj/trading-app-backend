package com.trading.app.optionchain.service;

import com.trading.app.optionchain.model.OptionChain;
import com.trading.app.optionchain.model.OptionChainResponse;

public interface OptionsGammaScanner {
    OptionChainResponse getUnderLyingoptionChain(OptionChain optionChain);
}
