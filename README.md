# StudyNest - Secure Learning Management System

A comprehensive Spring Boot-based Learning Management System designed for educational institutions, featuring role-based access control, secure authentication, and interactive learning modules.

## 🎯 Problem Statement

Traditional learning management systems often suffer from:
- **Security vulnerabilities** (XSS, SQL injection, session hijacking)
- **Poor user experience** with complex interfaces
- **Lack of role-based access control**
- **Inadequate session management**
- **Missing input validation and sanitization**

## 🚀 Our Solution

StudyNest addresses these challenges by implementing:

### 🔐 Security-First Architecture
- **Custom Authentication System** with enrollment number-based login
- **Comprehensive Input Validation** preventing XSS and injection attacks
- **Secure Session Management** with HttpOnly, Secure, and SameSite cookies
- **CSRF Protection** and security headers (HSTS, CSP, X-Frame-Options)
- **Password Encryption** using BCrypt with minimum 6-character requirement

### 👥 Role-Based Access Control
- **Student Portal**: Access lectures, take tests, view results
- **Professor Dashboard**: Create/manage tests, upload lectures, view analytics
- **Admin Panel**: User management, system configuration, oversight

### 🎓 Interactive Learning Features
- **Video Lecture Streaming** with secure file upload
- **Dynamic Test System** with real-time scoring
- **Progress Tracking** and performance analytics
- **Responsive Design** for all devices

## 🛠️ Technology Stack

- **Backend**: Java 21, Spring Boot 3.2.5, Spring Security 6
- **Database**: H2 (development), MySQL (production)
- **Frontend**: Thymeleaf, HTML5, CSS3, JavaScript
- **Security**: BCrypt, CSRF tokens, Security headers
- **Build Tool**: Maven

## 📋 Prerequisites

- Java 21 or higher
- Maven 3.6+
- MySQL 8.0+ (for production)
- Git

## 🚀 Quick Start

### Development Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/studynest.git
   cd studynest/demo
   ```

2. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```
   
   *Windows users:*
   ```cmd
   mvnw.cmd spring-boot:run
   ```

3. **Access the application**
   - Main application: http://localhost:8080
   - H2 Console: http://localhost:8080/h2-console
     - JDBC URL: `jdbc:h2:mem:testdb`
     - Username: `sa`
     - Password: (leave empty)

### Production Deployment

1. **Set up MySQL database**
   ```sql
   CREATE DATABASE studynest;
   CREATE USER 'studynest_user'@'localhost' IDENTIFIED BY 'your_password';
   GRANT ALL PRIVILEGES ON studynest.* TO 'studynest_user'@'localhost';
   ```

2. **Configure environment variables**
   ```bash
   export DB_USERNAME=studynest_user
   export DB_PASSWORD=your_password
   ```

3. **Build and run**
   ```bash
   ./mvnw clean package -DskipTests
   java -jar -Dspring.profiles.active=prod target/demo-0.0.1-SNAPSHOT.jar
   ```

## 🏗️ Project Structure

```
demo/
├── src/main/java/com/studynest/demo/
│   ├── controller/          # REST controllers
│   ├── model/              # JPA entities
│   ├── repository/         # Data access layer
│   ├── security/           # Security configuration
│   ├── service/            # Business logic
│   └── util/               # Utility classes
├── src/main/resources/
│   ├── static/css/         # Stylesheets
│   ├── templates/          # Thymeleaf templates
│   └── application.properties
└── pom.xml                 # Maven configuration
```

## 🔑 Default Access

### Creating Your First User

1. Navigate to http://localhost:8080/register
2. Fill in the registration form:
   - **Name**: Your full name
   - **Enrollment Number**: Unique identifier (e.g., EN2024001)
   - **Email**: Valid email address
   - **Password**: Minimum 6 characters
   - **Role**: Select STUDENT, PROFESSOR, or ADMIN

### Sample Test Data

For testing purposes, you can create users with these roles:
- **Student**: EN2024001, password: student123
- **Professor**: EN2024002, password: prof123
- **Admin**: EN2024003, password: admin123

## 🔒 Security Features Implemented

### 1. Authentication & Authorization
- Custom UserDetailsService with enrollment number authentication
- BCrypt password encoding
- Role-based method security
- Session fixation protection

### 2. Input Validation & Sanitization
```java
// Example from SecurityUtils.java
public static String sanitizeInput(String input) {
    if (input == null) return null;
    return HtmlUtils.htmlEscape(input.trim());
}
```

### 3. Security Headers
- **HSTS**: Enforces HTTPS connections
- **CSP**: Prevents XSS attacks
- **X-Frame-Options**: Prevents clickjacking
- **X-Content-Type-Options**: Prevents MIME sniffing

### 4. Session Security
```properties
server.servlet.session.cookie.http-only=true
server.servlet.session.cookie.secure=true
server.servlet.session.cookie.same-site=strict
server.servlet.session.timeout=30m
```

## 🧪 Testing

### Run Tests
```bash
./mvnw test
```

### Manual Testing Checklist
- [ ] User registration and login
- [ ] Role-based access control
- [ ] File upload security
- [ ] XSS prevention
- [ ] SQL injection prevention
- [ ] Session management

## 📊 Features Overview

### For Students
- 📚 Access video lectures
- 📝 Take interactive tests
- 📈 View performance analytics
- 🎯 Track learning progress

### For Professors
- 🎥 Upload and manage lectures
- ✏️ Create and edit tests
- 📊 View student performance
- 📋 Manage course content

### For Administrators
- 👥 User management
- 🔧 System configuration
- 📈 Platform analytics
- 🛡️ Security monitoring

## 🚨 Security Best Practices

### For Developers
- Always validate and sanitize user inputs
- Use parameterized queries
- Implement proper error handling
- Follow the principle of least privilege
- Regular security audits

### For Deployment
- Use HTTPS in production
- Set strong database passwords
- Regular security updates
- Monitor application logs
- Backup data regularly

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

### Code Standards
- Follow Java naming conventions
- Add security validations for new endpoints
- Include unit tests for new features
- Update documentation for API changes

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🆘 Support

If you encounter any issues:

1. Check the [Issues](https://github.com/yourusername/studynest/issues) page
2. Review the troubleshooting section below
3. Create a new issue with detailed information

### Common Issues

**Port 8080 already in use:**
```bash
# Kill process using port 8080
netstat -ano | findstr :8080
taskkill /PID <PID> /F
```

**Database connection issues:**
- Verify MySQL is running
- Check database credentials
- Ensure database exists

**Build failures:**
```bash
# Clean and rebuild
./mvnw clean install -DskipTests
```

## 🔮 Future Enhancements

- [ ] Real-time notifications
- [ ] Mobile application
- [ ] Advanced analytics dashboard
- [ ] Integration with external LMS
- [ ] AI-powered recommendations
- [ ] Multi-language support

---

**Built with ❤️ for secure and effective learning**"# studynest" 
