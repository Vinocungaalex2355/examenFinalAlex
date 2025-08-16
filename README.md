# Microservicio de Optimización de Portafolio (Mochila 0/1)

Proyecto realizado con **Spring Boot 3 (Java 21)**. Expone el endpoint **POST `/optimizar`** que resuelve el problema de **mochila 0/1** con **programación dinámica (DP 2D)**. Incluye validaciones, documentación OpenAPI (Swagger), pruebas automatizadas (JUnit + MockMvc), frontend estático y Dockerfile.

---

## 🚀 Ejecución rápida

```bash
# Run en desarrollo
mvn spring-boot:run
```

- **Frontend:** http://localhost:8080/index.html
- **Swagger UI:** http://localhost:8080/swagger-ui/index.html
- **OpenAPI JSON:** http://localhost:8080/v3/api-docs

> Si cambiaste el puerto, ajusta las URLs.

---

## 🧠 API

### `POST /optimizar`

**Body (JSON)**
```json
{
  "capacidad": 10000,
  "objetos": [
    {"nombre":"A","peso":2000,"ganancia":1500},
    {"nombre":"B","peso":4000,"ganancia":3500},
    {"nombre":"C","peso":5000,"ganancia":4000},
    {"nombre":"D","peso":3000,"ganancia":2500}
  ]
}
```

**Respuesta**
```json
{
  "seleccionados": ["B","C"],
  "ganancia_total": 7500,
  "peso_total": 9000
}
```

**Validaciones**

- `capacidad` y campos numéricos: enteros **≥ 0**
- `objetos`: **no vacío**
- **nombres únicos** (HTTP 400 si hay duplicados)
- `capacidad = 0` → solución vacía

---

## 📊 Casos de éxito (del enunciado)

- **Caso 1** (cap=10000): `["Fondo_C","Fondo_D","Fondo_E"]`, `ganancia_total=8300`, `peso_total=9500`
- **Caso 2** (cap=8000): `["Acción_X","Acción_Y","Acción_Z","Bono_Q"]`, `ganancia_total=7000`, `peso_total=8000`
- **Caso 3** (cap=5000): `["Cripto_1","Cripto_2","ETF_2","ETF_1"]`, `ganancia_total=4800`, `peso_total=4800`

> Estos tres ejemplos vienen listos como archivos JSON en `docs/payloads/` (ver más abajo).

---

## 🧪 Pruebas automatizadas

```bash
mvn test
```
Se incluyen 5 pruebas: 3 de éxito + capacidad cero + nombres duplicados.

---

## 🖥️ Frontend

Ubicado en `src/main/resources/static/`:
- `index.html` (UI)
- `styles.css`
- `script.js` (hace fetch a "/optimizar", arma tabla y gráfico canvas)

Abrir: `http://localhost:8080/index.html`

---

## 📘 Documentación (OpenAPI / Postman)

- **Swagger UI:** `http://localhost:8080/swagger-ui/index.html`
- **OpenAPI JSON:** `http://localhost:8080/v3/api-docs`  
  Para guardar el JSON en `docs/openapi.json`:
  ```bash
  curl -s http://localhost:8080/v3/api-docs -o docs/openapi.json
  ```

- **Postman**: importar la colección que se adjunta en `docs/Optimizer.postman_collection.json`
  - Variable `baseUrl` = `http://localhost:8080`
  - Endpoint POST `/optimizar` con ejemplo de body

---

## 🐳 Docker

```bash
mvn -DskipTests package
docker build -t optimizer-backend .
docker run --rm -p 8080:8080 optimizer-backend
```

---

## 🗂️ Estructura del proyecto

```
src/
 ├─ main/java/com/portafolio/optimizer/
 │   ├─ controller/ (OptimizeController, GlobalExceptionHandler)
 │   ├─ dto/ (ItemDto, OptimizeInput, OptimizeOutput)
 │   ├─ service/ (OptimizeService - DP 2D)
 │   └─ OptimizerApplication.java
 ├─ main/resources/
 │   ├─ application.properties
 │   └─ static/ (index.html, styles.css, script.js)
 └─ test/java/com/portafolio/optimizer/
     └─ OptimizeControllerTest.java
docs/
 ├─ openapi.json              # (opcional, descargar con curl)
 ├─ Optimizer.postman_collection.json
 └─ payloads/
     ├─ caso1.json
     ├─ caso2.json
     └─ caso3.json
```

---

## ✅ Checklist vs. entregables

**Backend**
- [x] Código completo (Spring Boot 3, Java 21)
- [x] Endpoint **POST /optimizar**
- [x] Validaciones y manejo de errores
- [x] Algoritmo DP 2D (óptimo)

**Frontend**
- [x] Interfaz HTML+JS+CSS (dinámica)
- [x] Visualización (tabla + gráfico)
- [x] Conexión con el API (fetch)

**Documentación**
- [x] `README.md` con instalación, uso y ejemplos
- [x] OpenAPI (Swagger) disponible; colección de Postman incluida
- [x] Payloads de ejemplo para probar rápido
