#pragma once

#include <string>

namespace felinity {


struct Cat {
  std::string name;
  int hunger;
  int fury;
  int drowsiness;
  int pointiness;
  int fuzziness;

  bool mightExplode() const;
  bool canRest() const;

  bool willRun1() const;
  bool willRun2() const;
  bool willRun3() const;
};



class CatManager;

class CatDB {
public:
  void track(CatManager&) {
    // ...
  }
private:
  // Consider this a fake implementation for the example, where CatDB wraps
  // a real SQL server of some kind.
};


class CatManager {
public:
  CatManager() {
    catDB.track(*this);
  }

  Cat& getByName(std::string_view name) const;
  void put(const Cat& cat);

  // Computes the fraction of tracked cats that are currently "explosive".
  float explosiveRatio() const;

private:
  static CatDB catDB;
};


}

