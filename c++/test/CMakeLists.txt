
set(CMAKE_RUNTIME_OUTPUT_DIRECTORY "${PROJECT_BINARY_DIR}/tests")
set(MEMCHECK "valgrind")

add_library(doctest-main OBJECT
  "doctest.cpp"
)
target_compile_features(doctest-main PUBLIC cxx_std_23)


function(add_task_tests TASK_DIR TASK_NAME LIBRARIES)
  file(GLOB files "${TASK_DIR}/*.cpp")
  foreach(file ${files})
    get_filename_component(testcase ${file} NAME_WE)

    add_executable(${TASK_NAME}-${testcase})
    target_sources(${TASK_NAME}-${testcase}
      PRIVATE
        $<TARGET_OBJECTS:doctest-main> ${file}
    )
    target_include_directories(${TASK_NAME}-${testcase}
      PRIVATE
        ${CMAKE_CURRENT_SOURCE_DIR}
    )
    target_link_libraries(${TASK_NAME}-${testcase}
      PRIVATE
        ${LIBRARIES}
    )
    target_compile_features(${TASK_NAME}-${testcase} PUBLIC cxx_std_23)
    set_target_properties(${TASK_NAME}-${testcase} PROPERTIES
      LINKER_LANGUAGE CXX
    )

    add_test(NAME "${TASK_NAME}-${testcase}"
      COMMAND ${TASK_NAME}-${testcase}
      WORKING_DIRECTORY ${CMAKE_SOURCE_DIR}
    )
    set_tests_properties("${TASK_NAME}-${testcase}" PROPERTIES LABELS TASK_NAME)

    if(RUN_VALGRIND_TESTS)
      add_test(NAME "${testcase}_valgrind"
        COMMAND ${MEMCHECK} ${CMAKE_CURRENT_BINARY_DIR}/${TASK_NAME}-${testcase}
        WORKING_DIRECTORY ${CMAKE_SOURCE_DIR}
      )
      set_tests_properties("${testcase}_valgrind" PROPERTIES LABELS "valgrind;${TASK_NAME}")
    endif()
  endforeach()
endfunction(add_task_tests)


function(add_llvm_cov_mcdc TARGET_NAME)
    if (NOT TARGET ${TARGET_NAME})
        message(FATAL_ERROR "Target '${TARGET_NAME}' does not exist")
    endif()
    message("Configuring coverage for '${TARGET_NAME}'")

    set(COVERAGE_DIR ${CMAKE_BINARY_DIR}/coverage/${TARGET_NAME})
    set(PROFRAW_FILE ${COVERAGE_DIR}/coverage.profraw)
    set(PROFDATA_FILE ${COVERAGE_DIR}/coverage.profdata)

    file(MAKE_DIRECTORY ${COVERAGE_DIR})

    add_custom_target(${TARGET_NAME}-mcdc
        COMMAND ${CMAKE_COMMAND} -E make_directory ${COVERAGE_DIR}

        COMMAND ${CMAKE_COMMAND} -E env
                LLVM_PROFILE_FILE=${PROFRAW_FILE}
                $<TARGET_FILE:${TARGET_NAME}>

        COMMAND llvm-profdata merge
                -sparse
                ${COVERAGE_DIR}/*.profraw
                -o ${PROFDATA_FILE}

        COMMAND llvm-cov show
                $<TARGET_FILE:${TARGET_NAME}>
                -instr-profile=${PROFDATA_FILE}
                -show-mcdc
                -show-mcdc-summary
                -format=html
                -output-dir=${COVERAGE_DIR}
                -ignore-filename-regex="/usr/.*|.*/test/.*"

        COMMENT "Running ${TARGET_NAME} and generating LLVM coverage report"
        USES_TERMINAL
    )
endfunction()


add_task_tests("cat" "cat" "felinity")
add_llvm_cov_mcdc(cat-conditions)
