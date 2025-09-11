# StudyNest - Learning Management System

A modern, secure Learning Management System built with Spring Boot that enables students and professors to manage courses, lectures, and assessments effectively.

## 🎯 Problem Statement

Traditional learning management systems often suffer from:
- **Security vulnerabilities** (XSS, SQL injection, weak authentication)
- **Poor user experience** with outdated interfaces
- **Limited role-based access control**
- **Inefficient file management** for lectures and resources
- **Lack of real-time progress tracking**

## 💡 Solution

StudyNest addresses these challenges by providing:
- **Secure authentication** with enrollment number-based login
- **Modern, responsive UI** with dark theme and smooth animations
- **Role-based access control** (Student, Professor, Admin)
- **Secure file upload** for lectures and resources
- **Real-time test management** and result tracking
- **Comprehensive security measures** against common web vulnerabilities

## 🚀 Features

### Core Functionality
- **User Management**: Registration, authentication, and profile management
- **Role-Based Access**: Different interfaces for Students, Professors, and Admins
- **Lecture Management**: Upload, view, and organize educational content
- **Test System**: Create, take, and grade assessments
- **Results Tracking**: Monitor student progress and performance
- **Admin Panel**: User management and system administration

### Security Features
- **Input Validation & Sanitization**: Prevents XSS and injection attacks
- **Secure Session Management**: HttpOnly, Secure, SameSite cookies
- **CSRF Protection**: Built-in Spring Security CSRF tokens
- **Password Security**: BCrypt hashing with minimum length requirements
- **File Upload Security**: Type validation and secure storage
- **SQL Injection Prevention**: Parameterized queries with JPA

## 🛠️ Technology Stack

- **Backend**: Java 21, Spring Boot 3.5.5, Spring Security 6
- **Database**: H2 (development), MySQL (production)
- **Frontend**: Thymeleaf, HTML5, CSS3, JavaScript
- **Build Tool**: Maven
- **Security**: Spring Security with custom authentication
- **File Storage**: Local file system with secure handling

## 📋 Prerequisites

- Java 21 or higher
- Maven 3.6+
- MySQL 8.0+ (for production)
- Git

## 🔧 Setup Instructions

### 1. Clone the Repository
```bash
git clone https://github.com/yourusername/studynest.git
cd studynest/demo
```

### 2. Development Setup (H2 Database)
```bash
# Run with default H2 database
./mvnw spring-boot:run

# Or on Windows
mvnw.cmd spring-boot:run
```

The application will start on `http://localhost:8080`

**H2 Console**: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (leave empty)

### 3. Production Setup (MySQL)

#### Create MySQL Database
```sql
CREATE DATABASE studynest;
CREATE USER 'studynest_user'@'localhost' IDENTIFIED BY 'your_secure_password';
GRANT ALL PRIVILEGES ON studynest.* TO 'studynest_user'@'localhost';
FLUSH PRIVILEGES;
```

#### Set Environment Variables
```bash
export DB_URL=jdbc:mysql://localhost:3306/studynest
export DB_USERNAME=studynest_user
export DB_PASSWORD=your_secure_password
export DB_PLATFORM=org.hibernate.dialect.MySQL8Dialect
```

#### Run Application
```bash
java -jar target/StudyNest-0.0.1-SNAPSHOT.jar
```

## 👤 Admin Account Creation

### Method 1: First User Registration
1. Register the first user through `/register`
2. Use the admin access endpoint: `/admin-access`
3. Enter the enrollment number to promote to admin

### Method 2: Direct Database Update
```sql
UPDATE users SET role = 'ADMIN' WHERE enrollment_number = 'your_enrollment_number';
```

### Method 3: Application Endpoint
Visit: `http://localhost:8080/make-admin?enrollment=YOUR_ENROLLMENT_NUMBER`

## 📁 Project Structure

```
src/main/java/com/studynest/demo/
├── controller/          # REST controllers and web endpoints
├── model/              # JPA entities (User, Test, Lecture, etc.)
├── repository/         # Data access layer
├── service/           # Business logic layer
├── security/          # Security configuration and custom components
├── config/           # Application configuration
└── util/            # Utility classes

src/main/resources/
├── templates/        # Thymeleaf HTML templates
├── static/css/      # Stylesheets
└── application.properties
```

## 🐛 Known Issues & Solutions

### 1. File Upload Issues
**Problem**: Large files fail to upload
**Solution**: Increase file size limits in `application.properties`:
```properties
spring.servlet.multipart.max-file-size=100MB
spring.servlet.multipart.max-request-size=100MB
```

### 2. Database Connection Issues
**Problem**: Connection refused to MySQL
**Solutions**:
- Ensure MySQL is running: `sudo systemctl start mysql`
- Check credentials and database exists
- Verify firewall settings
- Use H2 for development: Remove MySQL environment variables

### 3. Session Timeout Issues
**Problem**: Users get logged out frequently
**Solution**: Adjust session timeout in `application.properties`:
```properties
server.servlet.session.timeout=30m
```

### 4. CSS/JS Not Loading
**Problem**: Static resources return 404
**Solutions**:
- Clear browser cache
- Check file paths in templates
- Verify `WebConfig.java` resource handlers
- Ensure files are in `src/main/resources/static/`

### 5. H2 Console Access Denied
**Problem**: Cannot access H2 console in production
**Solution**: H2 console is disabled in production for security. Use MySQL or enable with:
```properties
spring.h2.console.enabled=true
```

### 6. Role-Based Access Issues
**Problem**: Users can access unauthorized pages
**Solutions**:
- Check `SecurityConfig.java` URL patterns
- Verify user roles in database
- Clear browser cookies and re-login
- Check Thymeleaf security expressions

## 🔒 Security Considerations

### For Production Deployment:
1. **Change Default Passwords**: Update all default credentials
2. **Use HTTPS**: Configure SSL certificates
3. **Environment Variables**: Never hardcode sensitive data
4. **Database Security**: Use strong passwords and limited privileges
5. **Regular Updates**: Keep dependencies updated
6. **Monitoring**: Implement logging and monitoring
7. **Backup Strategy**: Regular database backups

### Security Headers Implemented:
- Content Security Policy (CSP)
- HTTP Strict Transport Security (HSTS)
- X-Frame-Options
- X-Content-Type-Options
- CSRF Protection

## 🧪 Testing

### Run Tests
```bash
./mvnw test
```

### Manual Testing Checklist:
- [ ] User registration and login
- [ ] Role-based page access
- [ ] File upload functionality
- [ ] Test creation and taking
- [ ] Admin user management
- [ ] Security headers present
- [ ] Input validation working

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch: `git checkout -b feature-name`
3. Commit changes: `git commit -am 'Add feature'`
4. Push to branch: `git push origin feature-name`
5. Submit a Pull Request

### Development Guidelines:
- Follow Spring Boot best practices
- Add input validation for all user inputs
- Include security tests for new features
- Update documentation for new features
- Use meaningful commit messages

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🆘 Support

For issues and questions:
1. Check the [Known Issues](#-known-issues--solutions) section
2. Search existing GitHub issues
3. Create a new issue with detailed description
4. Include error logs and environment details

## 🔄 Version History

- **v1.0.0**: Initial release with core LMS functionality
- **v1.1.0**: Enhanced security features and UI improvements
- **v1.2.0**: Added comprehensive input validation and error handling

---

**Built with ❤️ for modern education**