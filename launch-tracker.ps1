$trackerUrl = "http://localhost:8080/"
$trackerJar = Join-Path $PSScriptRoot "target\application-tracker-0.0.1-SNAPSHOT.jar"

function Test-TrackerReady {
    try {
        $response = Invoke-WebRequest $trackerUrl -UseBasicParsing -TimeoutSec 2
        return $response.StatusCode -eq 200
    } catch {
        return $false
    }
}

if (-not (Test-TrackerReady)) {
    Start-Process java.exe `
        -ArgumentList "-jar `"$trackerJar`"" `
        -WorkingDirectory $PSScriptRoot `
        -WindowStyle Hidden
}

$deadline = (Get-Date).AddSeconds(60)

while (-not (Test-TrackerReady)) {
    if ((Get-Date) -gt $deadline) {
        Write-Host "The tracker didn't start within 60 seconds."
        Read-Host "Press Enter to close"
        exit
    }

    Start-Sleep -Seconds 1
}

Start-Process $trackerUrl