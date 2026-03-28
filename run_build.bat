@echo off
call mvnw.cmd clean verify -DskipTests -e > build_result.txt 2>&1
echo Done >> build_result.txt
