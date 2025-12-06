# Start Kafka Infrastructure
Write-Host "Starting Kafka Infrastructure..." -ForegroundColor Green
docker-compose up -d

Write-Host "`nWaiting for Kafka to be ready..." -ForegroundColor Yellow
Start-Sleep -Seconds 10

Write-Host "`nChecking container status..." -ForegroundColor Cyan
docker-compose ps

Write-Host "`nKafka infrastructure is ready!" -ForegroundColor Green
Write-Host "Zookeeper: localhost:2181" -ForegroundColor Cyan
Write-Host "Kafka Broker: localhost:9092" -ForegroundColor Cyan
