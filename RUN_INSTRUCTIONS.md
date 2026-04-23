# Run Instructions

## 1. Build the WAR
```bash
mvn clean package
```

This creates:
```text
target/smart-campus-api.war
```

## 2. Deploy to Tomcat
1. Install Apache Tomcat 10 or newer.
2. Copy `target/smart-campus-api.war` into the Tomcat `webapps` folder.
3. Start Tomcat.
4. Open:
   - Home page: `http://localhost:8080/smart-campus-api/`
   - API root: `http://localhost:8080/smart-campus-api/api/v1`

## 3. Deploy to GlassFish
1. Install GlassFish 7 or newer.
2. Start the server.
3. Deploy `target/smart-campus-api.war` from the admin console or NetBeans.
4. Open:
   - Home page: `http://localhost:8080/smart-campus-api/`
   - API root: `http://localhost:8080/smart-campus-api/api/v1`

## 4. Test Endpoints
```bash
curl http://localhost:8080/smart-campus-api/api/v1
curl http://localhost:8080/smart-campus-api/api/v1/rooms
curl -X POST http://localhost:8080/smart-campus-api/api/v1/rooms   -H "Content-Type: application/json"   -d '{"roomIdentifier":"TEST-01","roomLabel":"Test Room","maxOccupancy":20}'
```
