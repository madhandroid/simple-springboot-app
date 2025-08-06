# Simple Spring Boot Application

A basic Spring Boot REST API application designed for CI/CD pipeline testing with Jenkins, Docker, SonarQube, and Trivy integration.

## 📋 Project Structure

```
simple-springboot-app/
├── 📄 Dockerfile                    # Container build instructions
├── 📄 pom.xml                       # Maven build configuration
├── 📄 Jenkinsfile                   # CI/CD pipeline definition
├── 📄 README.md                     # Project documentation
├── 📂 src/
│   ├── 📂 main/
│   │   ├── 📂 java/
│   │   │   └── 📂 com/example/demo/
│   │   │       ├── 📄 DemoApplication.java      # Main Spring Boot class
│   │   │       └── 📄 HelloController.java      # REST controller
│   │   └── 📂 resources/
│   │       └── 📄 application.properties        # App configuration
│   └── 📂 test/
│       └── 📂 java/
│           └── 📂 com/example/demo/
│               ├── 📄 HelloControllerTest.java           # Unit tests
│               └── 📄 DemoApplicationIntegrationTest.java # Integration tests
└── 📂 target/                       # Build artifacts (generated)
    └── 📄 demo-1.0.0.jar           # Executable JAR file
```

## 🚀 Features

- **RESTful API** with multiple endpoints
- **Health Check** endpoints for monitoring
- **Actuator** integration for application metrics
- **Comprehensive Testing** (Unit & Integration tests)
- **Docker** containerization
- **CI/CD Ready** with Jenkins pipeline
- **Code Quality** analysis with SonarQube
- **Security Scanning** with Trivy

## 🛠️ Prerequisites

- Java 17
- Maven 3.8.7
- Docker (for containerization)
- Jenkins (for CI/CD)
- SonarQube (for code analysis)
- Trivy (for security scanning)

## 📦 Building the Application

### Local Build

```bash
# Clone the repository
git clone https://github.com/madhandroid/simple-springboot-app.git
cd simple-springboot-app

# Build the application
mvn clean package

# Run the application
java -jar target/demo-1.0.0.jar
```

### Docker Build

```bash
# Build Docker image
docker build -t madhandroid/javapp:v1 .

# Run container
docker run -p 8080:8080 madhandroid/javapp:v1
```

## 🔍 Testing

### Unit Tests
```bash
mvn test
```

### Integration Tests
```bash
mvn verify
```

### Code Coverage
```bash
mvn jacoco:report
```

## 🌐 API Endpoints

Once the application is running, you can access the following endpoints:

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/hello` | Simple greeting message |
| GET | `/api/hello/{name}` | Personalized greeting |
| GET | `/api/health` | Application health status |
| GET | `/api/info` | Application information |
| POST | `/api/echo` | Echo service for testing |
| GET | `/api/calculate?a=X&b=Y` | Simple calculator |
| GET | `/api/` | Welcome message |

### Actuator Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/actuator/health` | Spring Boot health check |
| GET | `/actuator/info` | Application info |
| GET | `/actuator/metrics` | Application metrics |

## 📝 Example API Calls

### GET Requests
```bash
# Hello World
curl http://localhost:8080/api/hello

# Personalized greeting
curl http://localhost:8080/api/hello/YourName

# Health check
curl http://localhost:8080/api/health

# Calculator
curl "http://localhost:8080/api/calculate?a=10&b=5"
```

### POST Request
```bash
# Echo service
curl -X POST http://localhost:8080/api/echo \
  -H "Content-Type: application/json" \
  -d '{"message": "Hello from API"}'
```

## 🔧 Configuration

The application can be configured via `application.properties`:

- **Server Port**: `server.port=8080`
- **Context Path**: `server.servlet.context-path=/`
- **Actuator Endpoints**: Configured for health, info, metrics
- **Logging**: Configurable log levels and patterns

## 🏗️ CI/CD Pipeline

The Jenkins pipeline includes the following stages:

1. **Git Checkout** - Source code retrieval
2. **Unit Tests** - Maven unit test execution
3. **Integration Tests** - Maven integration test execution
4. **Static Code Analysis** - SonarQube analysis
5. **Quality Gate** - SonarQube quality gate check
6. **Maven Build** - Application packaging
7. **Docker Image Build** - Container creation
8. **Security Scan** - Trivy vulnerability scanning
9. **Docker Push** - Image push to DockerHub
10. **Cleanup** - Local image cleanup

## 🐳 Docker Configuration

The Dockerfile includes:

- **Base Image**: OpenJDK 21 JRE Slim
- **Security**: Non-root user execution
- **Health Check**: Built-in health monitoring
- **Optimized JVM**: Container-optimized settings
- **Port**: Exposes 8080

## 📊 Monitoring & Health Checks

The application provides comprehensive monitoring:

- **Application Health**: `/api/health`
- **Actuator Health**: `/actuator/health`
- **Docker Health Check**: Built into container
- **Application Info**: Version and runtime details

## 🚀 Deployment

### Manual Deployment
```bash
java -jar target/demo-1.0.0.jar
```

### Docker Deployment
```bash
docker run -d -p 8080:8080 --name spring-app madhandroid/javapp:v1
```

### Production Considerations

- Use environment-specific profiles
- Configure external logging
- Set up proper monitoring
- Implement security measures
- Use secrets management

## 📈 Performance & Scaling

The application is configured for optimal performance:

- **JVM Options**: `-Xmx512m -Xms256m` for containerized environments
- **Spring Boot Actuator**: For application metrics and monitoring
- **Lightweight**: Minimal dependencies for faster startup
- **Stateless**: Can be easily scaled horizontally

## 🔐 Security

Security features implemented:

- **Non-root Docker user**: Runs with limited privileges
- **Input validation**: Basic validation on API endpoints
- **Actuator security**: Limited endpoint exposure
- **Container security**: Trivy scanning in CI/CD pipeline

## 🧪 Quality Assurance

- **Unit Tests**: Comprehensive controller testing
- **Integration Tests**: End-to-end API testing
- **Code Coverage**: Jacoco reporting
- **Static Analysis**: SonarQube integration
- **Security Scanning**: Trivy vulnerability detection

## 🐛 Troubleshooting

### Common Issues

1. **Port Already in Use**
   ```bash
   # Change port in application.properties
   server.port=8081
   ```

2. **Java Version Mismatch**
   ```bash
   # Verify Java version
   java -version
   mvn -version
   ```

3. **Docker Build Issues**
   ```bash
   # Clean build
   mvn clean package
   docker system prune -f
   ```

### Logs

```bash
# Application logs
tail -f logs/application.log

# Docker logs
docker logs spring-app

# Check application status
curl http://localhost:8080/actuator/health
```

## 📚 Technologies Used

- **Java 21** - Programming language
- **Spring Boot 3.3.6** - Framework
- **Maven** - Build tool
- **JUnit 5** - Testing framework
- **Docker** - Containerization
- **Jenkins** - CI/CD pipeline
- **SonarQube** - Code quality analysis
- **Trivy** - Security scanning
- **Jacoco** - Code coverage

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/new-feature`)
3. Commit changes (`git commit -am 'Add new feature'`)
4. Push to branch (`git push origin feature/new-feature`)
5. Create a Pull Request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👨‍💻 Author

**madhandroid**
- GitHub: [@madhandroid](https://github.com/madhandroid)

## 🆘 Support

If you encounter any issues or have questions:

1. Check the [Issues](https://github.com/madhandroid/simple-springboot-app/issues) page
2. Create a new issue with detailed information
3. Contact the maintainer

## 🎯 Future Enhancements

- Database integration (H2/PostgreSQL)
- Authentication & Authorization
- API documentation with Swagger/OpenAPI
- Caching implementation
- Message queue integration
- Microservices architecture migration

---

**Happy Coding! 🚀**