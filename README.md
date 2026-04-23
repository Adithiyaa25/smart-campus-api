# Smart Campus API

WAR-based Java web application for Tomcat 10.1+ or GlassFish.

## Base URL

```text
http://localhost:8080/smart-campus-api/api/v1
```

## Important

- This project must be deployed as a **WAR**.
- Do not run it as a standalone Java application.
- Before opening in NetBeans, make sure the `target/` folder is deleted.
- Use **Tomcat 10.1+** or a Jakarta EE compatible server.

## Quick NetBeans setup

1. Extract the zip.
2. Open NetBeans.
3. Go to **File > Open Project** and select the project folder.
4. Add Tomcat in **Services > Servers** if needed.
5. Right-click the project > **Properties > Run**.
6. Choose Tomcat server.
7. Set context path to:
   ```text
   /smart-campus-api
   ```
8. Run the project.

## Test URLs

```text
http://localhost:8080/smart-campus-api/
http://localhost:8080/smart-campus-api/api/v1
http://localhost:8080/smart-campus-api/api/v1/rooms
http://localhost:8080/smart-campus-api/api/v1/sensors
```
