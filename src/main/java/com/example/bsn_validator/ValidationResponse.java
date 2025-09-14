package com.example.bsn_validator;


public class ValidationResponse {
    private String bsn;
    private boolean valid;

    public ValidationResponse(String bsn, boolean valid) {
        this.bsn = bsn;
        this.valid = valid;
    }

    public String getBsn() {
        return bsn;
    }

    public boolean isValid() {
        return valid;
    }
}
