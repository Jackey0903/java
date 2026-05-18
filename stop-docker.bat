@echo off
setlocal
cd /d "%~dp0"

echo Stopping campus food exchange system...
docker compose down
pause
