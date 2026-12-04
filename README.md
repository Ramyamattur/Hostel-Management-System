# Hostel Management System

## 1. Features

- **Student Management:** Add, view, update and delete student records.
- **Room Management:** Store and search student room numbers.
- **Fee Management:** Track fees paid and calculate pending fees.
- **Pending Fee Defaulters:** Identify students who have outstanding fees.
- **Room Number Search:** Search students using their room number.
- **Admission Date Filter:** Filter students between selected admission dates.
- **Student Reports:** View all student records in a table.
- **Show All:** Display all student records after applying filters.
- **REST API:** Perform student management operations through REST endpoints.
- **Database Management:** Store and manage student information using MySQL.

## 2. Technologies Used

### Backend
- Java 17
- Spring Boot 3.2.5
- Spring Data JPA
- Hibernate
- REST API

### Frontend
- HTML
- CSS
- JavaScript
- Bootstrap

### Database
- MySQL

### Development Tools
- Spring Tools Suite (STS)
- Eclipse IDE
- Maven
- Postman (API testing)

## 3. Requirements

### Software Requirements
- Java Development Kit (JDK 17)
- Spring Tools Suite / Eclipse IDE
- MySQL Server
- MySQL Workbench
- Maven
- Web Browser
- Postman (optional, for API testing)

### Hardware Requirements
- Processor: Intel Core i3 or above
- RAM: Minimum 4 GB
- Storage: Minimum 500 MB free space

## 4. Methods and Operations

The system uses the following methods and operations:

### Student Operations
- `addStudent()` – Add a new student.
- `getAllStudents()` – Retrieve all student records.
- `getStudentById()` – Find a student using ID.
- `updateStudent()` – Update student details.
- `deleteStudent()` – Delete a student record.

### Search and Filter Operations
- `findByRoomNumber()` – Search students by room number.
- `findByPendingFeesGreaterThan()` – Find students with pending fees.
- `findByAdmissionDateBetween()` – Find students within an admission date range.

### Fee Management Operations
- Calculate pending fees.
- Validate fee amounts.
- Check for non-negative fee values.
- Display paid and pending amounts.

## 5. Database Details

**Database Name:** hostel_management

**Table Name:** HostelStudents

| Column Name | Data Type |
|---|---|
| StudentID | INT (Primary Key, Auto Increment) |
| StudentName | VARCHAR(100) |
| RoomNumber | VARCHAR(10) |
| AdmissionDate | DATE |
| FeesPaid | DECIMAL(10,2) |
| PendingFees | DECIMAL(10,2) |

## 6. Project Architecture

The project follows a layered architecture:

- **Controller Layer:** Handles HTTP requests and API endpoints.
- **Service Layer:** Contains business logic and validation.
- **Repository Layer:** Performs database operations.
- **Entity Layer:** Defines database table structure.
- **DTO Layer:** Transfers student data between application layers.
- **Exception Layer:** Handles application errors.

## 7. Installation and Setup

1. Clone the repository:

   ```bash
   git clone YOUR_GITHUB_REPOSITORY_URL
   ```

2. Open the project in Spring Tools Suite or Eclipse.

3. Create a MySQL database named `hostel_management`.

4. Configure MySQL username, password and database details in `application.properties`.

5. Update Maven dependencies.

6. Run the main Spring Boot application.

7. Open the frontend in your web browser.

## 8. How to Run

1. Start the MySQL server.
2. Open the project in STS/Eclipse.
3. Run `HostelApplication.java`.
4. The Spring Boot application starts on port `8080`.
5. Open the frontend interface in your browser.

## 9. API Endpoint

Base URL:

```text
http://localhost:8080/api/v1/hostel-students
```

## 10. Project Objective

The Hostel Management System is developed to simplify hostel administration by managing student information, room details and fee records. It reduces manual work, improves record management and helps administrators track pending fees and generate student reports.
 
 
 
 
 Live_Demo:https://hostel-management-system-production-5d4224e3.up.railway.app/
 
 
 
# Hostel Management System

## 1. Dashboard
![Dashboard](Dashboard.png)

## 2. Add Student
![Add Student](AddStudent.png)

## 3. View Records
![View Records](ViewRecords.png)

## 4. Edit Student
![Edit Student](EditStudent.png)

## 5. Report 1 - Pending Fees by Student ID
![Report 1](PendingFeesByID.png)

## 6. Report 2 - Pending Fees by Admission Date
![Report 2](PendingFeesByDate.png)

## 7. Report 3 - View All Pending Fees
![Report 3](AllPendingFees.png)

### 6. Pending Fees – Filter by Admission Date
![Pending Fees by Date](PendingFeesByDate.png)

### 7. View All Pending Fees Details
![All Pending Fees](AllPendingFees.png)

 
 
 
 
 
 
 
 
 
 
 
 

 
 Add student:












 










Update :













 




Delete :











 



 
 
 




