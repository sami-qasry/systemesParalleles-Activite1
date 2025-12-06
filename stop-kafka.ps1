# Stop Kafka Infrastructure
Write-Host "Stopping Kafka Infrastructure..." -ForegroundColor Yellow
docker-compose down

Write-Host "`nKafka infrastructure stopped!" -ForegroundColor Green
