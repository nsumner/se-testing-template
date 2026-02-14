package ca.sfu.cmpt745.ex03;

import java.util.Optional;

/**
 * A closed integer interval [start, end]. The numbers from start to end are
 * in the Interval, including the start and end themselves.
 * Invariant: start <= end
 */
public record Interval(int start, int end) {

  public Interval {
    if (start > end) {
      throw new IllegalArgumentException( "start must be <= end");
    }
  }

  /**
   * Returns true iff x is in the closed interval [start, end].
   */
  public boolean contains(int x) {
    return start <= x && x <= end;
  }

  /**
   * Length of the interval (number of integer points).
   */
  public int length() {
    return end - start + 1;
  }

  /**
   * True iff this interval overlaps or touches the other.
   */
  public boolean overlaps(Interval other) {
    return this.start <= other.end
        && other.start <= this.end;
  }

  /**
   * Returns the intersection of this Interval with another.
   * If the intersection is empty then an empty Optional is returned.
   */
  public Optional<Interval> intersect(Interval other) {
    int lo = Math.max(this.start, other.start);
    int hi = Math.min(this.end, other.end);
    if (lo < hi) {
      return Optional.of(new Interval(lo, hi));
    }
    return Optional.empty();
  }

}

