# nttdata-capacitacion-quarkus

## Implementar consulta de tipo de cambio en aplicación
El banco "ABC" necesita agregar en su aplicación móvil la funcionalidad de 
consulta de tipo de cambio, la cual tendrá un límite de consultas al día. 
A nivel de aplicación estará implementado en un microservicio que consumirá un API externa 
para obtener el tipo de cambio del día.

## Tecnologias
- Quarkus
- Java 21
- Maven
- Panache
- Hibernate
- PostgreSQL
- Rest Jackson
- Rest Client Jackson

## Endpoints
La aplicación expone los siguientes endpoints en `http://localhost:8080`:

### `GET /api/v1/exchanges?dni=72345678`
- **Descripción:** Consulta el tipo de cambio del día para un cliente específico.
- **Funcionalidad:** 
  - Consulta el tipo de cambio del día desde una API externa.
  - Registra la consulta en la base de datos, limitando a 10 consultas diarias por cliente.
- **Parámetros de consulta:**
  - `dni` (requerido): DNI del cliente.
- **Respuesta exitosa:**
  - **Código:** 200 OK
  - **Contenido:**
    ```json
    {
      "fecha": "2025-09-19",
      "sunat": "3.484",
      "compra": "3.48",
      "venta": "3.488",
      "userInformation": {
        "dni": "72345678",
        "consultas": 1,
        "fecha": "2025-09-19"
      }
    }   
    ```

## Como ejecutar la aplicación

1. Activar una instancia de docker compose.
2. Ejecutar el siguiente comando para iniciar la aplicación:
```shell script
  docker-compose up --build
```
4. Ejecutar el siguiente comando para iniciar la aplicación:
```shell script
  mvn quarkus:dev
```
5. Acceder a la aplicación en `http://localhost:8080`.
5. Tambien puedes importar la colección de postman que se encuentra en la carpeta `http` para probar los endpoints o si estas en Jetbrains usar el archivo `.http`.