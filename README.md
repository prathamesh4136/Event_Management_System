# Event Management System

A simple web-based Event Management System developed using Java and Spring Boot. It allows users to register, log in, view events, and book events. Admins can manage events and view registered users.

## Technologies Used

- Java 21
- Spring Boot
- Spring MVC
- Spring Data JPA
- MySQL
- Hibernate
- Thymeleaf
- HTML and CSS
- Maven

## Features

### User
- User registration and login
- View available events
- Book events

### Admin
- Admin login
- Create new events
- View all events
- View users registered for an event
- Delete events

## Screenshots

### 1. Login Page
![Login Page](screenshots/login.png)

### 2. Registration Page
![Register Page](screenshots/register.png)

### 3. Create Page
![Admin Dashboard](screenshots/create-event.png)

### 4. Admin Events
![Admin Events](screenshots/admin-event.png)

## Database Configuration

1. Create a MySQL database.
2. Configure the database URL, username, and password in `application.properties`.
3. Run the application. Hibernate is configured to update the database tables.

## How to Run

1. Clone this repository:

   ```bash
   git clone https://github.com/YOUR_USERNAME/Event-Management-System.git
   ```

2. Open the project in Eclipse or your preferred IDE.
3. Update MySQL database configuration.
4. Run `EventManagementSystemApplication.java`.
5. Open your browser and visit:

   `http://localhost:8080`

## Author

**Prathamesh Gaikwad**