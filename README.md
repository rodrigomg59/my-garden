# MyGarden 🌱

A Spring Boot REST API for managing your personal garden or plant collection. Keep track of your plants, their details, and manage your gardening activities through a simple and intuitive API.

## 🚀 Features

- RESTful API for plant management
- CRUD operations for plants
- Built with Spring Boot 3.5.3
- Java 21
- MapStruct for object mapping
- Lombok for reducing boilerplate code
- OpenAPI/Swagger documentation
- H2 Database (in-memory by default)

## 🛠️ Prerequisites

- Java 21 or later
- Maven 3.6.0 or later
- Your favorite IDE (IntelliJ IDEA, VS Code, Eclipse, etc.)

## 🚀 Getting Started

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/myGarden.git
   cd myGarden
   ```

2. **Build the application**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8080`

## 📚 API Documentation

Once the application is running, you can access the following:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI Documentation**: http://localhost:8080/v3/api-docs

## 🌿 Available Endpoints

### Plants

- `GET /api/v1/plants` - Get all plants
- `GET /api/v1/plants/{id}` - Get a specific plant by ID
- `POST /api/v1/plants` - Create a new plant
- `PUT /api/v1/plants/{id}` - Update an existing plant
- `DELETE /api/v1/plants/{id}` - Delete a plant

## 🛠️ Project Structure

```
src/
├── main/
│   ├── java/com/rsouza/myGarden/
│   │   ├── MyGardenApplication.java    # Main application class
│   │   ├── domain/                     # Domain models
│   │   ├── infrastructure/
│   │   │   ├── mapper/                # MapStruct mappers
│   │   │   └── repository/             # Data access layer
│   │   └── rest/                       # REST controllers and DTOs
│   └── resources/
│       └── application.properties      # Application configuration
└── test/                               # Test files
```

## 🧪 Testing

Run the tests using:
```bash
mvn test
```

## 📝 Database

By default, the application uses an in-memory H2 database. You can access the H2 console at:
- **H2 Console**: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:mygarden`
  - Username: `sa`
  - Password: (leave empty)

## 🔧 Configuration

Edit `src/main/resources/application.properties` to configure:
- Server port
- Database connection
- Logging levels
- And more...

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## 📄 License

This project is licensed under the MIT License - see the file for details.

---

🌱 Happy Gardening! 🌿
