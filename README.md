# Micronaut Image Resizer

Aplicación Micronaut para optimizar imágenes automáticamente. Escanea un directorio, busca imágenes mayores a 1MB y las comprime/redimensiona.

## Características

- Escanea directorio configurado para imágenes
- Filtra imágenes por tamaño (configurable)
- Redimensiona y comprime imágenes usando Thumbnailator
- API REST para iniciar optimización
- Conexión a base de datos MariaDB (configuración lista, deshabilitada por defecto)
- Configuración vía application.yml

## Requisitos

- Java 17 o superior
- Maven 3.6+
- MariaDB (opcional, para datasource)

## Configuración

Edita `src/main/resources/application.yml`:

```yaml
micronaut:
  application:
    name: micronaut-img-resizer
  server:
    port: 8080
  datasources:
    default:
      url: jdbc:mariadb://localhost:3306/clinicapp
      driverClassName: org.mariadb.jdbc.Driver
      username: root
      password: descargar
      dialect: MYSQL

image:
  optimizer:
    upload-path: C:/temp/uploads  # Ruta de imágenes (Windows)
    # upload-path: /var/www/html/uploads/clinicapp/backgrounds  # Ruta Linux
    max-size-mb: 1
    target-quality: 0.8
    target-width: 1920
    target-height: 1080
```

**Nota:** La configuración de MariaDB está comentada por defecto. Descoméntala si necesitas conexión a la base de datos.

## Ejecutar la aplicación

```bash
# Compilar
mvn clean package

# Ejecutar (Windows)
java -cp "target/micronaut-img-resizer-1.0.0.jar;target/lib/*" com.vd.micronaut_img_resizer.Application

# Ejecutar (Linux/Mac)
java -cp "target/micronaut-img-resizer-1.0.0.jar:target/lib/*" com.vd.micronaut_img_resizer.Application
```

El servidor se iniciará en el puerto 8080.

## API Endpoints

- `GET http://localhost:8080/api/images/status` - Verificar estado del servicio
- `POST http://localhost:8080/api/images/optimize` - Iniciar optimización de imágenes

## Ejemplo de uso

```bash
# Verificar estado (PowerShell)
curl http://localhost:8080/api/images/status -UseBasicParsing

# Iniciar optimización
curl -X POST http://localhost:8080/api/images/optimize -UseBasicParsing
```

## Extensiones soportadas

- jpg, jpeg
- png
- bmp
- gif

## Estructura del proyecto

```
src/main/java/com/vd/micronaut_img_resizer/
├── Application.java                          # Clase principal
├── configuration/
│   └── ImageOptimizerConfiguration.java      # Configuración properties
├── controller/
│   └── ImageOptimizerController.java         # REST endpoints
├── listener/
│   └── ApplicationStartupListener.java       # Listener de startup
└── service/
    └── ImageOptimizerService.java            # Lógica de optimización
```

## Notas técnicas

- Usa Micronaut 3.8.0 con snakeyaml 1.33 (compatibilidad requerida)
- El servidor HTTP corre en el puerto 8080 por defecto
- Conexión a MariaDB configurada pero deshabilitada por defecto
- Las dependencias se copian a target/lib durante el build
- Package: com.vd.micronaut_img_resizer
- Incluye ApplicationStartupListener equivalente a ApplicationReadyEvent de Spring Boot
