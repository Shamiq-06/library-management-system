# Library Management System

A modern, web-based Library Management System built with **Spring Boot** (Java 17), **Thymeleaf**, and **Bootstrap 5**. This application provides a clean, user-friendly interface for managing library books with full CRUD operations, borrow/return functionality, and file-based persistence.

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.2-brightgreen)
![Bootstrap](https://img.shields.io/badge/Bootstrap-5.3.2-purple)
![Maven](https://img.shields.io/badge/Maven-Build-red)

## 📋 Features

### Core Functionality
- ✅ **Full CRUD Operations**: Create, Read, Update, and Delete books
- ✅ **Borrow/Return System**: Track book availability with one-click toggle
- ✅ **Search Functionality**: Search books by ID, title, or author
- ✅ **File Persistence**: Auto-save to `books.txt` and log history to `history.txt`
- ✅ **Real-time Statistics**: Dashboard showing total, available, and borrowed books

### Technical Features
- 🎨 **Modern UI**: Responsive Bootstrap 5 interface with icons
- 🏗️ **Clean Architecture**: Organized package structure with separation of concerns
- 🔄 **OOP Design**: Demonstrates inheritance with User → Admin/Student classes
- 📝 **Form Validation**: Client and server-side validation with friendly error messages
- 🔔 **User Feedback**: Bootstrap alerts with auto-dismiss functionality
- ✨ **Modals**: Clean Add/Edit forms in Bootstrap modals
- 🎯 **Confirmation Prompts**: Safe delete and borrow/return confirmations

## 🏗️ Project Structure

```
library-management-system/
├── pom.xml                                    # Maven configuration
├── README.md                                  # This file
├── books.txt                                  # Book data storage (auto-created)
├── history.txt                                # Transaction logs (auto-created)
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── library/
        │           ├── LibraryManagementApplication.java    # Main Spring Boot app
        │           ├── model/
        │           │   ├── Book.java                        # Book entity
        │           │   ├── User.java                        # Abstract user class
        │           │   ├── Admin.java                       # Admin subclass
        │           │   └── Student.java                     # Student subclass
        │           ├── service/
        │           │   └── LibraryService.java              # Business logic
        │           ├── storage/
        │           │   └── FileStorageService.java          # File I/O operations
        │           └── controller/
        │               └── LibraryController.java           # Web endpoints
        └── resources/
            ├── application.properties                       # App configuration
            └── templates/
                └── index.html                               # Thymeleaf template
```

## 🚀 Getting Started

### Prerequisites

- **Java 17** or higher ([Download](https://www.oracle.com/java/technologies/downloads/))
- **Maven 3.6+** (usually bundled with IDEs)
- **VS Code** with Java Extension Pack (optional but recommended)

### Installation & Setup

1. **Clone or Extract the Project**
   ```bash
   cd library-management-system
   ```

2. **Open in VS Code**
   ```bash
   code .
   ```

3. **Install Dependencies** (Maven will auto-download)
   ```bash
   mvn clean install
   ```

### Running the Application

#### Option 1: Using Maven Command
```bash
mvn spring-boot:run
```

#### Option 2: Using VS Code
1. Open the project in VS Code
2. Navigate to `LibraryManagementApplication.java`
3. Click the **Run** button above the `main` method
4. Or press `F5` to start debugging

#### Option 3: Using JAR
```bash
mvn clean package
java -jar target/library-management-system-1.0.0.jar
```

### Accessing the Application

Once started, open your browser and navigate to:
```
http://localhost:8080
```

You should see the Library Management dashboard with sample books pre-loaded!

## 📚 Usage Guide

### Dashboard
- View **total books**, **available books**, and **borrowed books** in colorful cards
- See complete book collection in a responsive table

### Add a Book
1. Click **"Add Book"** button in the navbar or dashboard
2. Fill in Book ID, Title, Author, and availability status
3. Click **"Add Book"** to save

### Edit a Book
1. Click the **"Edit"** button next to any book
2. Modify the details in the modal form
3. Click **"Update Book"** to save changes

### Borrow/Return a Book
1. Click **"Borrow"** for available books or **"Return"** for borrowed books
2. Confirm the action in the prompt
3. Status updates instantly with visual feedback

### Search Books
1. Enter search term in the search bar (ID, title, or author)
2. Click **"Search"** to filter results
3. Click **"Clear"** to show all books

### Delete a Book
1. Click the **"Delete"** button next to any book
2. Confirm deletion in the prompt
3. Book is removed and logged to `history.txt`

## 🎨 UI Components

### Dashboard Cards
- **Blue Card**: Total Books in the library
- **Green Card**: Available Books for borrowing
- **Red Card**: Borrowed Books currently out

### Status Badges
- **Green Badge**: Available
- **Red Badge**: Borrowed

### Action Buttons
- **Yellow/Warning**: Borrow Book
- **Blue/Info**: Return Book
- **Blue/Primary**: Edit Book
- **Red/Danger**: Delete Book

### Alert Messages
- **Green (Success)**: Operation completed successfully
- **Red (Danger)**: Error or validation failure
- **Yellow (Warning)**: Warning message
- **Blue (Info)**: Informational message

## 📁 Data Storage

### books.txt
- Stores all book records in pipe-delimited format
- Format: `ID|Title|Author|Available`
- Example: `B001|The Great Gatsby|F. Scott Fitzgerald|true`
- Automatically created with sample data on first run

### history.txt
- Logs all book operations with timestamps
- Tracks: ADD, UPDATE, DELETE, BORROW, RETURN actions
- Format: `[timestamp] ACTION - Book ID: xxx, Title: 'xxx', Author: 'xxx'`

## 🔧 Configuration

Edit `src/main/resources/application.properties` to customize:

```properties
# Server port
server.port=8080

# File locations
library.storage.books-file=books.txt
library.storage.history-file=history.txt
```

## 🏆 OOP Design Principles

This project demonstrates clean Object-Oriented Programming:

1. **Encapsulation**: Private fields with public getters/setters
2. **Inheritance**: `User` → `Admin` / `Student` class hierarchy
3. **Polymorphism**: `getUserType()` method overridden in subclasses
4. **Abstraction**: `User` is abstract, enforcing subclass implementation
5. **Separation of Concerns**: Model, Service, Storage, Controller layers

## 🛠️ Technology Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 17 | Programming language |
| Spring Boot | 3.2.2 | Application framework |
| Maven | 3.6+ | Build & dependency management |
| Thymeleaf | Latest | Server-side template engine |
| Bootstrap | 5.3.2 | UI framework & styling |
| Bootstrap Icons | 1.11.3 | Icon library |

## 📝 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/` | Dashboard with all books |
| POST | `/add` | Add a new book |
| GET | `/edit/{id}` | Get book details (JSON) |
| POST | `/update` | Update existing book |
| GET | `/delete/{id}` | Delete a book |
| GET | `/toggle/{id}` | Borrow/Return toggle |
| GET | `/search?query=` | Search books |

## ✅ Validation & Error Handling

- **Duplicate ID Prevention**: Cannot add books with existing IDs
- **Required Field Validation**: ID, Title, and Author are mandatory
- **Book Not Found**: Friendly errors for missing books
- **Borrow Status Check**: Prevents borrowing already-borrowed books
- **User-Friendly Messages**: Clear feedback for all operations

## 🎯 Sample Data

The application comes with 10 pre-loaded books:
- The Great Gatsby
- To Kill a Mockingbird
- 1984
- Pride and Prejudice
- The Catcher in the Rye
- And more...

## 🔍 Troubleshooting

### Port Already in Use
If port 8080 is busy, change it in `application.properties`:
```properties
server.port=8081
```

### Maven Build Fails
Ensure Java 17 is installed and `JAVA_HOME` is set:
```bash
java -version
echo %JAVA_HOME%
```

### Application Won't Start
1. Delete `target/` folder
2. Run `mvn clean install`
3. Try again with `mvn spring-boot:run`

## 📄 License

This project is open-source and available for educational purposes.

## 👨‍💻 Author

Created as a demonstration of Spring Boot development with clean architecture and modern UI design.

---

**Happy Coding! 📚✨**

For issues or questions, please check the code comments or Spring Boot documentation.
