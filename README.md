# MesaYa
App Android (Kotlin, Compose) para listar, crear y cancelar reservas. Solo se cancela si faltan más de dos horas.

## Capas
```mermaid
flowchart TD
  P[presentation: Pantalla y ViewModel] --> D[domain: Reserva, CancelarReserva, ReservasRepository]
  A[data: ReservasEnMemoria] --> D
  A -.futuro.-> L[(Room: local)]
  A -.futuro.-> R[API remota]
```
## Patrón: MVVM
La pantalla envía eventos al ViewModel, este usa el dominio y el repositorio, y la pantalla observa un StateFlow.

## Ejecución
Abrir en Android Studio, sincronizar Gradle y ejecutar en un dispositivo con API 26 o superior. Pruebas: `./gradlew test`.

## Capturas
### Crear reserva
![Crear](capturas/crear.png)
### Estado conservado al girar
![Girar](capturas/girar.png)
### Cancelación permitida
![Cancelado](capturas/cancelado.png)
### Cancelación rechazada
![Rechazo](capturas/rechazo.png)
### Pruebas unitarias
![Pruebas](capturas/pruebas.png)

## Autor
José Morán - UPS - jmoranf1@est.ups.edu.ec