param(
    [switch]$Front
)

if ($Front) {
    Write-Host "Subindo front-end (Cap 05) em http://localhost:5173 ..." -ForegroundColor Green
    Set-Location frontend-cap05
    python -m http.server 5173
    exit $LASTEXITCODE
}

New-Item -ItemType Directory -Path out -Force | Out-Null
$files = Get-ChildItem -Path src\main\java -Filter *.java -Recurse | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $files
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }

java -cp out com.dahorta.MainDemo