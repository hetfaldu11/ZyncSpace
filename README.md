# ZyncSpace – Collaboration Platform

A Slack-like collaboration platform built with Spring Boot that enables departments, projects, and teams to manage tasks and communicate through channels.

---

## Project Overview

ZyncSpace is a comprehensive collaboration platform designed to streamline team communication and project management within organizations. The system allows:

- **Departments** to organize their projects and teams
- **Projects** to be managed with dedicated channels and tasks
- **Teams** to collaborate through channel-based messaging
- **Tasks** to be assigned, tracked, and updated throughout their lifecycle
- **Role-based access control** to ensure secure and appropriate access to resources

The platform provides a REST API backend that supports user authentication, department management, project lifecycle tracking, task assignment, and real-time-style messaging through channels.

---

## Features

### Core Functionality

- **User Management with Roles**
  - User registration and authentication
  - Role-based access control (ADMIN, USER, MANAGER)
  - User profile management

- **Department Management**
  - Create and manage organizational departments
  - Department-wise project organization
  - Department member tracking

- **Department-wise Project Management**
  - Create projects under specific departments
  - Track project status (PLANNING, IN_PROGRESS, COMPLETED, ON_HOLD)
  - Project lifecycle management
  - Project member assignment

- **Task Assignment and Tracking**
  - Create and assign tasks to users
  - Task status management (TODO, IN_PROGRESS, DONE, BLOCKED)
  - Task priority and deadline tracking
  - Link tasks to specific projects

- **Channel-based Communication**
  - Create channels within projects
  - Public and private channel support
  - Channel member management

- **Message System (REST-based Chat)**
  - Send and receive messages in channels
  - Message history retrieval
  - User-to-channel messaging

- **Project Lifecycle Management**
  - Track projects from planning to completion
  - Update project status dynamically
  - Monitor project progress

- **Role-Based Access Control (RBAC)**
  - Secure endpoints based on user roles
  - Fine-grained permission management

- **Basic Authentication**
  - Spring Security integration
  - BCrypt password encoding
  - Session-based authentication

- **Global Exception Handling**
  - Centralized error handling with @RestControllerAdvice
  - Clean JSON error responses
  - Custom exceptions for different scenarios
  - Consistent error format across all endpoints

---

## Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| **Java** | 17+ | Core programming language |
| **Spring Boot** | 3.2.3 | Application framework |
| **Spring Data JPA** | - | Database ORM and data access |
| **Spring Security** | - | Authentication and authorization |
| **MySQL** | 8.0+ | Relational database |
| **Lombok** | - | Reduce boilerplate code |
| **Maven** | 3.6+ | Build and dependency management |
| **Postman** | - | API testing and documentation |

---

## Project Structure

```
com.zynkspace
├── controller          # REST API endpoints
│   ├── AuthController
│   ├── DepartmentController
│   ├── ProjectController
│   ├── TaskController
│   ├── ChannelController
│   ├── MessageController
│   └── UserController
│
├── service            # Business logic layer
│   ├── AuthService
│   ├── DepartmentService
│   ├── ProjectService
│   ├── TaskService
│   ├── ChannelService
│   ├── MessageService
│   └── UserService
│
├── repository         # Data access layer (JPA)
│   ├── UserRepository
│   ├── DepartmentRepository
│   ├── ProjectRepository
│   ├── TaskRepository
│   ├── ChannelRepository
│   └── MessageRepository
│
├── entity            # JPA entities
│   ├── User
│   ├── Role (enum)
│   ├── Department
│   ├── Project
│   ├── ProjectStatus (enum)
│   ├── Task
│   ├── TaskStatus (enum)
│   ├── Channel
│   └── Message
│
├── config            # Configuration classes
│   └── SecurityConfig
│
├── dto               # Data Transfer Objects
│
└── exception         # Custom exception handlers
    ├── GlobalExceptionHandler
    └── ResourceNotFoundException
```

---

## Entity Relationship Overview

The system is built around the following entity relationships:

### Core Relationships

- **Department → Projects** (One-to-Many)
  - A department can have multiple projects
  - Each project belongs to one department

- **Project → Tasks** (One-to-Many)
  - A project contains multiple tasks
  - Each task is associated with one project

- **Project → Channels** (One-to-Many)
  - A project can have multiple communication channels
  - Each channel belongs to one project

- **Channel → Messages** (One-to-Many)
  - A channel contains multiple messages
  - Each message is posted in one channel

- **User → Tasks** (Many-to-Many)
  - Users can be assigned to multiple tasks
  - Tasks can have multiple assigned users

- **User → Projects** (Many-to-Many)
  - Users can be members of multiple projects
  - Projects can have multiple team members

- **User → Departments** (Many-to-One)
  - Users belong to departments
  - Departments have multiple users

---

## API Endpoints

### Authentication

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/auth/register` | Register a new user | No |
| POST | `/api/auth/login` | User login | No |

### Department Management

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/departments` | Create a new department | Yes |
| GET | `/api/departments` | Get all departments | Yes |
| GET | `/api/departments/{id}` | Get department by ID | Yes |
| PUT | `/api/departments/{id}` | Update department | Yes |
| DELETE | `/api/departments/{id}` | Delete department | Yes |

### Project Management

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/departments/{id}/projects` | Create project in department | Yes |
| GET | `/api/departments/{id}/projects` | Get all projects in department | Yes |
| GET | `/api/projects/{id}` | Get project by ID | Yes |
| PUT | `/api/projects/{id}` | Update project | Yes |
| PUT | `/api/projects/{id}/status` | Update project status | Yes |
| DELETE | `/api/projects/{id}` | Delete project | Yes |

### Task Management

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/tasks` | Create a new task | Yes |
| GET | `/api/tasks` | Get all tasks | Yes |
| GET | `/api/tasks/{id}` | Get task by ID | Yes |
| PUT | `/api/tasks/{id}` | Update task | Yes |
| PUT | `/api/tasks/{id}/status` | Update task status | Yes |
| DELETE | `/api/tasks/{id}` | Delete task | Yes |

### Channel Management

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/projects/{id}/channels` | Create channel in project | Yes |
| GET | `/api/projects/{id}/channels` | Get all channels in project | Yes |
| GET | `/api/channels/{id}` | Get channel by ID | Yes |
| PUT | `/api/channels/{id}` | Update channel | Yes |
| DELETE | `/api/channels/{id}` | Delete channel | Yes |

### Message Management

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/channels/{id}/messages` | Send message to channel | Yes |
| GET | `/api/channels/{id}/messages` | Get all messages in channel | Yes |
| GET | `/api/messages/{id}` | Get message by ID | Yes |
| DELETE | `/api/messages/{id}` | Delete message | Yes |

### User Management

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| GET | `/api/users` | Get all users | Yes |
| GET | `/api/users/{id}` | Get user by ID | Yes |
| PUT | `/api/users/{id}` | Update user | Yes |
| DELETE | `/api/users/{id}` | Delete user | Yes |

---

## Exception Handling

### Global Exception Handler

ZyncSpace implements centralized exception handling using Spring's `@RestControllerAdvice` to provide consistent error responses across all API endpoints.

### Exception Types

**1. ResourceNotFoundException (404)**
- Thrown when a requested resource is not found
- Returns HTTP 404 status code

**2. RuntimeException (400)**
- Thrown for general runtime errors and validation failures
- Returns HTTP 400 status code

**3. General Exception (500)**
- Catches all unexpected errors
- Returns HTTP 500 status code

### Error Response Format

All exceptions return a consistent JSON structure:

```json
{
  "message": "Error description",
  "status": 404
}
```

### Example Error Responses

**Resource Not Found (404)**
```json
{
  "message": "Department not found with id: 1",
  "status": 404
}
```

**Bad Request (400)**
```json
{
  "message": "Access denied: Only the project lead can perform this action",
  "status": 400
}
```

**Internal Server Error (500)**
```json
{
  "message": "Something went wrong",
  "status": 500
}
```

### Implementation Details

- **GlobalExceptionHandler**: Centralized exception handling class
- **ResourceNotFoundException**: Custom exception for not found scenarios
- All service methods throw appropriate exceptions
- No need for try-catch blocks in controllers

---

## Authentication

### Basic Authentication

ZyncSpace uses **Spring Security Basic Authentication** for securing API endpoints.

- **Authentication Type**: HTTP Basic Auth
- **Username**: User's email address
- **Password**: User's password (stored as BCrypt hash in database)

### How It Works

1. User registers via `/api/auth/register` with email and password
2. Password is encrypted using BCrypt before storing in database
3. For subsequent requests, client sends email and password in Authorization header
4. Spring Security validates credentials against database
5. If valid, request proceeds; otherwise, 401 Unauthorized is returned

### Example Authorization Header

```
Authorization: Basic base64(email:password)
```

---

## How to Run the Project

### Prerequisites

- **JDK 17** or higher installed
- **Maven 3.6+** installed
- **MySQL 8.0+** running
- **Git** (for cloning)

### Step-by-Step Setup

1. **Clone the Repository**
   ```bash
   git clone <repository-url>
   cd zyncspace
   ```

2. **Configure MySQL Database**
   
   Create a database in MySQL:
   ```sql
   CREATE DATABASE zynkspace_db;
   ```

3. **Update Database Configuration**
   
   Edit `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/zynkspace_db
   spring.datasource.username=root
   spring.datasource.password=your_password
   ```

4. **Open Project in IntelliJ IDEA**
   - Open IntelliJ IDEA
   - File → Open → Select project folder
   - Wait for Maven dependencies to download

5. **Run the Application**
   
   Using Maven:
   ```bash
   mvn spring-boot:run
   ```
   
   Or run `ZynkSpaceApplication.java` directly from IntelliJ

6. **Verify Application is Running**
   
   Open browser or Postman and test:
   ```
   GET http://localhost:8080/api/test
   ```
   
   Expected response: `"Application is running"`

---

## How to Test APIs

### Using Postman

1. **Import Collection** (if available) or create requests manually

2. **Set Up Authentication**
   - Go to Authorization tab
   - Select Type: **Basic Auth**
   - Username: `user@example.com`
   - Password: `password123`

3. **Test Endpoints**

### Example API Requests

#### 1. Register a New User

```http
POST http://localhost:8080/api/auth/register
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123",
  "role": "USER"
}
```

#### 2. Create a Department

```http
POST http://localhost:8080/api/departments
Authorization: Basic john@example.com:password123
Content-Type: application/json

{
  "name": "Engineering",
  "description": "Software Development Department"
}
```

#### 3. Create a Project

```http
POST http://localhost:8080/api/departments/1/projects
Authorization: Basic john@example.com:password123
Content-Type: application/json

{
  "name": "Mobile App Development",
  "description": "Build iOS and Android apps",
  "status": "PLANNING"
}
```

#### 4. Create a Task

```http
POST http://localhost:8080/api/tasks
Authorization: Basic john@example.com:password123
Content-Type: application/json

{
  "title": "Design login screen",
  "description": "Create UI mockups for login",
  "status": "TODO",
  "projectId": 1,
  "assignedUserId": 1
}
```

#### 5. Update Task Status

```http
PUT http://localhost:8080/api/tasks/1/status
Authorization: Basic john@example.com:password123
Content-Type: application/json

{
  "status": "IN_PROGRESS"
}
```

#### 6. Create a Channel

```http
POST http://localhost:8080/api/projects/1/channels
Authorization: Basic john@example.com:password123
Content-Type: application/json

{
  "name": "general",
  "description": "General project discussions",
  "isPrivate": false
}
```

#### 7. Send a Message

```http
POST http://localhost:8080/api/channels/1/messages
Authorization: Basic john@example.com:password123
Content-Type: application/json

{
  "content": "Hello team! Let's start the sprint planning."
}
```

#### 8. Get Channel Messages

```http
GET http://localhost:8080/api/channels/1/messages
Authorization: Basic john@example.com:password123
```

---

## Sample Flow (Complete Workflow)

Here's a typical workflow demonstrating how the system works end-to-end:

### Scenario: Setting Up a New Project

**Step 1: Create Department**
- Admin creates "Engineering" department
- Department serves as organizational unit

**Step 2: Register Users**
- Team members register with their emails
- Users are assigned roles (ADMIN, MANAGER, USER)

**Step 3: Create Project**
- Manager creates "Mobile App" project under Engineering
- Project status set to PLANNING
- Team members added to project

**Step 4: Create Tasks**
- Manager breaks down project into tasks:
  - "Design UI mockups" → assigned to Designer
  - "Setup backend API" → assigned to Backend Dev
  - "Implement authentication" → assigned to Full-stack Dev
- Each task has status, priority, and deadline

**Step 5: Create Communication Channels**
- Create "general" channel for team discussions
- Create "dev-updates" channel for technical updates
- Create "design-review" private channel for design team

**Step 6: Team Collaboration**
- Team members send messages in channels
- Discuss requirements, share updates
- Coordinate work through channel communication

**Step 7: Track Progress**
- Developers update task status:
  - TODO → IN_PROGRESS → DONE
- Manager monitors task completion
- Project status updated: PLANNING → IN_PROGRESS

**Step 8: Project Completion**
- All tasks marked as DONE
- Final review in channels
- Project status updated to COMPLETED

### Benefits of This Flow

- **Organized Structure**: Clear hierarchy (Department → Project → Tasks)
- **Transparent Communication**: All discussions in channels
- **Progress Tracking**: Real-time task status updates
- **Accountability**: Tasks assigned to specific users
- **Collaboration**: Team members stay connected through channels

---

## Future Enhancements

### Planned Features

- **WebSocket Integration**
  - Real-time message delivery
  - Live notifications
  - Online user presence indicators

- **JWT Authentication**
  - Token-based authentication
  - Stateless API design
  - Refresh token mechanism

- **File Sharing**
  - Upload files to channels
  - Attach files to tasks
  - Document management system

- **Notifications System**
  - Email notifications
  - In-app notifications
  - Task deadline reminders
  - Mention alerts (@username)

- **Advanced Search**
  - Search messages across channels
  - Filter tasks by multiple criteria
  - Full-text search capabilities

- **Analytics Dashboard**
  - Project progress visualization
  - Task completion metrics
  - Team productivity insights

- **Mobile Application**
  - Native iOS and Android apps
  - Push notifications
  - Offline support

- **Integration APIs**
  - GitHub integration
  - Jira sync
  - Slack import/export

---

## Database Schema

The application uses MySQL with JPA auto-generation. Key tables include:

- `users` - User accounts and authentication
- `departments` - Organizational departments
- `projects` - Project information
- `tasks` - Task details and assignments
- `channels` - Communication channels
- `messages` - Chat messages
- `user_projects` - Many-to-many relationship
- `user_tasks` - Task assignments

---

## Troubleshooting

### Common Issues

**Issue**: Application fails to start
- **Solution**: Check MySQL is running and credentials are correct

**Issue**: 401 Unauthorized on API calls
- **Solution**: Verify Basic Auth credentials are set correctly in Postman

**Issue**: 404 Resource Not Found
- **Solution**: Verify the resource ID exists in the database

**Issue**: 400 Bad Request
- **Solution**: Check the error message for validation details or access control issues

**Issue**: Database connection error
- **Solution**: Ensure `zynkspace_db` database exists in MySQL

**Issue**: Port 8080 already in use
- **Solution**: Change port in `application.properties`:
  ```properties
  server.port=8081
  ```

---

## Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

---

## License

This project is developed for educational and evaluation purposes.

---

## Conclusion

ZyncSpace demonstrates a comprehensive collaboration platform built with modern Spring Boot practices. The system showcases:

- **Clean Architecture**: Separation of concerns with controller-service-repository pattern
- **Scalable Design**: Entity relationships designed for growth
- **Security Best Practices**: Spring Security with encrypted passwords
- **RESTful API Design**: Standard HTTP methods and status codes
- **Exception Handling**: Centralized error handling with consistent responses
- **Real-world Application**: Solves actual team collaboration challenges

The platform is designed with scalability in mind, allowing for easy addition of new features like WebSocket support, advanced analytics, and third-party integrations. The modular architecture ensures that the system can grow with organizational needs while maintaining code quality and performance.

---

**Built with ❤️ using Spring Boot**

For questions or support, please open an issue in the repository.
