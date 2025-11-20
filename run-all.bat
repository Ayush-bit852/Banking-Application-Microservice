@echo off
echo Starting all Spring Boot microservices...

start cmd /k "cd eureka-server && mvn spring-boot:run"
timeout /t 5

start cmd /k "cd auth-service && mvn spring-boot:run"
timeout /t 2

start cmd /k "cd customer-service && mvn spring-boot:run"
start cmd /k "cd loan-service && mvn spring-boot:run"
start cmd /k "cd payment-service && mvn spring-boot:run"
start cmd /k "cd aml-service && mvn spring-boot:run"

timeout /t 2
start cmd /k "cd aggregator-service && mvn spring-boot:run"
timeout /t 2

start cmd /k "cd gateway && mvn spring-boot:run"

echo All services started!
pause
