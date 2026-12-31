package com.yasser.qayd.ledgers.accounts.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Currency;

import com.yasser.qayd.shared.AggregateRoot;

import jakarta.annotation.Nonnull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

/**
 * Account
 */
@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public final class Account extends AggregateRoot{
  @EqualsAndHashCode.Include
  @Nonnull private final AccountId id;
  @Nonnull private final AccountCode code;
  @Nonnull private final AccountType type;
  @Nonnull private final Currency currency;
  @Nonnull private String name;
  @Nonnull private AccountStatus status;

  public static Account open(AccountCode code, String name, AccountType type, Currency currency, Instant now) {
    Account newAccount = new Account( AccountId.newId(), code, type, currency, validName(name), AccountStatus.ACTIVE);
    newAccount.raise(new AccountOpened(newAccount.id.value(), newAccount.code.value(), newAccount.name, newAccount.type.name(), newAccount.currency.getCurrencyCode(), now));
    return newAccount;
  }

  public static Account restore(AccountId id, AccountCode code, AccountType type, Currency currency, String name, AccountStatus status) {
      return new Account(id, code, type, currency, name, status);
  }

  public void rename(String name) {
    ensureActive();
    this.name = validName(name);
  }

  public void close(@Nonnull BigDecimal currentBalance, Instant now) {
    ensureActive();
    if (currentBalance.signum() != 0) {
        throw new AccountException("Cannot close an account with a non-zero balance");
    }
    this.status = AccountStatus.CLOSED;
    raise(new AccountClosed(id.value(), now));
  }

  /** Call before posting a journal line to this account. */
  public void ensureCanPost(Currency postingCurrency) {
      ensureActive();
      if (!currency.equals(postingCurrency))
          throw new AccountException("Account %s only accepts %s"
                  .formatted(code.value(), currency.getCurrencyCode()));
  }

  private void ensureActive() {
    if (status != AccountStatus.ACTIVE)
      throw new AccountException("Account %s is closed".formatted(code.value()));
  }

  private static String validName(String name) {
    if (name == null || name.isBlank()) {
      throw new AccountException("Account name is required");
    }

    return name.trim();
  }
}
