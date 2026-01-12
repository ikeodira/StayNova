# HotelBooking Application

## Overview
HotelBooking is a comprehensive Spring Boot application designed to manage hotel operations, including room management, booking processing, and user administration. It features a secure RESTful API, integration with Stripe for payments, and email notifications.

## Key Features
*   **User Authentication & Authorization**: Secure login and registration using JWT and Spring Security. Role-based access control (Admin, User).
*   **Room Management**: CRUD operations for hotel rooms, including image handling and room types.
*   **Booking System**: Seamless booking process with availability checks and date validation.
*   **Payment Integration**: Secure payment processing via Stripe.
*   **Email Notifications**: Automated email confirmations for bookings and other events.
*   **User Management**: Profile management and booking history for users.

## Technology Stack
*   **Backend**: Java 21, Spring Boot 3.5.0
*   **Database**: PostgreSQL
*   **Security**: Spring Security, JWT (JSON Web Tokens)
*   **Payment**: Stripe API
*   **Tools & Libraries**:
    *   Maven (Build Tool)
    *   Lombok (Boilerplate reduction)
    *   ModelMapper (DTO mapping)
    *   Java Mail Sender

## Prerequisites
Before running the application, ensure you have the following installed:
*   **Java 21 SDK**
*   **Maven**
*   **PostgreSQL**

## Setup & Installation

1.  **Clone the Repository**
    ```bash
    git clone <repository-url>
    cd HotelBooking
    ```

2.  **Database Configuration**
    *   Create a PostgreSQL database named `hoteldb`.
    *   The application is configured to use `postgres` as the username and `password` as the password by default. You can update these in `src/main/resources/application.properties`.

3.  **Environment Configuration**
    Open `src/main/resources/application.properties` and configure the following:
    *   **Database Credentials**:
        ```properties
        spring.datasource.username=your_db_username
        spring.datasource.password=your_db_password
        ```
    *   **JWT Secret**:
        ```properties
        secretJwtString=your_very_long_secret_key_here
        ```
    *   **Mail Configuration**:
        ```properties
        spring.mail.username=your_email@gmail.com
        spring.mail.password=your_app_password
        ```
    *   **Stripe Keys**:
        ```properties
        stripe.api.public.key=your_stripe_public_key
        stripe.api.secret.key=your_stripe_secret_key
        ```

4.  **Build the Application**
    ```bash
    mvn clean install
    ```

5.  **Run the Application**
    ```bash
    mvn spring-boot:run
    ```
    The application will start on `http://localhost:8080`.

## API Documentation
The application exposes several REST endpoints. Here are some key controllers:

*   **Auth Controller** (`/api/auth`)
    *   `POST /register`: Register a new user
    *   `POST /login`: Login user
*   **Room Controller** (`/api/rooms`)
    *   `POST /add`: Add a new room (Admin)
    *   `PUT /update`: Update room details (Admin)
    *   `GET /all`: Get all rooms
    *   `GET /{id}`: Get room by ID
    *   `GET /delete/{id}`: Delete room (Admin)
    *   `GET /available`: Check room availability
    *   `GET /types`: Get room types
    *   `GET /search`: Search rooms
*   **Booking Controller** (`/api/bookings`)
    *   `POST`: Create a booking
    *   `GET /all`: Get all bookings (Admin)
    *   `GET /{reference}`: Get booking by reference
    *   `PUT /update`: Update booking (Admin)
*   **User Controller** (`/api/users`)
    *   `GET /all`: Get all users (Admin)
    *   `PUT /update`: Update profile
    *   `DELETE /delete`: Delete account
    *   `GET /account`: Get profile details
    *   `GET /bookings`: Get booking history

## Project Structure
```
src/main/java/com/ike/HotelBooking
├── config          # Security and App configurations
├── controllers     # REST Controllers
├── dtos            # Data Transfer Objects
├── entities        # JPA Entities
├── enums           # Enumerations (e.g., Role, BookingStatus)
├── exceptions      # Custom Exception handling
├── payments        # Stripe integration logic
├── repositories    # JPA Repositories
├── security        # JWT and Security filters
└── services        # Business logic
```

## License
This project is licensed under the MIT License.
