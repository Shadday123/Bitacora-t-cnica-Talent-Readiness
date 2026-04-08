# Análisis de Requerimientos – App Bakugan

---

## 1. Identificación de requerimientos

Se extrajeron requerimientos tanto explícitos (mencionados directamente en el enunciado) como implícitos (necesarios para que el sistema funcione aunque no se hayan dicho).

### Explícitos
- Los usuarios pueden coleccionar criaturas Bakugan
- Los usuarios pueden mejorar sus criaturas
- Los usuarios pueden enfrentarse en combates estratégicos
- El sistema debe tener mecánicas de progresión
- El sistema debe gestionar el inventario de cada jugador
- Los combates no son en tiempo real pero deben ser consistentes en sus resultados
- El sistema debe balancear criaturas y habilidades
- Debe existir un emparejamiento justo entre jugadores
- La información de las partidas debe persistir
- El sistema debe poder crecer fácilmente (eventos, rankings, cooperativo)

### Implícitos
- Los usuarios necesitan registrarse e iniciar sesión
- Cada usuario tiene un perfil con sus datos
- Cada criatura tiene atributos y habilidades definidas
- Debe haber un historial de combates por usuario
- El sistema debe proteger los datos de los usuarios
- El sistema debe estar disponible de forma estable
- Debe haber algún mecanismo para notificar resultados de combates

---

## 2. Clasificación y redacción

### Requerimientos Funcionales

**RF-01 – Registro e inicio de sesión**
El sistema debe permitir a los usuarios crear una cuenta con correo y contraseña, e iniciar sesión de forma segura.
- Funcional porque define una acción concreta que el sistema ejecuta.

**RF-02 – Gestión de perfil**
El sistema debe permitir al usuario ver y editar su perfil, incluyendo nombre, foto y estadísticas generales.
- Funcional porque describe una operación de usuario sobre sus propios datos.

**RF-03 – Colección de criaturas**
El sistema debe permitir a cada usuario tener una colección personal de criaturas Bakugan, con la posibilidad de ver sus atributos.
- Funcional porque implica operaciones de consulta y gestión sobre datos del usuario.

**RF-04 – Mejora de criaturas**
El sistema debe permitir mejorar una criatura usando recursos del inventario, aumentando sus atributos de forma controlada.
- Funcional porque es una acción que modifica el estado de los datos.

**RF-05 – Gestión de inventario**
El sistema debe mantener un inventario por usuario con los recursos y criaturas obtenidos, permitiendo consultarlo y administrarlo.
- Funcional porque describe operaciones CRUD sobre el inventario.

**RF-06 – Combate entre jugadores**
El sistema debe permitir que dos jugadores se enfrenten seleccionando criaturas de su colección, resolviendo el combate según las reglas definidas y guardando el resultado.
- Funcional porque es el flujo principal del negocio.

**RF-07 – Mecánicas de progresión**
El sistema debe otorgar recompensas (recursos, criaturas, experiencia) al ganar combates o completar acciones, permitiendo que el jugador avance con el tiempo.
- Funcional porque define el comportamiento del sistema ante eventos del juego.

**RF-08 – Emparejamiento justo**
El sistema debe emparejar jugadores con niveles o puntuaciones similares para los combates, evitando diferencias extremas de poder.
- Funcional porque implica una lógica de selección y comparación de jugadores.

**RF-09 – Historial de combates**
El sistema debe guardar y mostrar el historial de combates de cada usuario, con fecha, resultado y criaturas usadas.
- Funcional porque implica persistencia y consulta de información histórica.

**RF-10 – Balance de criaturas y habilidades**
El sistema debe aplicar reglas de balance que impidan que una criatura o habilidad domine completamente sobre las demás.
- Funcional porque describe una lógica de negocio aplicada al motor de combate.

**RF-11 – Cierre de sesión**
El sistema debe permitir al usuario cerrar su sesión de forma segura.
- Funcional porque es una acción directa del usuario sobre el sistema.

---

### Requerimientos No Funcionales

**RNF-01 – Consistencia de resultados**
El sistema debe garantizar que dos combates con las mismas condiciones produzcan el mismo resultado, sin variaciones arbitrarias.
- No funcional porque define una propiedad de comportamiento del sistema, no una función específica.

**RNF-02 – Seguridad**
El sistema debe proteger las contraseñas con hashing y cifrar la comunicación con HTTPS.
- No funcional porque define una cualidad de seguridad, no una funcionalidad.

**RNF-03 – Disponibilidad**
El sistema debe estar disponible al menos el 99% del tiempo, con un tiempo de caída máximo de 7.2 horas al mes.
- No funcional porque mide una característica operativa del sistema.

**RNF-04 – Rendimiento**
El sistema debe responder a las acciones del usuario en menos de 2 segundos bajo carga normal.
- No funcional porque es una métrica de calidad del sistema, no una función.

**RNF-05 – Escalabilidad**
El sistema debe estar diseñado para incorporar nuevos módulos (eventos, rankings, cooperativo) sin reescribir el núcleo existente.
- No funcional porque describe una propiedad arquitectónica del sistema.

**RNF-06 – Mantenibilidad**
El código del sistema debe seguir principios que faciliten cambios futuros, como separación de responsabilidades y uso de patrones de diseño.
- No funcional porque es una cualidad del desarrollo, no del comportamiento.

**RNF-07 – Persistencia de datos**
El sistema debe guardar toda la información de partidas, inventarios y perfiles en una base de datos, sin pérdida de datos ante fallos.
- No funcional porque describe una garantía de integridad, no una función visible al usuario.

---

## 3. Priorización

| ID | Prioridad | Criterio |
|---|---|---|
| RF-01 | Alta | Sin autenticación el sistema no puede funcionar. Todo depende de esto. |
| RF-03 | Alta | Es el núcleo del juego. Sin criaturas no hay nada. |
| RF-05 | Alta | El inventario es base para mejoras y progresión. |
| RF-06 | Alta | El combate es la propuesta de valor principal del producto. |
| RF-02 | Media | Importante para experiencia de usuario, pero no bloquea el juego. |
| RF-04 | Media | Agrega profundidad al juego pero puede lanzarse después. |
| RF-07 | Media | La progresión engancha al usuario, pero puede simplificarse en una primera versión. |
| RF-08 | Media | Necesario para retención, pero se puede ajustar con el tiempo. |
| RF-09 | Media | Útil, pero no bloquea el funcionamiento del juego. |
| RF-10 | Media | Importante para la experiencia, pero requiere datos reales de juego para calibrar bien. |
| RF-11 | Media | Buena práctica de seguridad, no bloquea el flujo principal. |
| RNF-01 | Alta | Si los resultados son inconsistentes, el juego pierde credibilidad. |
| RNF-02 | Alta | Obligatorio desde el primer día. |
| RNF-04 | Alta | Una app lenta pierde usuarios rápidamente. |
| RNF-07 | Alta | Sin persistencia el sistema no tiene sentido. |
| RNF-03 | Media | Importante, pero la tolerancia puede ser mayor en etapa inicial. |
| RNF-05 | Media | Relevante para el futuro, no urgente en el MVP. |
| RNF-06 | Baja | Es una buena práctica de desarrollo, no afecta al usuario final directamente. |

---

## 4. Dependencias y bloqueos

**Dependencias entre requerimientos:**

- RF-03, RF-04, RF-05, RF-06, RF-07, RF-08, RF-09 dependen de **RF-01**. Sin login no hay usuario identificado y nada funciona.
- RF-04 depende de **RF-03 y RF-05**. No se pueden mejorar criaturas si no hay colección ni inventario.
- RF-06 depende de **RF-03 y RF-10**. Los combates necesitan criaturas y reglas de balance definidas.
- RF-07 depende de **RF-06**. Las recompensas se generan a partir de los combates.
- RF-08 depende de **RF-07**. Para emparejar jugadores de forma justa se necesita un dato de progresión o nivel.
- RNF-01 depende de **RF-10**. La consistencia de resultados está ligada a las reglas de balance.
- RNF-07 es base para **RF-06, RF-07 y RF-09**. Sin persistencia, los resultados y el progreso se pierden.

**Posibles bloqueos:**

- El cliente no ha definido las reglas de combate. Sin esto no se puede implementar RF-06 ni RF-10.
- No está claro cómo se obtienen criaturas (¿compra, azar, progresión?). Esto bloquea RF-03 y RF-07.
- No se ha definido qué atributos tienen las criaturas ni cuántas habilidades pueden tener. Bloquea RF-04 y RF-10.
- La falta de documentación formal del cliente es un riesgo general para todo el proyecto.

---

## 5. Matriz de trazabilidad

| ID | Tipo | Módulo / Caso de uso | Prueba o validación |
|---|---|---|---|
| RF-01 | Funcional | Autenticación | Registro exitoso, login con credenciales correctas e incorrectas |
| RF-02 | Funcional | Perfil de usuario | Ver y editar datos, cambios persisten |
| RF-03 | Funcional | Colección de criaturas | Usuario ve su lista de criaturas con atributos correctos |
| RF-04 | Funcional | Mejora de criaturas | Mejora descuenta recursos y sube atributos según las reglas |
| RF-05 | Funcional | Inventario | Recursos se agregan y restan correctamente |
| RF-06 | Funcional | Motor de combate | Combate produce resultado válido y se guarda en historial |
| RF-07 | Funcional | Progresión | Ganar combate otorga recompensa y sube progresión |
| RF-08 | Funcional | Matchmaking | Jugadores emparejados tienen diferencia de nivel menor al umbral definido |
| RF-09 | Funcional | Historial de combates | Usuario puede ver combates pasados con datos correctos |
| RF-10 | Funcional | Motor de combate / Balance | Ninguna criatura gana el 100% de combates en pruebas de simulación |
| RF-11 | Funcional | Autenticación | Sesión finaliza y token se invalida |
| RNF-01 | No funcional | Motor de combate | Mismo escenario ejecutado dos veces da el mismo resultado |
| RNF-02 | No funcional | Toda la aplicación | Contraseñas hasheadas, tráfico solo por HTTPS |
| RNF-03 | No funcional | Infraestructura | Monitoreo de uptime, prueba de caída y recuperación |
| RNF-04 | No funcional | Toda la aplicación | Prueba de carga: respuesta menor a 2s con usuarios simultáneos |
| RNF-05 | No funcional | Arquitectura | Nuevo módulo se integra sin modificar el núcleo existente |
| RNF-06 | No funcional | Código fuente | Revisión de código, análisis estático con Sonar |
| RNF-07 | No funcional | Base de datos | Datos persisten después de reinicio del servidor |

---

## 6. Análisis de ambigüedades

**1. ¿Cómo se obtienen las criaturas?**
El enunciado dice que los usuarios "coleccionan" criaturas, pero no explica el mecanismo. ¿Se obtienen al ganar combates? ¿Hay una tienda? ¿Se abren packs aleatorios? Esto afecta directamente al diseño del inventario y la progresión, y necesita definición del cliente antes de empezar a desarrollar.

**2. ¿Qué significa "combate estratégico" y cómo se resuelve?**
No se describen las reglas del combate. No se sabe si se basa en turnos, en estadísticas puras, en selección de habilidades, o en alguna combinación. Tampoco está claro si hay algún componente de azar. Sin esto, el motor de combate no se puede diseñar.

**3. ¿Qué criterio define un emparejamiento "justo"?**
Se menciona que los combates deben ser justos, pero no hay un criterio definido. ¿Se empareja por nivel, por puntuación, por poder total de las criaturas seleccionadas? El umbral de diferencia aceptable tampoco está claro. Esto requiere una decisión de negocio antes de implementar el matchmaking.

**Adicional: funcionalidades futuras sin definir**
Se mencionan eventos especiales, rankings y modos cooperativos como posibles expansiones, pero sin ningún detalle. Aunque no son urgentes, conviene al menos entender su alcance general para no tomar decisiones arquitectónicas que los bloqueen más adelante.
