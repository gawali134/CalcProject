// cpp_calc.cpp
// Simple C++ CLI backend for calculator
// Usage: cpp_calc.exe add 2 3
// Supported ops: add sub mul div
#include <iostream>
#include <string>
#include <cstdlib>

int main(int argc, char* argv[]) {
    if (argc != 4) {
        std::cout << "ERROR";
        return 0;
    }

    std::string op = argv[1];
    double a = std::atof(argv[2]);
    double b = std::atof(argv[3]);

    if (op == "add") std::cout << (a + b);
    else if (op == "sub") std::cout << (a - b);
    else if (op == "mul") std::cout << (a * b);
    else if (op == "div") {
        if (b == 0.0) std::cout << "ERROR";
        else std::cout << (a / b);
    } else {
        std::cout << "ERROR";
    }
    return 0;
}
