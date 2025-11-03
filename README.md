Liam Martin
300266747

## Class Diagram

![[lab4.drawio.png]]

## Use Case Diagram

![[lab4usecase.png]]

## Report

In this lab, I designed and implemented a **Library Management System** based on my **Use Case Diagram** and **Class Diagram**. The system demonstrates the key **GRASP design principles**: Information Expert, Creator, Controller, Low Coupling, and High Cohesion.

### **Information Expert**

The `Book` class manages its own state and is responsible for checking in and out of the library. It encapsulates the `isAvailable` field and provides methods to change its state.

```java
public boolean checkIn() {
    isAvailable = true;
    return isAvailable;
}
```

This makes `Book` the information expert regarding its availability.

### **Creator**

The `Library` class is responsible for creating and maintaining collections of books and members. It constructs these objects and stores them in its catalog or member list.

```java
public boolean addBook(String title, String author) {
    Book book = new Book(title, author);
    return catalog.add(book);
}
```

This follows the Creator pattern since `Library` aggregates and manages these objects.

### **Controller**

The `LibrarianController` class handles system events from the user and delegates work to other classes.

```java
public String borrowBook(String title, String memberName) {
    Member member = library.findMemberByName(memberName);
    Book book = library.findBookByTitle(title);
    if (book.isAvailable()) {
        member.borrow(book);
        book.checkOut();
        return member.getName() + " has borrowed " + book.getTitle();
    }
    return book.getTitle() + " is already checked out.";
}
```

### **Low Coupling**

All classes interact only through well-defined public methods. No class directly modifies another’s internal fields. This makes the system easier to maintain and extend without creating ripple effects across multiple classes.

### **High Cohesion**

Each class has a single, focused responsibility:

* `Book` manages availability.
* `Member` manages borrowed books.
* `Library` organizes and stores objects.
* `LibrarianController` coordinates actions.