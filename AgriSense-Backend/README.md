# AgriSense Backend

## STS import
1. Extract this ZIP to a normal folder, e.g. `C:\workspace\AgriSense-Backend`.
2. STS: File > Import... > Maven > Existing Maven Projects.
3. Root Directory: choose the extracted `AgriSense-Backend` folder (it contains the top-level pom.xml).
4. Finish and wait for Maven dependencies. If needed: right-click root > Maven > Update Project.
5. Do NOT extract into an existing sensor-service/src folder. This ZIP is a separate multi-module Maven workspace.

## Run order (Run As > Spring Boot App)
1. eureka-server :8761
2. sensor-service :8082
3. crop-monitoring-service :8084
4. irrigation-service :8085
5. auth-service :8086
6. api-gateway :8089

## Test APIs
- GET `http://localhost:8082/sensors`
- POST `http://localhost:8082/sensors` JSON `{"fieldId":"FIELD-01","soilMoisture":42.5,"temperature":29.3,"humidity":61.0}`
- GET `http://localhost:8084/crops`; POST same path JSON `{"fieldId":"FIELD-A","cropName":"Rice","growthStage":"Tillering","healthPercent":86,"notes":"Healthy"}`
- POST `http://localhost:8085/irrigation/seed` then GET `/irrigation` and POST `/irrigation/A/toggle`
- POST `http://localhost:8086/auth/login` JSON `{"username":"admin","password":"admin123"}`
- Gateway sensors: `http://localhost:8089/sensor-service/sensors`

Demo starter only: fixed demo login is not production security; irrigation API changes stored state only and does not control physical pumps. Your current HTML still needs frontend JavaScript changes to fetch these APIs instead of demo values. JDK 17 required.
