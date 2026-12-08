cmake_minimum_required(VERSION 3.22.1)
project(native_scanner CXX)
add_library(native_scanner SHARED native_scanner.cpp)
target_link_libraries(native_scanner log)
