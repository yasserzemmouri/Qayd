package com.yasser.qayd.ledgers.accounts.domain;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * AccountType
 */
@Getter
@RequiredArgsConstructor
public enum AccountType {
  ASSET(NormalBalance.DEBIT),
  EXPENSE(NormalBalance.DEBIT),
  LIABILITY(NormalBalance.CREDIT),
  EQUITY(NormalBalance.CREDIT),
  REVENUE(NormalBalance.CREDIT);

  private final NormalBalance normalBalance;
}
