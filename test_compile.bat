@echo off
cd c:\Users\Desktop\Desktop\FRAMEWORKMVC\Escuela-Patinaje-gr2\v1
call mvnw.cmd clean compile > compile_out.txt 2>&1
echo Done >> compile_out.txt
