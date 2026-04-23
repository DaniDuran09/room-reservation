# Examen Práctico de Repaso: Sistema de Reservas de Salas

Este examen es un poco más completo para ayudarte a practicar DTOs, validaciones con `if`, manejo correcto del Service y consultas personalizadas (Query Methods) en el Repository.

---

## Entidades

### 1. Usuario (`User`)
- `id` (Integer, Primary Key, Auto-increment)
- `nombre` (String)
- `email` (String)
- `activo` (boolean)
- `reservasActivas` (Integer) - *Cuenta cuántas reservas tiene en curso actualmente.*

### 2. Sala (`Room`)
- `id` (Integer, Primary Key, Auto-increment)
- `nombre` (String)
- `capacidad` (Integer)
- `disponible` (boolean)

### 3. Reserva (`Reservation`)
- `id` (Integer, Primary Key, Auto-increment)
- `fechaReserva` (Date)
- `estado` (String: PENDIENTE, CONFIRMADA, CANCELADA, FINALIZADA)
- `usuario` (ManyToOne)
- `sala` (ManyToOne)

---

## ⚙️ SERVICIOS A IMPLEMENTAR

### 1. Servicio principal: `crearReserva(ReservaDTO dto)` → ⭐ 40 pts
**DTO Requerido (`ReservaDTO`):** `userId`, `roomId`.

**Validaciones:**
1. Validar que el `User` exista y esté `activo`.
2. Validar que la `Room` exista y esté `disponible`.
3. Validar que el `User` no tenga más de **1 reserva activa** (`reservasActivas` < 1).
4. **Si falla alguna validación:** Retorna una excepción o guarda la reserva como `CANCELADA` (depende de tu lógica, preferible lanzar una excepción clara).
5. **Si todo pasa:**
    - La reserva queda en estado `PENDIENTE`.
    - Se debe incrementar en 1 el campo `reservasActivas` del usuario.

### 2. Servicio secundario: `confirmarReserva(Integer idReserva)` → ⭐ 20 pts
- Solo se pueden confirmar reservas en estado `PENDIENTE`.
- Cambia el estado de la reserva a `CONFIRMADA`.
- Marca la sala como **NO disponible** (`disponible = false`).

### 3. Servicio secundario: `finalizarReserva(Integer idReserva)` → ⭐ 15 pts
- Solo se pueden finalizar reservas en estado `CONFIRMADA`.
- Cambia el estado de la reserva a `FINALIZADA`.
- Marca la sala como **disponible** (`disponible = true`).
- Resta 1 al campo `reservasActivas` del usuario.

### 4. Servicio secundario: `cancelarReserva(Integer idReserva)` → ⭐ 10 pts
- Solo se puede cancelar si está en `PENDIENTE`.
- Cambia el estado a `CANCELADA`.
- Resta 1 al campo `reservasActivas` del usuario (ya que se le sumó al crearla).

### 5. Servicio de Búsqueda Avanzada: `buscarSalasDisponiblesPorCapacidad(Integer capacidadMinima)` → ⭐ 15 pts
- Endpoint `GET` que reciba un número y devuelva una lista de salas.
- **Query Method:** Debe buscar en base de datos salas que estén **disponibles** Y cuya **capacidad sea mayor o igual** a la capacidad solicitada.
  *(Pista: `findByDisponibleTrueAndCapacidadGreaterThanEqual(Integer capacidad)`)*

---

## 📌 Reglas de Evaluación (Revisa para no perder puntos)
✔️ **DTOs obligatorios:** Todo POST que reciba un cuerpo JSON debe mapearse a un objeto DTO (no usar múltiples `@RequestBody`).
✔️ **Capas:** El Controller solo debe llamar al Service. El Service contiene la lógica (`if`s, cambios de estado). El Repository se encarga de la BD.
✔️ **Manejo de Errores:** Evita guardar entidades vacías si falla una validación temprana. Usa los `if` para abortar la operación o lanzar una `RuntimeException`.
✔️ **Anotaciones de Spring MVC:** Asegúrate de usar `@RequestParam` para variables de URL, o `@PathVariable` para paths.
