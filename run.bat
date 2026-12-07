@echo off
setlocal

cd /d "%~dp0"

javac Rules.java Turing.java
if errorlevel 1 exit /b 1

java Turing %*
exit /b %errorlevel%
