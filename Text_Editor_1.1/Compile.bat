@echo off
javac src/*.java -d bin
jar cfm Text_Editor_v1.1.jar MANIFEST.MF -C bin .
pause