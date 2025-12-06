# Build All Services

Write-Host "=== Building All Microservices ===" -ForegroundColor Green
Write-Host ""

$services = @(
    "producer-service",
    "consumer-service",
    "supplier-service",
    "analytics-service",
    "web-dashboard"
)

foreach ($service in $services) {
    Write-Host "Building $service..." -ForegroundColor Cyan
    Set-Location $service
    mvn clean package -DskipTests
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✓ $service built successfully!" -ForegroundColor Green
    } else {
        Write-Host "✗ Failed to build $service" -ForegroundColor Red
    }
    Set-Location ..
    Write-Host ""
}

Write-Host "=== Build Complete ===" -ForegroundColor Green
