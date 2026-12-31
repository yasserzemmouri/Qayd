package com.yasser.qayd.shared;

import java.time.Instant;

/**
 * DomainEvent
 */
public interface DomainEvent {
  Instant occurredAt();
}
