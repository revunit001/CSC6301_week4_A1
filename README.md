# CSC6301 Module 4 Assignment 1

## Flexible Notification System

### Author

Michael  W. Smith

---

## Project Description

This project demonstrates the use of composition, interfaces, and Java collections to create a flexible notification system.

The system supports multiple notification methods through a common interface. Currently implemented notification services include:

* EmailService
* SMSService

The design allows additional notification services, such as WhatsAppService, to be added in the future without modifying the core AlertSystem class.

---

## Files Included

* NotificationMedium.java
* EmailService.java
* SMSService.java
* AlertSystem.java
* NotificationDemo.java
* AI transparency - program logic.md
* doc directory with javadocs
* smithmw_module_04_A1_UML_diagram.pdf

---

## Program Structure

### NotificationMedium Interface

The NotificationMedium interface defines a common contract for all notification services.

Required method:

```java
void send(String message);
```

Any notification service that implements this interface can be used by the AlertSystem.

---

### EmailService

Implements the NotificationMedium interface and sends messages using email notifications.

---

### SMSService

Implements the NotificationMedium interface and sends messages using SMS notifications.

---

### AlertSystem

The AlertSystem class manages notifications and stores a session log of all messages sent.

Responsibilities:

* Stores the current NotificationMedium
* Sends notifications through the active medium
* Allows the notification medium to be changed at runtime
* Maintains an ArrayList<String> message log

Methods:

* AlertSystem(...)
* setMedium(...)
* notifyUser(...)
* displayLog()

---

### NotificationDemo

Contains the main() method used to demonstrate and test the notification system.

---

## Composition Over Inheritance

This project uses composition instead of inheritance.

The AlertSystem class contains a NotificationMedium object:

```java
private NotificationMedium medium;
```

This allows the notification method to be changed during program execution without modifying the AlertSystem class.

Example:

```java
alertSystem.setMedium(new SMSService());
```

Future services such as WhatsAppService can be added by implementing the NotificationMedium interface.

---

## Java Collections Framework

The project uses:

```java
ArrayList<String>
```

to maintain a log of all notifications sent during the current session.

Each call to notifyUser() stores the message in the ArrayList.

---

## Compilation Instructions

Open a command prompt in the project directory and run:

```text
javac *.java
```

---

## Execution Instructions

Run the program using:

```text
java NotificationDemo
```

---

## Sample Output

```text
EMAIL notification sent: System maintenance begins at 10:00 PM.

SMS notification sent: Security alert detected at main entrance.

Message Log:
- System maintenance begins at 10:00 PM.
- Security alert detected at main entrance.
```
