package com.yasser.qayd.ledgers.accounts.domain;

import java.util.UUID;

import jakarta.annotation.Nonnull;

/**
 * AccountId
 */
public record AccountId(@Nonnull UUID value) {
  public static AccountId newId() {
    return new AccountId(UUID.randomUUID());
  }
}
