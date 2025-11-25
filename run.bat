@echo off
REM compile cpp backend
g++ cpp_calc.cpp -o cpp_calc.exe
if ERRORLEVEL 1 (
  echo C++ compile failed. Make sure g++ is installed and in PATH.
  pause
  exit /b 1
)

REM compile java
javac Calculator.java
if ERRORLEVEL 1 (
  echo Java compile failed. Make sure JDK is installed and javac is in PATH.
  pause
  exit /b 1
)

REM run GUI
start "" java Calculator
exit /b 0
