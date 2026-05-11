# Spring Boot Request Parameter API Demo

This project shows how to use `@RestController`, `@RequestParam`, and `@PathVariable` with common Java data types in Spring Boot.
## Run The API

From the project folder:

```powershell
.\mvnw.cmd spring-boot:run
```

The API runs at:

```text
http://localhost:8080
```

If port `8080` is already used, run on another port:

```powershell
.\mvnw.cmd spring-boot:run -Dspring-boot.run.arguments=--server.port=8081
```

Then use:

```text
http://localhost:8081
```

## Run Tests

```powershell
.\mvnw.cmd test
```

## Try In Browser Or Postman

Use method `GET` for all examples.

### String

```text
http://localhost:8080/api/types/string?name=Ali
```

### Integer

```text
http://localhost:8080/api/types/integer?age=25
```

### Long

```text
http://localhost:8080/api/types/long?id=10000000000
```

### Double

```text
http://localhost:8080/api/types/double?price=19.99
```

### Boolean

```text
http://localhost:8080/api/types/boolean?active=true
```

### Date

```text
http://localhost:8080/api/types/date?date=2026-05-11
```

The date format must be `yyyy-MM-dd`.

### Enum

```text
http://localhost:8080/api/types/enum?role=ADMIN
```

Allowed values:

```text
USER
ADMIN
```

### List

```text
http://localhost:8080/api/types/list?tags=java,spring,api
```

You can also send repeated query parameters:

```text
http://localhost:8080/api/types/list?tags=java&tags=spring&tags=api
```

### Optional

With value:

```text
http://localhost:8080/api/types/optional?nickname=Coder
```

Without value:

```text
http://localhost:8080/api/types/optional
```

### Default Value

With value:

```text
http://localhost:8080/api/types/default?limit=50
```

Without value, Spring uses the default value `10`:

```text
http://localhost:8080/api/types/default
```

### Path Variable

```text
http://localhost:8080/api/types/path/123
```

This uses `@PathVariable`, not `@RequestParam`.

### Mixed Parameters

```text
http://localhost:8080/api/types/mix?name=Ali&age=25&active=true&role=ADMIN
```

## Postman Setup

1. Create a new request.
2. Select `GET`.
3. Paste one of the URLs above.
4. Click `Send`.

You can also use the **Params** tab in Postman:

| Key | Value |
| --- | --- |
| name | Ali |
| age | 25 |
| active | true |
| role | ADMIN |

For the mixed example, the URL should become:

```text
http://localhost:8080/api/types/mix?name=Ali&age=25&active=true&role=ADMIN
```

## Source Files

Main controller:

```text
src/main/java/com/example/demo/ApiTypeController.java
```

Controller tests:

```text
src/test/java/com/example/demo/ApiTypeControllerTest.java
```

## Common Mistakes

- Use `GET` for these demo endpoints.
- Use query parameters after `?`, for example `?name=Ali`.
- Separate multiple query parameters with `&`.
- Enum values must match `USER` or `ADMIN`.
- Dates must use `yyyy-MM-dd` format.

## Example Response

```json
{
  "type": "String",
  "value": "Ali"
}
```
