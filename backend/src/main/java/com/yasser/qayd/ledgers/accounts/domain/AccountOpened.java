package com.yasser.qayd.ledgers.accounts.domain;

import com.yasser.qayd.shared.DomainEvent;

import java.time.Instant;
import java.util.UUID;

public record AccountOpened(UUID accountId, String code, String name, String type,
                            String currency, Instant occurredAt) implements DomainEvent {}
