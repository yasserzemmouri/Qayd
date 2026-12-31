package com.yasser.qayd.shared;

import java.util.ArrayList;
import java.util.List;

/**
 * AggregateRoot
 */
public abstract class AggregateRoot {
  private final List<DomainEvent> events = new ArrayList<>();

  protected void raise(DomainEvent event) {
    events.add(event);
  }

  public List<DomainEvent> pullEvents() {
    var pulled = List.copyOf(events);
    events.clear();
    return pulled;
  }
}
