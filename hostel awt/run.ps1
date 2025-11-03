param(
    [switch]$Clean
)

$ErrorActionPreference = 'Stop'

# Paths
$ProjectRoot = Split-Path -Parent $MyInvocation.MyCommand.Path
$Src = Join-Path $ProjectRoot 'src'
$Out = Join-Path $ProjectRoot 'out'
$Lib = Join-Path $ProjectRoot 'lib'
$Jar = Join-Path $Lib 'mysql-connector-j-9.4.0.jar'

if ($Clean) {
    if (Test-Path $Out) { Remove-Item -Recurse -Force $Out }
}

if (-not (Test-Path $Out)) { New-Item -ItemType Directory -Path $Out | Out-Null }

# Compile
$cp = "${Jar};${Out}"
Write-Host "Compiling..."
javac -cp "$cp" -d "$Out" (Get-ChildItem -Path $Src -Filter *.java).FullName

# Run
Write-Host "Running..."
java -cp "$Out;$Jar" Main
