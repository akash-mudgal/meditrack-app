# Design Decisions - MediTrack System

## Table of Contents
1. [Architecture Overview](#architecture-overview)
2. [Object-Oriented Design](#object-oriented-design)
3. [SOLID Principles](#solid-principles)
4. [Design Patterns](#design-patterns)
5. [Data Structures](#data-structures)
6. [Exception Handling](#exception-handling)
7. [Concurrency Considerations](#concurrency-considerations)
8. [Performance Optimizations](#performance-optimizations)
9. [Future Enhancements](#future-enhancements)

---

## Architecture Overview

### Layered Architecture

MediTrack follows a clean layered architecture:

```
┌─────────────────────────────────────┐
│     Presentation Layer (Main)       │  ← User Interface
├─────────────────────────────────────┤
│     Service Layer                   │  ← Business Logic
│  (DoctorService, PatientService,    │
│   AppointmentService)                │
├─────────────────────────────────────┤
│     Entity Layer                    │  ← Domain Models
│  (Doctor, Patient, Appointment,     │
│   Bill, Person)                      │
├─────────────────────────────────────┤
│     Utility Layer                   │  ← Helper Functions
│  (Validator, DateUtil, DataStore)   │
├─────────────────────────────────────┤
│     Data Layer                      │  ← Persistence
│  (DataStore, CSV, Serialization)    │
└─────────────────────────────────────┘
```

**Rationale:**
- Clear separation of concerns
- Easy to test individual layers
- Flexible to change persistence mechanism
- Maintainable and scalable

---

## Object-Oriented Design

### 1. Inheritance Hierarchy

```
        Person (Abstract)
           ↑
    ┌──────┴──────┐
    │             │
  Doctor       Patient
```

**Design Decision:** 
- `Person` as abstract base class captures common attributes
- Forces subclasses to implement `displayInfo()`
- Demonstrates **polymorphism** and **code reuse**

**Alternative Considered:**
- Separate Doctor and Patient classes without inheritance
- **Rejected:** Would lead to code duplication

### 2. Encapsulation

All entity classes use private fields with public getters/setters:

```java
public class Doctor extends Person {
    private String specialization;  // Private field
    
    public String getSpecialization() {  // Public getter
        return specialization;
    }
    
    public void setSpecialization(String specialization) {  // Public setter
        this.specialization = specialization;
    }
}
```

**Benefits:**
- Controlled access to data
- Can add validation in setters
- Can change internal representation without affecting clients

### 3. Composition Over Inheritance

AppointmentService **has-a** DoctorService and PatientService:

```java
public class AppointmentService {
    private final DoctorService doctorService;
    private final PatientService patientService;
    
    public AppointmentService(DoctorService ds, PatientService ps) {
        this.doctorService = ds;
        this.patientService = ps;
    }
}
```

**Rationale:**
- Loose coupling between services
- Easy to mock for testing
- Flexible service orchestration

### 4. Immutability

`BillSummary` is immutable:

```java
public final class BillSummary {
    private final String billId;
    private final double totalAmount;
    // ... only getters, no setters
}
```

**Benefits:**
- Thread-safe by default
- Cannot be modified after creation
- Safe to share across threads

---

## SOLID Principles

### S - Single Responsibility Principle

Each class has one reason to change:

| Class | Responsibility |
|-------|----------------|
| `Validator` | Input validation only |
| `DateUtil` | Date formatting/parsing only |
| `DoctorService` | Doctor business logic only |
| `DataStore<T>` | Generic storage only |

### O - Open/Closed Principle

Classes are open for extension, closed for modification:

```java
// Abstract Person allows extending with new person types
public abstract class Person {
    public abstract void displayInfo();
}

// Can add Nurse, Admin without modifying Person
public class Nurse extends Person {
    @Override
    public void displayInfo() {
        // Nurse-specific implementation
    }
}
```

### L - Liskov Substitution Principle

Subclasses can replace base class:

```java
Person person = new Doctor(...);  // Valid substitution
person.displayInfo();  // Calls Doctor's implementation
```

### I - Interface Segregation Principle

Focused interfaces:

```java
// Searchable - only search methods
public interface Searchable<T> {
    List<T> searchByName(String name);
    T searchById(String id);
}

// Payable - only payment methods
public interface Payable {
    double calculateTotal();
    boolean processPayment(double amount);
    boolean isPaid();
}
```

**Rationale:**
- Classes implement only what they need
- Bill implements Payable, Services implement Searchable
- No forced implementation of unused methods

### D - Dependency Inversion Principle

High-level modules depend on abstractions:

```java
// AppointmentService depends on interface contract
public class AppointmentService {
    private final DoctorService doctorService;  // Not concrete implementation
    
    public void scheduleAppointment(...) {
        Doctor doctor = doctorService.getDoctorById(id);  // Uses interface method
    }
}
```

---

## Design Patterns

### 1. Singleton Pattern (Implicit)

Services are instantiated once in Main:

```java
private static final DoctorService doctorService = new DoctorService();
```

**Rationale:**
- Single source of truth for data
- Prevents duplicate data stores
- Easy access throughout application

### 2. Factory Pattern (ID Generation)

```java
public class IdGenerator {
    public static String generateDoctorId() {
        return "DOC" + counter.incrementAndGet();
    }
}
```

**Benefits:**
- Centralized ID creation logic
- Consistent ID format
- Thread-safe generation

### 3. Strategy Pattern (Future Enhancement)

Could implement different payment strategies:

```java
interface PaymentStrategy {
    boolean pay(double amount);
}

class CashPayment implements PaymentStrategy { }
class CardPayment implements PaymentStrategy { }
class UPIPayment implements PaymentStrategy { }
```

### 4. Observer Pattern (Future Enhancement)

Could notify when appointments change:

```java
interface AppointmentObserver {
    void onAppointmentScheduled(Appointment apt);
    void onAppointmentCancelled(Appointment apt);
}
```

---

## Data Structures

### HashMap vs ConcurrentHashMap

**Decision:** Use `ConcurrentHashMap` in DataStore

```java
private final Map<String, T> store = new ConcurrentHashMap<>();
```

**Rationale:**
| HashMap | ConcurrentHashMap |
|---------|-------------------|
| Not thread-safe | Thread-safe |
| Fast for single thread | Slightly slower but safe |
| Would fail in concurrent access | Handles concurrent reads/writes |

**Trade-off:** Small performance cost for future-proofing

### ArrayList for Collections

Used for doctors list, patient list, etc.

**Rationale:**
- Fast random access O(1)
- Good for iteration
- No duplicate checking needed (IDs are unique)

**Alternative Considered:** HashSet
- **Rejected:** Need ordered iteration, duplicates prevented at service layer

---

## Exception Handling

### Custom vs Standard Exceptions

**Custom Exceptions:**
```java
public class AppointmentNotFoundException extends Exception { }
public class InvalidDataException extends Exception { }
```

**Rationale:**
- Semantic meaning clear from name
- Can add custom fields later
- Better error messages for users

### Checked vs Unchecked

**Decision:** Use checked exceptions

**Rationale:**
- Forces caller to handle errors
- Makes error cases explicit
- Better for business logic failures

```java
public Doctor registerDoctor(...) throws InvalidDataException {
    Validator.isValidName(name);  // Can throw InvalidDataException
    // ...
}
```

---

## Concurrency Considerations

### Thread-Safe Components

1. **AtomicLong in IdGenerator:**
```java
private static final AtomicLong counter = new AtomicLong(1000);
```
- Thread-safe increment
- No synchronization needed

2. **ConcurrentHashMap in DataStore:**
- Multiple threads can read simultaneously
- Safe concurrent modifications

3. **Immutable Objects:**
- BillSummary is immutable → thread-safe

### Defensive Copying

```java
public List<String> getAvailableSlots() {
    return new ArrayList<>(availableSlots);  // Return copy, not original
}
```

**Rationale:**
- Prevents external modification
- Maintains encapsulation
- Thread-safe

---

## Performance Optimizations

### 1. Lazy Loading

Services created only when first used:
```java
// Not loaded until first access
DoctorService service = new DoctorService();
```

### 2. Stream API for Filtering

```java
public List<Doctor> getAvailableDoctors() {
    return getAllDoctors().stream()
            .filter(Doctor::isAvailable)
            .collect(Collectors.toList());
}
```

**Benefits:**
- Concise code
- Potential parallel processing
- Lazy evaluation

### 3. String Pooling

Constants stored in pool:
```java
public static final String APPOINTMENT_CONFIRMED = "Appointment confirmed";
```

**Memory saved:** Reused across application

---

## Serialization Design

### Serializable Entities

All entities implement `Serializable`:

```java
public class Doctor extends Person implements Serializable {
    private static final long serialVersionUID = 1L;
}
```

**Rationale:**
- Can save/load application state
- Persistent storage option
- Object graph preservation

**serialVersionUID:**
- Ensures version compatibility
- Prevents deserialization errors

---

## Input Validation Strategy

### Centralized Validation

All validation in `Validator` class:

```java
Validator.isValidEmail(email);
Validator.isValidPhoneNumber(phone);
```

**Benefits:**
- Single source of validation logic
- Easy to update validation rules
- Reusable across services

**Alternative Considered:** Validation in entity constructors
- **Rejected:** Scatters validation logic, harder to test

---

## Date/Time Handling

### LocalDateTime over Date

**Decision:** Use `java.time.LocalDateTime`

**Rationale:**
| Old (Date) | New (LocalDateTime) |
|------------|---------------------|
| Mutable | Immutable |
| Not thread-safe | Thread-safe |
| Poor API | Rich API |
| Timezone issues | Clear semantics |

```java
private LocalDateTime appointmentDateTime;
```

---

## AI Helper Design

### Simulated AI

```java
public static String suggestDiagnosis(String symptoms) {
    // Rule-based logic, not real AI
    if (symptoms.contains("fever")) {
        return "Possible infection";
    }
}
```

**Rationale:**
- Demonstrates extensibility
- Shows where ML could be integrated
- Provides value without external dependencies

**Future:** Could integrate with actual ML models

---

## Testing Strategy

### Manual Testing (No JUnit)

```java
runTest("Valid Email Test", () -> {
    Validator.isValidEmail("test@example.com");
    return true;
});
```

**Rationale:**
- No external dependencies
- Demonstrates understanding of testing
- Easy to run and understand

**Future Enhancement:** Migrate to JUnit for better reporting

---

## Future Enhancements

### 1. Database Integration

Replace DataStore with JDBC/Hibernate:
```
DataStore<Doctor> → DoctorRepository (JPA)
```

### 2. REST API

Expose services via Spring Boot:
```java
@RestController
public class DoctorController {
    @PostMapping("/doctors")
    public Doctor registerDoctor(@RequestBody DoctorDTO dto) { }
}
```

### 3. Async Processing

Use CompletableFuture for long operations:
```java
CompletableFuture<Appointment> scheduleAsync(...);
```

### 4. Event-Driven Architecture

Publish events for key actions:
```java
eventBus.publish(new AppointmentScheduledEvent(apt));
```

### 5. Caching

Add caching layer:
```java
@Cacheable("doctors")
public Doctor getDoctorById(String id) { }
```

---

## Trade-offs Summary

| Decision | Benefit | Trade-off |
|----------|---------|-----------|
| ConcurrentHashMap | Thread-safety | Slightly slower than HashMap |
| Checked Exceptions | Explicit error handling | More verbose code |
| Defensive Copying | Immutability | Memory overhead |
| In-Memory Storage | Fast access | No persistence across restarts |
| Console UI | Simple, no dependencies | Limited UX |
| Manual Testing | No dependencies | Less sophisticated reporting |

---

## Conclusion

MediTrack demonstrates:
✓ Strong OOP principles (Inheritance, Encapsulation, Polymorphism)
✓ SOLID design principles
✓ Design patterns (Singleton, Factory)
✓ Thread-safe concurrent collections
✓ Proper exception handling
✓ Clean architecture with layer separation
✓ Extensible design for future enhancements

The design prioritizes **learning value**, **code quality**, and **maintainability** while keeping the system simple enough for educational purposes.
