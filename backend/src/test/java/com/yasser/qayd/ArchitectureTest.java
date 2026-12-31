package com.yasser.qayd;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

/**
 * ArchitectureTest
 */
class ArchitectureTest {

  ApplicationModules modules= ApplicationModules.of(QaydApplication.class);

  @Test
  void verifyModulesStructure() {
    modules.verify();
  }
}
