
package com.trading.app.optionchain.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class OptionChainResponse {

    private String status;
    private String message;
    private List<Result> result;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<Result> getResult() {
        return result;
    }

    public void setResult(List<Result> result) {
        this.result = result;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Result {

        private List<String> list_underlying;

        public List<String> getList_underlying() {
            return list_underlying;
        }

        public void setList_underlying(List<String> list_underlying) {
            this.list_underlying = list_underlying;
        }
    }
}
