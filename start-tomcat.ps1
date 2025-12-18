# Script to configure and start Tomcat 10.1 on port 9090
$tomcatHome = "C:\Program Files\Apache Software Foundation\Tomcat 10.1"
$serverXml = "$tomcatHome\conf\server.xml"

# Stop any existing Tomcat process
& "$tomcatHome\bin\shutdown.bat" 2>$null

Start-Sleep -Seconds 2

# Update server.xml to use port 9090
$content = Get-Content $serverXml -Raw
$content = $content -replace 'Connector port="8080"', 'Connector port="9090"'
Set-Content -Path $serverXml -Value $content

Write-Host "Tomcat configured to use port 9090"

# Copy WAR file
Copy-Item "D:\tp3_soa\calculator-rest\target\calculator-rest.war" -Destination "$tomcatHome\webapps\" -Force
Write-Host "WAR file deployed"

# Start Tomcat
& "$tomcatHome\bin\startup.bat"
Write-Host "Tomcat starting on port 9090..."
