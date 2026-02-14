add_library(felinity)
target_sources(felinity
  PRIVATE
    felinity.cpp
)

target_include_directories(felinity
  PUBLIC
    $<BUILD_INTERFACE:${CMAKE_CURRENT_SOURCE_DIR}>/include
)

target_compile_features(felinity PUBLIC cxx_std_23)
set_target_properties(felinity
  PROPERTIES
  LINKER_LANGUAGE CXX
)

