package com.real.interview;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MathematicsTest {
  Mathematics math;

  @BeforeEach
  public void init() {
    math = new Mathematics();
  }

  @Test
  public void simpleAdd() {
    assertEquals(math.add(2, 3), 6);
  }
}
