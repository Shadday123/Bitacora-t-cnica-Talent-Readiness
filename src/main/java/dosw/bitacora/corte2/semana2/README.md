# Refuerzo – Combinación de Patrones de Diseño

---

## Ejercicio 1: Sistema de Notificaciones

### Patrones usados

#### 1. Singleton
- **Tipo:** Creacional
- **Justificación:** El `NotificationService` solo debe existir una vez. Si hubiera varias instancias, el sistema perdería el control central del envío.

#### 2. Strategy
- **Tipo:** Comportamental
- **Justificación:** El canal de envío cambia según lo que elija el usuario. Con `NotificationChannel` como interfaz, se puede pasar Email, SMS o Push sin cambiar el servicio.

#### 3. Factory Method
- **Tipo:** Creacional
- **Justificación:** Cada fábrica sabe qué canal crear. Si se necesita un canal nuevo, se crea una fábrica nueva sin tocar nada más.

### Clases principales

- `NotificationChannel` — interfaz que implementan Email, SMS y Push
- `NotificationService` — servicio único (Singleton)
- `NotificationFactory` — fábrica base con subclases por canal

---

## Ejercicio 2: Sistema de Procesamiento de Pagos

### Patrones usados

#### 1. Adapter
- **Tipo:** Estructural
- **Justificación:** PayPal, Stripe, tarjeta y banco tienen métodos distintos. El adaptador convierte cada API externa al formato que espera el sistema interno (`PaymentProcessor`).

#### 2. Chain of Responsibility
- **Tipo:** Comportamental
- **Justificación:** Antes de pagar, el sistema valida saldo, fraude y límite en cadena. Si una falla, el pago se detiene ahí. Se pueden quitar o agregar validaciones sin romper las demás.

#### 3. Factory Method
- **Tipo:** Creacional
- **Justificación:** `PaymentProcessorFactory` decide qué adaptador crear según el proveedor. Para agregar uno nuevo solo se añade al factory.

### Clases principales

- `PaymentProcessor` — interfaz interna que implementan todos los adaptadores
- `PaymentValidator` — clase base de la cadena, con subclases por validación
- `PaymentProcessorFactory` — crea el procesador según el proveedor
- `PaymentService` — une la validación con el procesamiento

---

## Pruebas unitarias

Ubicación: `src/test/java/dosw/bitacora/corte2/semana2/`

- `NotificationServiceTest` — singleton, canales, envío, sin canal, cambio de canal
- `PaymentSystemTest` — cada proveedor, saldo insuficiente, fraude, límite superado, proveedor inválido

---

## Cobertura con Jacoco

```bash
mvn verify
```
Reporte en `target/site/jacoco/index.html`.

---

## Análisis estático con Sonar

```bash
mvn sonar:sonar -Dsonar.token=<TU_TOKEN>
```
El `pom.xml` ya tiene configurado `sonar.organization` y `sonar.host.url`.
