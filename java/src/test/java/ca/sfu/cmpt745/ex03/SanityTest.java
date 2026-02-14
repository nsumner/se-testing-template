package ca.sfu.cmpt745.ex03;

import net.jqwik.api.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * This class exists only to help identify what might be going wrong if
 * students encounter trouble with basic functionality.
 */
class SanityTest {

  @Test
  void junitWorks() {
    assertEquals(0, 0);
  }

  @Property
  void jqwikWorks(@ForAll int x) {
    assertEquals(x, x);
  }
}
