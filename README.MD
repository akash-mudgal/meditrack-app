# MediTrack - Clinic & Appointment Management System

[![Java](https://img.shields.io/badge/Java-17+-orange.svg)](https://www.oracle.com/java/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Status](https://img.shields.io/badge/Status-Active-success.svg)]()

> A comprehensive clinic and appointment management system built with Core Java, demonstrating object-oriented programming principles, SOLID design patterns, and enterprise Java features.

---

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Architecture](#architecture)
- [Project Structure](#project-structure)
- [Quick Start](#quick-start)
- [Usage Guide](#usage-guide)
- [Technical Highlights](#technical-highlights)
- [Documentation](#documentation)
- [Sample Output](#sample-output)
- [Contributing](#contributing)
- [License](#license)

---

## 🎯 Overview

**MediTrack** is a modular, object-oriented clinic management system that handles:
- Doctor registration and management
- Patient records and medical history
- Appointment scheduling and tracking
- Billing and payment processing
- AI-powered diagnosis suggestions

This project is designed as an educational tool to demonstrate:
- ✅ Strong OOP design (Inheritance, Encapsulation, Polymorphism, Abstraction)
- ✅ SOLID principles implementation
- ✅ Standard Java features (Collections, Exceptions, I/O, Serialization)
- ✅ Advanced topics (Concurrency, Design Patterns, Streams, Generics)
- ✅ Clean architecture and layered design

---

## ✨ Features

### Core Functionality

#### 👨‍⚕️ Doctor Management
- Register new doctors with specialization
- Search doctors by name or specialization
- Manage doctor availability
- Track consultation fees and experience

#### 👤 Patient Management
- Register patients with medical history
- Track blood group and allergies
- Emergency contact management
- Insurance information handling

#### 📅 Appointment Scheduling
- Book appointments with conflict detection
- Schedule future appointments
- Complete appointments with diagnosis
- Cancel appointments
- AI-powered symptom analysis

#### 💰 Billing & Payments
- Automatic bill generation
- Tax calculation (GST)
- Multiple payment modes (Cash, Card, UPI, Insurance)
- Bill summary reports

### Advanced Features

- **AI Helper**: Simulated AI for diagnosis suggestions and test recommendations
- **Thread-Safe Operations**: Concurrent data access using `ConcurrentHashMap`
- **Data Persistence**: Serialization support for saving/loading data
- **Input Validation**: Comprehensive validation for all user inputs
- **Date/Time Handling**: Modern Java Time API usage
- **Generic Data Store**: Type-safe generic storage implementation

---

## 🏗️ Architecture

### Layered Architecture

```
┌─────────────────────────────────────┐
│     Presentation Layer              │  Console UI (Main.java)
├─────────────────────────────────────┤
│     Service Layer                   │  Business Logic
│  • DoctorService                    │  (DoctorService, PatientService,
│  • PatientService                   │   AppointmentService)
│  • AppointmentService                │
├─────────────────────────────────────┤
│     Entity Layer                    │  Domain Models
│  • Person (Abstract)                │  (Doctor, Patient, Appointment,
│  • Doctor, Patient                  │   Bill, BillSummary)
│  • Appointment, Bill                │
├─────────────────────────────────────┤
│     Utility Layer                   │  Helper Classes
│  • Validator, DateUtil              │  (Validation, Date handling,
│  • IdGenerator, DataStore           │   ID generation, Storage)
│  • CSVUtil, AIHelper                │
└─────────────────────────────────────┘
```

### Design Principles

- **Single Responsibility**: Each class has one clear purpose
- **Open/Closed**: Extensible through inheritance and interfaces
- **Liskov Substitution**: Subclasses can replace parent classes
- **Interface Segregation**: Focused interfaces (Searchable, Payable)
- **Dependency Inversion**: Depend on abstractions, not concretions

---

## 📁 Project Structure

```
meditrack-app/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── airtribe/
│                   └── meditrack/
│                       ├── Main.java                    # Application entry point
│                       ├── constants/
│                       │   └── Constants.java           # Application constants
│                       ├── entity/
│                       │   ├── Person.java              # Abstract base class
│                       │   ├── Doctor.java              # Doctor entity
│                       │   ├── Patient.java             # Patient entity
│                       │   ├── Appointment.java         # Appointment entity
│                       │   ├── Bill.java                # Bill entity
│                       │   └── BillSummary.java         # Immutable bill summary
│                       ├── service/
│                       │   ├── DoctorService.java       # Doctor business logic
│                       │   ├── PatientService.java      # Patient business logic
│                       │   └── AppointmentService.java  # Appointment logic
│                       ├── util/
│                       │   ├── Validator.java           # Input validation
│                       │   ├── DateUtil.java            # Date utilities
│                       │   ├── CSVUtil.java             # CSV operations
│                       │   ├── IdGenerator.java         # ID generation
│                       │   ├── DataStore.java           # Generic storage
│                       │   └── AIHelper.java            # AI suggestions
│                       ├── exception/
│                       │   ├── AppointmentNotFoundException.java
│                       │   └── InvalidDataException.java
│                       ├── interface/
│                       │   ├── Searchable.java          # Search interface
│                       │   └── Payable.java             # Payment interface
│                       └── test/
│                           └── TestRunner.java          # Manual test suite
├── data/                                    # Data files (CSV, serialized)
├── docs/
│   ├── JVM_Report.md                       # JVM architecture analysis
│   ├── Setup_Instructions.md               # Installation guide
│   └── Design_Decisions.md                 # Architecture decisions
└── README.md                                # This file
```

---

## 🚀 Quick Start

### Prerequisites

- **Java JDK 11+** installed
- Command line / Terminal access

### Installation

1. **Clone or Download the Project**
```bash
git clone <repository-url>
cd meditrack-app
```

2. **Compile the Project**
```bash
# Create output directory
mkdir -p out

# Compile all Java files
javac -d out -sourcepath src/main/java \
  src/main/java/com/airtribe/meditrack/**/*.java
```

3. **Run the Application**
```bash
java -cp out com.airtribe.meditrack.Main
```

4. **Run Tests**
```bash
java -cp out com.airtribe.meditrack.test.TestRunner
```

### Quick Demo

```bash
# Run the application
java -cp out com.airtribe.meditrack.Main

# In the menu, select:
# 5 → Run Demo
```

This will display pre-loaded sample data and all features.

---

## 📖 Usage Guide

### Main Menu

```
╔════════════════════════════════════════╗
║            MAIN MENU                  ║
╠════════════════════════════════════════╣
║ 1. Manage Doctors                     ║
║ 2. Manage Patients                    ║
║ 3. Manage Appointments                ║
║ 4. View Reports                       ║
║ 5. Run Demo                           ║
║ 0. Exit                               ║
╚════════════════════════════════════════╝
```

### Example Workflows

#### Register a Doctor
```
Main Menu → 1 → 1

Input:
- Name: Dr. Sarah Johnson
- Age: 42
- Gender: F
- Phone: 9876543210
- Email: sarah.j@hospital.com
- Address: 123 Medical Plaza
- Specialization: Cardiologist
- License: MED-2024-KAR-001
- Experience: 18
- Fee: 1500

Output: ✓ Doctor registered successfully! Doctor ID: DOC1001
```

#### Schedule Appointment
```
Main Menu → 3 → 1

Input:
- Patient ID: PAT2001
- Doctor ID: DOC1001
- Date & Time: 2026-01-15 10:30
- Symptoms: Chest pain and breathing difficulty

Output: 
✓ Appointment confirmed successfully
  Appointment ID: APT3001
  Scheduled for: 2026-01-15 10:30
  AI Suggestion: Urgent: Possible cardiac issue - immediate ECG recommended
```

---

## 🔧 Technical Highlights

### Object-Oriented Programming

#### 1. Inheritance
```java
public abstract class Person {
    protected String id;
    protected String name;
    public abstract void displayInfo();
}

public class Doctor extends Person {
    @Override
    public void displayInfo() {
        // Doctor-specific implementation
    }
}
```

#### 2. Encapsulation
```java
public class Patient {
    private String bloodGroup;  // Private field
    
    public String getBloodGroup() {  // Controlled access
        return bloodGroup;
    }
}
```

#### 3. Polymorphism
```java
Person person = new Doctor(...);  // Runtime polymorphism
person.displayInfo();  // Calls Doctor's implementation
```

#### 4. Abstraction
```java
public interface Searchable<T> {
    List<T> searchByName(String name);
    T searchById(String id);
}
```

### Generics

```java
public class DataStore<T extends Serializable> {
    private final Map<String, T> store;
    
    public void add(String id, T item) {
        store.put(id, item);
    }
}
```

### Streams API

```java
public List<Doctor> getAvailableDoctors() {
    return getAllDoctors().stream()
            .filter(Doctor::isAvailable)
            .collect(Collectors.toList());
}
```

### Exception Handling

```java
try {
    appointmentService.scheduleAppointment(...);
} catch (InvalidDataException e) {
    System.out.println("Error: " + e.getMessage());
} catch (AppointmentNotFoundException e) {
    System.out.println("Appointment not found");
}
```

### Concurrency

```java
// Thread-safe ID generation
private static final AtomicLong counter = new AtomicLong(1000);

// Thread-safe storage
private final Map<String, T> store = new ConcurrentHashMap<>();
```

### Serialization

```java
// Save data
doctorStore.saveToFile("data/doctors.ser");

// Load data
DataStore<Doctor> store = DataStore.loadFromFile("data/doctors.ser");
```

---

## 📚 Documentation

Comprehensive documentation is available in the `docs/` directory:

- **[JVM_Report.md](docs/JVM_Report.md)**: Deep dive into JVM architecture, memory management, and how MediTrack interacts with the JVM
- **[Setup_Instructions.md](docs/Setup_Instructions.md)**: Detailed installation guide, IDE setup, troubleshooting
- **[Design_Decisions.md](docs/Design_Decisions.md)**: Architecture patterns, design principles, trade-offs, and future enhancements

---

## 🎬 Sample Output

### System Reports
```
╔════════════════════════════════════════╗
║           SYSTEM REPORTS              ║
╠════════════════════════════════════════╣
║ Total Doctors: 3                      ║
║ Total Patients: 3                     ║
║ Total Appointments: 3                 ║
║ Upcoming Appointments: 3              ║
╚════════════════════════════════════════╝
```

### Doctor Information
```
╔════════════════════════════════════════╗
║         DOCTOR INFORMATION            ║
╠════════════════════════════════════════╣
║ ID: DOC1001
║ Name: Dr. Rajesh Kumar
║ Specialization: Cardiologist
║ License: MED-2001-KAR-12345
║ Experience: 20 years
║ Fee: ₹1500.0
║ Contact: 9876543210
║ Email: rajesh.kumar@meditrack.com
║ Status: Available
╚════════════════════════════════════════╝
```

### Test Suite Results
```
=============================================================
                    TEST SUMMARY
=============================================================
Total Tests:  45
Passed:       45 ✓
Failed:       0 ✗
Success Rate: 100.00%
=============================================================

🎉 All tests passed! System is working correctly.
```

---

## 🎓 Learning Outcomes

This project demonstrates:

### Core Java Concepts
- ✅ Classes, Objects, Methods
- ✅ Inheritance, Polymorphism, Abstraction, Encapsulation
- ✅ Interfaces and Abstract Classes
- ✅ Exception Handling (Checked & Unchecked)
- ✅ Collections Framework (List, Map, Set)
- ✅ Generics and Type Parameters
- ✅ Enums and Constants

### Advanced Java Features
- ✅ Stream API and Lambda Expressions
- ✅ Java Time API (LocalDate, LocalDateTime)
- ✅ Serialization & Deserialization
- ✅ File I/O Operations
- ✅ Concurrency (AtomicLong, ConcurrentHashMap)
- ✅ Functional Interfaces
- ✅ Method References

### Design Patterns
- ✅ Singleton Pattern (Services)
- ✅ Factory Pattern (ID Generation)
- ✅ Strategy Pattern (Payment methods)
- ✅ Template Method Pattern (Person hierarchy)

### Best Practices
- ✅ Clean Code principles
- ✅ SOLID principles
- ✅ Defensive programming
- ✅ Input validation
- ✅ Error handling
- ✅ Code documentation

---

## 🛠️ Future Enhancements

### Planned Features
- [ ] Database integration (JDBC/Hibernate)
- [ ] REST API with Spring Boot
- [ ] Web UI (React/Angular frontend)
- [ ] Email notifications
- [ ] SMS reminders
- [ ] Payment gateway integration
- [ ] Report generation (PDF)
- [ ] Multi-clinic support
- [ ] Role-based access control
- [ ] Real-time chat with doctors

### Technical Improvements
- [ ] JUnit test suite
- [ ] Maven/Gradle build system
- [ ] Docker containerization
- [ ] CI/CD pipeline
- [ ] Code coverage reporting
- [ ] Performance profiling
- [ ] Load testing

---

## 🤝 Contributing

Contributions are welcome! To contribute:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

### Coding Guidelines
- Follow Java naming conventions
- Write JavaDoc comments for public methods
- Maintain SOLID principles
- Add tests for new features
- Update documentation

---

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 👥 Authors

- **Airtribe Mentees** - Initial work and implementation

---

## 🙏 Acknowledgments

- Airtribe for the project requirements and mentorship
- Java documentation and community
- Open source contributors

---

## 📞 Support

For questions or issues:
- Open an issue on GitHub
- Check the [Setup Instructions](docs/Setup_Instructions.md)
- Review the [Design Decisions](docs/Design_Decisions.md)

---

## 📊 Project Statistics

- **Lines of Code**: ~3000+
- **Classes**: 25+
- **Interfaces**: 2
- **Test Cases**: 45+
- **Documentation Pages**: 3

---

<div align="center">

**Made with ❤️ by Java Enthusiasts**

⭐ Star this repository if you found it helpful!

</div>