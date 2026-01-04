# Setup Instructions - MediTrack

## Prerequisites

### System Requirements
- **Java Development Kit (JDK)**: Version 11 or higher
- **Operating System**: Windows, macOS, or Linux
- **RAM**: Minimum 512 MB
- **Disk Space**: 50 MB free space

### Software Installation

#### 1. Install Java JDK

**Windows:**
```bash
# Download from Oracle or use package manager
# Verify installation
java -version
javac -version
```

**macOS:**
```bash
# Using Homebrew
brew install openjdk@17

# Verify installation
java -version
javac -version
```

**Linux (Ubuntu/Debian):**
```bash
sudo apt update
sudo apt install openjdk-17-jdk

# Verify installation
java -version
javac -version
```

## Project Setup

### 1. Clone/Download the Project

```bash
# If using Git
git clone <repository-url>
cd meditrack-app

# Or download and extract ZIP file
```

### 2. Project Structure

Verify the following structure exists:
```
meditrack-app/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── airtribe/
│                   └── meditrack/
│                       ├── Main.java
│                       ├── constants/
│                       ├── entity/
│                       ├── service/
│                       ├── util/
│                       ├── exception/
│                       ├── interface/
│                       └── test/
├── data/
├── docs/
└── README.md
```

### 3. Compile the Project

Navigate to project root directory:

```bash
cd meditrack-app
```

**Option A: Compile All Files**
```bash
# Create output directory
mkdir -p out

# Compile all Java files
javac -d out -sourcepath src/main/java \
  src/main/java/com/airtribe/meditrack/**/*.java
```

**Option B: Compile Specific Package**
```bash
# Compile only main package
javac -d out -sourcepath src/main/java \
  src/main/java/com/airtribe/meditrack/*.java \
  src/main/java/com/airtribe/meditrack/*/*.java
```

### 4. Run the Application

**Run Main Application:**
```bash
# From project root
java -cp out com.airtribe.meditrack.Main
```

**Run Test Suite:**
```bash
java -cp out com.airtribe.meditrack.test.TestRunner
```

## Using the Application

### Main Menu Navigation

When you run the application, you'll see:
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

### Sample Workflow

#### 1. Register a Doctor
```
Main Menu → 1 (Manage Doctors) → 1 (Register New Doctor)

Enter details:
Name: Dr. John Smith
Age: 45
Gender: M
Phone: 9876543210
Email: john.smith@hospital.com
Address: 123 Medical Plaza
Specialization: Cardiologist
License Number: MED-2024-001
Experience: 20
Consultation Fee: 1500
```

#### 2. Register a Patient
```
Main Menu → 2 (Manage Patients) → 1 (Register New Patient)

Enter details:
Name: Alice Johnson
Age: 35
Gender: F
Phone: 9123456789
Email: alice.j@email.com
Address: 456 Oak Street
Blood Group: O+
Emergency Contact: 9123456788
Insurance ID: INS-12345
```

#### 3. Schedule Appointment
```
Main Menu → 3 (Manage Appointments) → 1 (Schedule New Appointment)

Enter details:
Patient ID: PAT2001
Doctor ID: DOC1001
Date & Time: 2026-01-10 14:30
Symptoms: Chest pain and shortness of breath
```

#### 4. Run Demo
```
Main Menu → 5 (Run Demo)
```
This will show pre-loaded sample data and system reports.

## IDE Setup (Optional)

### IntelliJ IDEA

1. Open IntelliJ IDEA
2. File → Open → Select `meditrack-app` folder
3. Right-click on `Main.java` → Run 'Main.main()'

### Eclipse

1. Open Eclipse
2. File → Import → Existing Projects into Workspace
3. Select `meditrack-app` folder
4. Right-click on `Main.java` → Run As → Java Application

### VS Code

1. Open VS Code
2. Install "Extension Pack for Java"
3. Open `meditrack-app` folder
4. Press F5 or use Run → Start Debugging

## Building JAR File (Optional)

### Create Executable JAR

1. **Create Manifest File** (`manifest.txt`):
```
Main-Class: com.airtribe.meditrack.Main

```
(Note: Empty line at end is required)

2. **Create JAR:**
```bash
# Ensure you're in project root
jar cvfm MediTrack.jar manifest.txt -C out .
```

3. **Run JAR:**
```bash
java -jar MediTrack.jar
```

## Troubleshooting

### Common Issues

#### 1. "javac: command not found"
**Solution:** Java JDK not in PATH
```bash
# Linux/Mac - Add to ~/.bashrc or ~/.zshrc
export JAVA_HOME=/path/to/jdk
export PATH=$JAVA_HOME/bin:$PATH

# Windows - Set via System Environment Variables
```

#### 2. "Error: Could not find or load main class"
**Solution:** Check classpath
```bash
# Make sure you're running from project root
# and 'out' directory exists with compiled classes
```

#### 3. "Class not found" errors
**Solution:** Recompile all files
```bash
rm -rf out
mkdir out
javac -d out -sourcepath src/main/java \
  src/main/java/com/airtribe/meditrack/**/*.java
```

#### 4. "InvalidDataException" during registration
**Solution:** Ensure input follows validation rules:
- Phone: Exactly 10 digits
- Email: Valid format (example@domain.com)
- Blood Group: A+, A-, B+, B-, AB+, AB-, O+, O-
- Age: 0-150

## Data Persistence

### CSV Files (Optional)
The `data/` directory can store CSV exports:
- `doctors.csv`
- `patients.csv`
- `appointments.csv`

### Serialization (Optional)
Data can be saved/loaded using Java serialization:
```java
// In your code
doctorService.getDataStore().saveToFile("data/meditrack.ser");
```

## Advanced Configuration

### JVM Options

**Increase Heap Size:**
```bash
java -Xms512m -Xmx1024m -cp out com.airtribe.meditrack.Main
```

**Enable Assertions:**
```bash
java -ea -cp out com.airtribe.meditrack.Main
```

**GC Logging:**
```bash
java -Xlog:gc* -cp out com.airtribe.meditrack.Main
```

## Next Steps

1. Run the test suite to verify installation
2. Explore the demo mode to understand features
3. Try registering doctors, patients, and appointments
4. Review the code to understand OOP concepts
5. Extend the system with new features

## Support

For issues or questions:
1. Check the troubleshooting section
2. Review the code documentation
3. Examine the test cases in TestRunner.java
4. Refer to Design_Decisions.md for architecture details

---

**Happy Coding! 🚀**
