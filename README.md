# ProductService

A simple Spring Boot REST API service with sample controller and actuator health check.

## Building & Running

```bash
cd c:\Workspace\Catalyst\ProductService
mvn clean package
java -jar target/productservice-0.0.1-SNAPSHOT.jar
```

### Endpoints

* `GET /api/products/hello` – simple JSON greeting
* Actuator endpoints (secured by default):
  * `GET /actuator/health`
  * `GET /actuator/info`

> Default actuator credentials: admin / admin
