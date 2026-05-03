# Gym Booking API

Ett REST‑API byggt i Spring Boot för att hantera aktiviteter, scheman, användare och bokningar på ett gym.  
Projektet använder en klassisk lager‑arkitektur med tydlig separation mellan Controller, Service, Repository, Entity och DTO.

## Funktionalitet

API:t stödjer full CRUD för:

- **Activity** – t.ex. Yoga, Spinning, Boxning
- **Schedule** – tider för aktiviteter
- **User** – användare som kan boka pass
- **Booking** – koppling mellan User och Schedule

Systemet hanterar även:
- Max antal deltagare per aktivitet
- Kontroll att en användare inte dubbelbokar samma pass
- Global felhantering via `@ControllerAdvice`
- DTO‑lager för att aldrig exponera Entities till klienten

---

## Arkitektur

Projektet följer en tydlig lager‑struktur:

- **Controller** – tar emot HTTP‑anrop och returnerar DTO
- **Service** – affärslogik, validering och regler
- **Repository** – kommunikation med databasen via Spring Data JPA
- **Entity** – databasmodeller
- **DTO** – objekt som skickas till/från klienten

Dataflödet vid t.ex. CREATE Booking:


---

## Databasmodell

Tabeller:

- `activity`
- `schedule`
- `user`
- `booking`

Relationer:

- Activity 1 → Many Schedule
- Schedule 1 → Many Booking
- User 1 → Many Booking

---

## Endpoints (översikt)

### Activity
| Metod | Endpoint | Beskrivning |
|-------|----------|-------------|
| POST | /activities | Skapa aktivitet |
| GET | /activities | Hämta alla |
| PUT | /activities/{id} | Uppdatera |
| DELETE | /activities/{id} | Ta bort |

### Schedule
| Metod | Endpoint | Beskrivning |
|-------|----------|-------------|
| POST | /schedules | Skapa schema |
| GET | /schedules | Hämta alla |
| PUT | /schedules/{id} | Uppdatera |
| DELETE | /schedules/{id} | Ta bort |

### User
| Metod | Endpoint | Beskrivning |
|-------|----------|-------------|
| POST | /users | Skapa användare |
| GET | /users | Hämta alla |
| PUT | /users/{id} | Uppdatera |
| DELETE | /users/{id} | Ta bort |

### Booking
| Metod | Endpoint | Beskrivning |
|-------|----------|-------------|
| POST | /bookings | Skapa bokning |
| GET | /bookings | Hämta alla |
| GET | /bookings/user/{id} | Hämta bokningar för användare |
| DELETE | /bookings/{id} | Avboka |

---

## Exempel: Skapa en bokning

**POST /bookings**

```json
{
  "scheduleId": 1,
  "userId": 3
}
