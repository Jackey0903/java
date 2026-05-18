@echo off
setlocal
cd /d "%~dp0"

echo This will delete the MySQL Docker volume and reinitialize data from schema.sql.
echo Press Ctrl+C to cancel, or any key to continue.
pause > nul

docker compose down -v
docker compose up -d --build
docker compose ps
pause
