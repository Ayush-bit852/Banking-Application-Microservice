@echo off
echo Stopping all Spring Boot microservices...

echo Killing ports: 8080 to 8090 and 8761 ...
for %%p in (8080 8081 8082 8083 8084 8085 8090 8761) do (
    echo Killing process on port %%p ...
    for /f "tokens=5" %%a in ('netstat -aon ^| findstr :%%p ^| findstr LISTENING') do taskkill /F /PID %%a
)

echo All microservices stopped successfully!
pause
