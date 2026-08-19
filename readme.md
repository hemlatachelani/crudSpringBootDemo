# 🎓 Student Management CRUD API

A robust RESTful API built with **Spring Boot** for managing student records. This project demonstrates full CRUD (Create, Read, Update, Delete) operations with **Soft Delete** functionality, allowing records to be hidden rather than permanently removed from the database.

## ✨ Features

- **Create** a new student record.
- **Read** a single student or **Read All** non-deleted students.
- **Update** an existing student's details.
- **Hard Delete** (permanently removes a record).
- **Soft Delete** (marks a record as `deleted=true` without removing it).
- Clean separation of layers: **Controller → Service → Repository**.
- MySQL database integration with **Hibernate ORM**.
- Auto-generation of database tables using `ddl-auto=update`.

---

## 🛠️ Tech Stack

| Technology | Version |
| :--- | :--- |
| **Java** | 25 |
| **Spring Boot** | 4.1.0 |
| **Spring Data JPA** | 4.1.0 |
| **MySQL** | 8.0+ / 9.6 |
| **Hibernate** | 7.4.1.Final |
| **Maven** | 4.0.0 |
| **Tomcat** | 11.0.22 (Embedded) |
| **Postman** | (For API Testing) |

---

## 🚀 Getting Started

### Prerequisites
- **Java 25** or later installed.
- **MySQL Server** installed and running.
- **Maven** installed (or use the Maven wrapper provided).
- **Postman** or any REST client for testing.

### Installation & Setup

1. **Clone the repository:**
   ```bash
   git clone https://github.com/hemlatachelani/crudSpringBootDemo.git
   cd crudSpringBootDemo
   ```

2. **Configure the Database:**
   Open `src/main/resources/application.properties` and update the MySQL credentials to match your setup:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/student_crud_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
   spring.datasource.username=root
   spring.datasource.password=your_password_here
   ```
   *Note: The database will be created automatically if it doesn't exist.*

3. **Build the Project:**
   ```bash
   mvn clean install
   ```

4. **Run the Application:**
   ```bash
   mvn spring-boot:run
   ```
   The server will start on `http://localhost:8080`.

---

## 📂 Project Structure
```
src/
└── main/
    ├── java/
    │   └── in/strikes/crudSpringBootDemo/
    │       ├── controller/      # REST Endpoints (StudentController)
    │       ├── service/         # Business Logic (StudentService)
    │       ├── repository/      # JPA Data Access (StudentRepository)
    │       └── entity/          # Database Model (Student)
    └── resources/
        └── application.properties # Configuration File
```

---

## 📝 API Endpoints

All endpoints are prefixed with `/api/students`.

| Method | Endpoint | Description | Request Body |
| :--- | :--- | :--- | :--- |
| **POST** | `/create` | Add a new student. | ✅ JSON |
| **GET** | `/getAll` | Retrieve all non-deleted students. | ❌ Empty |
| **GET** | `/get/{id}` | Retrieve a specific student by ID. | ❌ Empty |
| **PUT** | `/update/{id}` | Update an existing student by ID. | ✅ JSON |
| **DELETE** | `/delete/{id}` | Permanently delete a student (Hard Delete). | ❌ Empty |
| **PATCH** | `/delete-soft/{id}` | Soft delete a student (sets `deleted=true`). | ❌ Empty |

---

### 📨 Sample Request & Response

**Create Student (POST)**
- **URL:** `http://localhost:8080/api/students/create`
- **Body (JSON):**
```json
{
  "name": "Aditya Sharma",
  "age": 25,
  "rollNo": 104,
  "email": "aditya@test.com",
  "subject": "Spring Boot"
}
```
- **Response (201 CREATED):**
```json
{
  "id": 1,
  "name": "Aditya Sharma",
  "age": 25,
  "rollNo": 104,
  "email": "aditya@test.com",
  "subject": "Spring Boot",
  "deleted": false
}
```

**Soft Delete (PATCH)**
- **URL:** `http://localhost:8080/api/students/delete-soft/1`
- **Response (200 OK):** `record deleted`

---

## 🗄️ Database Schema

The application creates a `student` table with the following structure:

| Column | Type | Description |
| :--- | :--- | :--- |
| `id` | `BIGINT` | Primary Key (Auto Increment) |
| `name` | `VARCHAR(255)` | Student's full name |
| `age` | `INT` | Student's age |
| `roll_no` | `INT` | Roll number |
| `email` | `VARCHAR(255)` | Email address |
| `subject` | `VARCHAR(255)` | Enrolled subject |
| `deleted` | `BIT` | Soft delete flag (`0` = Active, `1` = Deleted) |

*Note: All `GET` queries automatically filter out records where `deleted = true`.*

---

## 🧪 Testing with Postman

1. Import the endpoints above into Postman.
2. For `POST` and `PUT` requests:
    - Go to the **Body** tab.
    - Select `raw`.
    - Choose `JSON` from the dropdown.
    - Paste the sample JSON payload.
3. Hit **Send** and observe the response!

---

## 🤝 Contributing

Contributions are what make the open-source community such an amazing place to learn. Any contributions you make are **greatly appreciated**.

1. Fork the Project.
2. Create your Feature Branch (`git checkout -b feature/AmazingFeature`).
3. Commit your Changes (`git commit -m 'Add some AmazingFeature'`).
4. Push to the Branch (`git push origin feature/AmazingFeature`).
5. Open a Pull Request.

---

## 📄 License

Distributed under the MIT License. See `LICENSE` for more information.

---

## 📬 Contact

Hemlata Chelani - [Hemlata Chelani](https://www.linkedin.com/in/hemlata-chelani/) - hemlatachelani@gmail.com

Project Link: [https://github.com/hemlatachelani/crudSpringBootDemo](https://github.com/your-username/crudSpringBootDemo)

---

