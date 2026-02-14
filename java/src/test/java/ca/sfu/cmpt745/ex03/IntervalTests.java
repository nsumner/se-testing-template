package ca.sfu.cmpt745.ex03;

import net.jqwik.api.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * All of your tests for the Interval class can be written here.
 */
class IntervalTest {

  ///////////////////////////////////////////////////////////////////////////
  // CLASSIC UNIT TESTS
  //
  // These are classic junit tests. Note that they are identified with @Test
  // annotations
  ///////////////////////////////////////////////////////////////////////////

  @Test
  void createValidInterval() {
    Interval i = new Interval(-3, 3);

    assertEquals(-3, i.start());
    assertEquals(3, i.end());
  }

  ///////////////////////////////////////////////////////////////////////////
  // PARAMETRIZED UNIT TESTS
  //
  // These are *parameterized unit tests* that allow a test case to execute
  // with more than one input.
  ///////////////////////////////////////////////////////////////////////////

  /**
   * This method acts as a data source, defining a stream of test cases
   * based on the arguments that must be passed to a tested method.
   */
  static Stream<Arguments> containsCases() {
    return Stream.of(
      // interior
      Arguments.of(new Interval(1, 5), 3, true),

      // boundaries
      Arguments.of(new Interval(1, 5), 1, true),
      Arguments.of(new Interval(1, 5), 5, true),

      // outside
      Arguments.of(new Interval(1, 5), 0, false),
      Arguments.of(new Interval(1, 5), 6, false),

      // single-point interval
      Arguments.of(new Interval(4, 4), 4, true),
      Arguments.of(new Interval(4, 4), 3, false)
    );
  }

  /**
   * The @MethodSource annotation below determines where the argument values
   * for the test case should be pulled from. In this case, they are generated
   * by the specified method.
   */
  @ParameterizedTest(name = "{0}.contains({1}) == {2}")
  @MethodSource("containsCases")
  void containsBehavesAsExpected(Interval interval, int value, boolean expected) {
    assertEquals(expected, interval.contains(value));
  }


  //
  //
  //  You can add your parameterized unit tests for `overlaps()` here.
  //
  //
  //




  ///////////////////////////////////////////////////////////////////////////
  // PROPERTY BASED TESTS
  //
  // These are *property based tests* that essentially extend parameterized
  // unit tests with a data generator and a test case simplifier to
  // automatically explore the input space and produce simpler test failures.
  ///////////////////////////////////////////////////////////////////////////

  /**
   * Generates a random Interval.
   * You may use this to generate Intervals for your own test cases.
   */
  @Provide
  Arbitrary<Interval> intervals() {
    return Combinators.combine(
      Arbitraries.integers().between(-100, 100),
      Arbitraries.integers().between(-100, 100)
    ).as((a, b) -> new Interval(Math.min(a, b), Math.max(a, b)));
  }

  @Property
  void intervalAlwaysContainsItsStartAndEnd(
      @ForAll("intervals") Interval i) {
    assertTrue(i.contains(i.start()));
    assertTrue(i.contains(i.end()));
  }

  @Property
  void valuesBelowStartAreNotContained(
      @ForAll("intervals") Interval i,
      @ForAll int x) {
    Assume.that(x < i.start());

    assertFalse(i.contains(x));
  }

  @Property
  void valuesAboveEndAreNotContained(
      @ForAll("intervals") Interval i,
      @ForAll int x) {
    Assume.that(x > i.end());

    assertFalse(i.contains(x));
  }

  //
  //
  //  You can add your property based tests for `intersects()` here.
  //
  //
  //
}
