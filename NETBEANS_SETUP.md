# NetBeans Setup for Tomcat 10.1+

## 1. Extract the project
Extract the zip to a normal folder.

## 2. Remove old build output
If you see a `target` folder, delete it before opening the project.

## 3. Open in NetBeans
- File > Open Project
- Select the project folder

## 4. Add Tomcat server
- Open Services tab
- Right click Servers
- Add Server
- Choose Apache Tomcat
- Select your Tomcat 10.1+ installation folder

## 5. Set project server
- Right click project > Properties
- Go to Run
- Server: choose Tomcat 10.1+
- Relative URL: `/api/v1`
- Context Path: `/smart-campus-api`

## 6. Clean and build
- Right click project
- Clean and Build

## 7. Run
- Right click project
- Run

## 8. Test
Open:

```text
http://localhost:8080/smart-campus-api/
```

Then test:

```text
http://localhost:8080/smart-campus-api/api/v1
```

If you still get 500, open the Tomcat output in NetBeans and check the first red error line.
