
#include "felinity.h"

#include "doctest.h"

using felinity::Cat;


TEST_SUITE("canRest() MC/DC suite") {
  // Improve the coverage for `canRest()` here.

  TEST_CASE("hunger") {
    Cat jax{.name="Jax", .hunger=5, .fury=0, .drowsiness=0, .pointiness=2, .fuzziness=0 };
    CHECK_FALSE(jax.canRest());

    Cat pomni{.name="Pomni", .hunger=0, .fury=0, .drowsiness=0, .pointiness=2, .fuzziness=0 };
    CHECK(pomni.canRest());
  }

  TEST_CASE("drowsiness") {
    Cat zooble{.name="Zooble", .hunger=5, .fury=5, .drowsiness=0, .pointiness=0, .fuzziness=0 };
    CHECK_FALSE(zooble.canRest());

    Cat caine{.name="Caine", .hunger=5, .fury=5, .drowsiness=5, .pointiness=0, .fuzziness=0 };
    CHECK(caine.canRest());
  }

  TEST_CASE("pointiness") {
    Cat kinger{.name="Kinger", .hunger=5, .fury=5, .drowsiness=5, .pointiness=0, .fuzziness=0 };
    CHECK(kinger.canRest());

    Cat bubble{.name="Bubble", .hunger=5, .fury=5, .drowsiness=5, .pointiness=2, .fuzziness=0 };
    CHECK_FALSE(bubble.canRest());
  }

}


TEST_SUITE("mightExplode() MC/DC") {
  // Add test cases for `mightExplode() here.

  TEST_CASE("Example test for mightExplode") {
    CHECK(true);
  }

}


TEST_SUITE("willRunX() MC/DC") {
  // Do not change these tests.
  // These tests execute the different equivalent implementations of willRun().
  // You will examine their coverage and draw conclusions as a part of the exercise.

  TEST_CASE("So sleepy") {
    Cat moon{.name="Moon", .hunger=3, .fury=3, .drowsiness=3, .pointiness=3, .fuzziness=3 };
    CHECK_FALSE(moon.willRun1());
    CHECK_FALSE(moon.willRun2());
    CHECK_FALSE(moon.willRun3());
  }

  TEST_CASE("So angry") {
    Cat sun{.name="Sun", .hunger=3, .fury=3, .drowsiness=0, .pointiness=3, .fuzziness=3 };
    CHECK(sun.willRun1());
    CHECK(sun.willRun2());
    CHECK(sun.willRun3());
  }

  TEST_CASE("So hungry") {
    Cat sun{.name="Sun", .hunger=3, .fury=0, .drowsiness=0, .pointiness=3, .fuzziness=3 };
    CHECK(sun.willRun1());
    CHECK(sun.willRun2());
    CHECK(sun.willRun3());
  }

  TEST_CASE("So unmotivated") {
    Cat sun{.name="Sun", .hunger=0, .fury=0, .drowsiness=0, .pointiness=3, .fuzziness=3 };
    CHECK_FALSE(sun.willRun1());
    CHECK_FALSE(sun.willRun2());
    CHECK_FALSE(sun.willRun3());
  }
}
