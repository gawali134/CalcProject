# Simple Calculator Project (C++)

This project contains a basic calculator written in C++.  
It includes two versions:  
1. A terminal-based color calculator  
2. A Qt-based GUI calculator  

Both versions are tested on Windows.

---

## 1. Terminal Calculator (C++)

### How to compile (Windows – TDM-GCC / MinGW)
Open Command Prompt inside the project folder and run:

g++ -std=c++11 SimpleColorCalculator.cpp -o calculator.exe

### How to run
After compiling, you can run the program by:

- Double-clicking calculator.exe  
- Or running run.bat if it is included in the folder

---

## 2. Qt Calculator (C++ / Qt Widgets)

### Requirements
- Qt 5 or Qt 6  
- Qt Creator  
- C++11 or newer compiler

### How to run in Qt Creator
1. Open Qt Creator  
2. Create a new Qt Widgets Application  
3. Replace the default main.cpp with QtCalculator.cpp  
4. Build and run the project

---

## Project Files
SimpleColorCalculator.cpp  
QtCalculator.cpp  
run.bat 
README.md

---

## Features

### Terminal Version
- Color output  
- Basic operations: addition, subtraction, multiplication, division and modulo  
- Input checking and simple error handling  

### Qt Version
- Button-based calculator interface  
- Clear, backspace and sign change functions  
- Supports keyboard input  
- Works similar to a basic handheld calculator

---

## Author
Pranav Gawali
