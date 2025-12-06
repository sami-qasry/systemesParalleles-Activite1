# Run All Services (in separate windows)

Write-Host "=== Starting All Microservices ===" -ForegroundColor Green
Write-Host ""

$services = @(
    @{Name="producer-service"; Port=8081},
    @{Name="consumer-service"; Port=8082},
    @{Name="supplier-service"; Port=8083},
    @{Name="analytics-service"; Port=8084},
    @{Name="web-dashboard"; Port=8085}
)

foreach ($service in $services) {
    $name = $service.Name
    $port = $service.Port
    
    Write-Host "Starting $name on port $port..." -ForegroundColor Cyan
    
    Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd '$name'; Write-Host 'Starting $name on port $port...' -ForegroundColor Green; mvn spring-boot:run"
    
    Start-Sleep -Seconds 2
}

Write-Host ""
Write-Host "=== All Services Started ===" -ForegroundColor Green
Write-Host ""
Write-Host "Service URLs:" -ForegroundColor Yellow
Write-Host "  Producer Service:  http://localhost:8081" -ForegroundColor Cyan
Write-Host "  Consumer Service:  http://localhost:8082" -ForegroundColor Cyan
Write-Host "  Supplier Service:  http://localhost:8083" -ForegroundColor Cyan
Write-Host "  Analytics Service: http://localhost:8084" -ForegroundColor Cyan
Write-Host "  Web Dashboard:     http://localhost:8085" -ForegroundColor Cyan
Write-Host ""
Write-Host "Open your browser: http://localhost:8085" -ForegroundColor Green
