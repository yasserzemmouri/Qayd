package com.yasser.qayd.ledgers.accounts.domain;

import java.time.Instant;
import java.util.UUID;

import com.yasser.qayd.shared.DomainEvent;

public record AccountClosed(
  UUID accountId,
  Instant occurredAt) implements DomainEvent {}
