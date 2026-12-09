# Compila todo y ejecuta una prueba. Uso: .\probar.ps1 PruebaPartida
param([string]$Prueba)
mvn -q clean package
if ($LASTEXITCODE -eq 0) {
    java -cp "target/juego-cartas-1.0.jar;target/test-classes" "juego.$Prueba"
}
