<<<<<<< HEAD
# Hostel Management System (Spring Boot + H2 + Bootstrap)

REST API + web UI. No MySQL needed: data is stored in an embedded H2 database (file ./data/hosteldb).
If you ran an earlier version, delete the `data` folder once so the new table layout is created.

## Fields
StudentID (auto-increment), StudentName, RoomNumber, AdmissionDate, FeesPaid, PendingFees.
PendingFees = hostel.total-fee (application.properties, default 60000) - FeesPaid, calculated in the service layer.

## Run (JDK 17+, Maven 3.8+)
    mvn spring-boot:run
- UI: http://localhost:8080
- H2 console: http://localhost:8080/h2-console  (JDBC URL jdbc:h2:file:./data/hosteldb, user sa, empty password)

## Endpoints (base /api/v1/hostel-students)
| Operation | Method | Path | Status |
|---|---|---|---|
| Add | POST | / | 201 |
| List | GET | / | 200 |
| Get by id | GET | /{id} | 200 / 404 |
| Update | PUT | /{id} | 200 / 404 |
| Delete | DELETE | /{id} | 204 / 404 |
| Pending fees | GET | /reports/pending-fees | 200 |
| Room occupants | GET | /reports/room?roomNo=A-101 | 200 |
| Admissions | GET | /reports/admissions?start=2026-06-01&end=2026-07-31 | 200 |

Sample POST body: {"studentName":"Asha","roomNumber":"A-103","admissionDate":"2026-08-01","feesPaid":20000}
=======
# Hostel-Management-System
>>>>>>> 6db28b2c74302699918d8b0526d4778b707a6d20
