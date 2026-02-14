
#include "felinity.h"

using felinity::Cat;


/////////////////////////////////////////////////////////////////////////////
// MC/DC coverage related functions
/////////////////////////////////////////////////////////////////////////////

bool
Cat::mightExplode() const {
  // In practice, returning `true` or `false` is bad style, but you can
  // imagine that this function is part of a larger rule-driven
  // system. In this case, if several attributes of a Cat exceed
  // thresholds, then the Cat may explode.
  if ((3 < hunger*fury) && (7 < fury*pointiness) && (5 < hunger*pointiness)) {
    return true;
  }
  return false;
}


bool
Cat::canRest() const {
  if ((hunger < 2 && fury < 2) || (drowsiness > 2 && (pointiness < 2 || fuzziness > 2))) {
    return true;
  }
  return false;
}


bool
Cat::willRun1() const {
  if (drowsiness < 2 && (fury > 2 || hunger > 2)) {
    return true;
  }
  return false;
}

bool
Cat::willRun2() const {
  if ((drowsiness < 2 && fury > 2) || (drowsiness < 2 && hunger > 2)) {
    return true;
  }
  return false;
}

bool
Cat::willRun3() const {
  if (drowsiness >= 2) {
    return false;
  }
  if (fury > 2) {
    return true;
  }
  if (hunger > 2) {
    return true;
  }
  return false;
}

