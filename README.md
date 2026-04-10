# Student Management System

## Tech Stack
- **Spring Boot**: The core framework used for building the application.
- **Java**: The primary programming language used.
- **Thymeleaf**: View layer for rendering UI.
- **Hibernate**: ORM tool for database interactions.
- **MySQL**: The database used for storing student records.
- **Maven**: Build tool for managing dependencies and building the project.

## Project Structure
```
Student-Management-System/
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   └── test/
├── pom.xml
└── README.md
```

## Installation and Setup
1. **Clone the repository**:
   ```bash
   git clone https://github.com/Milan-Choudhary/Student-Management-System.git
   cd Student-Management-System
   ```
2. **Install dependencies**:
   ```bash
   mvn install
   ```
3. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```
4. **Set up the database**:
   - Create a MySQL database named `student_management`.
   - Update `application.properties` with your database configuration.

## API Documentation
- **GET /students**: Retrieve all students.
- **GET /students/{id}**: Retrieve a student by ID.
- **POST /students**: Add a new student.
- **PUT /students/{id}**: Update a student.
- **DELETE /students/{id}**: Remove a student.

## Usage Examples
- **Retrieve All Students**:
   ```bash
   curl -X GET http://localhost:8080/students
   ```
- **Add a New Student**:
   ```bash
   curl -X POST -H "Content-Type: application/json" -d '{"name":"John Doe", "age":21}' http://localhost:8080/students
   ```

## Testing
- Tests can be run using Maven:
   ```bash
   mvn test
   ```

## Contributing Guidelines
1. Fork the repository.
2. Create a new branch for your feature or bug fix.
3. Commit your changes.
4. Push to the branch.
5. Open a pull request.

## Contact Information
For any inquiries, please reach out:
- **Email**: milanchoudhary@example.com
- **GitHub**: [Milan-Choudhary](https://github.com/Milan-Choudhary)
