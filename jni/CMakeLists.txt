cmake_minimum_required(VERSION 3.4.1)

# You must set OpenCV_DIR when configuring CMake so find_package can locate OpenCV.
find_package(OpenCV REQUIRED)

add_library( native-lib SHARED
             native-lib.cpp
             edge_processor.cpp )

include_directories(${OpenCV_INCLUDE_DIRS})

target_link_libraries( native-lib
                   ${OpenCV_LIBS}
                   log )
