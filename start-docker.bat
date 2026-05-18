@echo off
setlocal
cd /d "%~dp0"

echo Starting campus food exchange system...
docker compose up -d --build

echo.
echo If all containers are running, open:
echo User frontend:  http://localhost:5173
echo Admin backend:  http://localhost:5174
echo API service:    http://localhost:8080
echo.
docker compose ps
pause
