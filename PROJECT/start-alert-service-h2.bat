@echo off
cd /d "c:\Users\ghaza\OneDrive\Desktop\SE6-2\Software Design And Architecture\PROJECT\services\alert-ingestion-service\target"
java ^
  -Dspring.datasource.url="jdbc:h2:mem:testdb" ^
  -Dspring.datasource.driverClassName="org.h2.Driver" ^
  -Dspring.jpa.database-platform="org.hibernate.dialect.H2Dialect" ^
  -jar alert-ingestion-service-1.0.0.jar ^
  --server.port=8081
