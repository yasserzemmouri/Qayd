package com.yasser.qayd.ledgers.accounts.domain;

import lombok.NonNull;

public record AccountCode(@NonNull String value) {
    public AccountCode {
        if (!value.matches("\\d{3,10}"))
            throw new IllegalArgumentException("Account code must be 3-10 digits: " + value);
    }
}
