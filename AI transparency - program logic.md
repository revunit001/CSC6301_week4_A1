# CSC6301 Module 4 Assignment 1

# AI Usage Transparency and Program Logic Report

## Student

Michael W. Smith

---

# Generative AI Usage Transparency

## AI Tools Used

ChatGPT was used as a learning and development aid throughout this project. AI assistance was used to better understand object-oriented design concepts, interfaces, composition, UML relationships, Java Collections Framework usage, JavaDoc formatting, and general project organization.

All code was reviewed, understood, and tested before submission.

---

## Example Prompts Used

The following prompts were used during development:

* Explain the difference between composition and inheritance in Java.
* Create an example of a notification system using interfaces and composition.
* How should an ArrayList be used to maintain a session log?
* Explain how interfaces support software reuse.
* Generate JavaDocs for an interface and implementing classes.
* Explain the difference between aggregation and composition in UML.
* Review my UML diagram for correctness.
* Explain how the AlertSystem stores and uses NotificationMedium objects.
* How would a future WhatsAppService fit into this design?
* Review my README file for completeness.

---

## How AI Output Was Used

AI-generated suggestions were used as learning examples and design references.

The final implementation was reviewed and modified before inclusion in the project.

Examples of modifications include:

* Moving the program entry point into a separate NotificationDemo class.
* Revising JavaDocs for clarity and consistency.
* Refining UML relationships to better reflect composition-based design.
* Adjusting class descriptions and documentation wording.
* Simplifying method descriptions and improving readability.

---

## How AI Output Was Evaluated

AI suggestions were compared against:

* Assignment requirements
* Week 4 lecture material
* Java syntax rules
* UML standards
* Instructor expectations

Suggestions that did not align with assignment requirements were modified or discarded.

---

# Program Logic and Design Explanation

## Project Goal

The purpose of this project is to create a flexible notification system that can send messages through different communication methods while minimizing future code changes.

The project demonstrates:

* Interfaces
* Composition
* Software reuse
* Runtime flexibility
* Java Collections Framework usage

---

## NotificationMedium Interface

The NotificationMedium interface defines a common contract for all notification services.

```java
void send(String message);
```

Any class that implements this interface can be used by the AlertSystem.

Current implementations include:

* EmailService
* SMSService

Future implementations can be added without modifying existing code.

Examples:

* WhatsAppService
* PushNotificationService
* SlackService

---

## EmailService and SMSService

EmailService and SMSService implement the NotificationMedium interface.

Both classes provide their own version of:

```java
send(String message)
```

This allows different notification methods to be used while maintaining a consistent interface.

The AlertSystem does not need to know how each service sends messages. It only needs to know that the service supports the send() method defined by the interface.

---

## Composition-Based Design

The project uses composition rather than inheritance.

The AlertSystem class contains a NotificationMedium object:

```java
private NotificationMedium medium;
```

Instead of creating specialized subclasses such as:

```text
EmailAlertSystem
SMSAlertSystem
WhatsAppAlertSystem
```

the system stores a NotificationMedium object and delegates notification behavior to that object.

This allows notification behavior to be changed during program execution.

Example:

```java
alertSystem.setMedium(new SMSService());
```

The AlertSystem remains unchanged while the notification behavior changes.

This design improves flexibility, maintainability, and software reuse.

---

## Runtime Flexibility

The setMedium() method allows the notification service to be changed while the program is running.

Example:

```java
alertSystem.setMedium(new SMSService());
```

The AlertSystem can immediately begin using SMS notifications without requiring modifications to the AlertSystem class.

Future notification services can be added by implementing the NotificationMedium interface and supplying the new object through setMedium().

---

## Message Logging with ArrayList

The AlertSystem maintains a session log using:

```java
private ArrayList<String> messageLog;
```

When a notification is sent:

```java
messageLog.add(message);
```

stores the message in the collection.

This allows the program to maintain a history of all notifications sent during the current execution.

The displayLog() method iterates through the ArrayList and displays all stored messages.

This demonstrates the use of the Java Collections Framework as required by the assignment.

---

## NotificationDemo Class

The NotificationDemo class contains the program entry point.

```java
public static void main(String[] args)
```

This class creates and configures the notification system, sends sample messages, and demonstrates changing notification methods at runtime.

Separating the demonstration code from AlertSystem follows the Single Responsibility Principle by keeping the AlertSystem focused solely on notification management.

---

## Software Reuse Benefits

The design supports future enhancements without modifying existing core classes.

For example, a future WhatsAppService could be added:

```java
public class WhatsAppService
        implements NotificationMedium
{
    @Override
    public void send(String message)
    {
        System.out.println(
            "[WhatsApp] Sending message: "
            + message);
    }
}
```

The new service could immediately be used through:

```java
alertSystem.setMedium(
        new WhatsAppService());
```

without modifying AlertSystem or NotificationMedium.

This demonstrates software reuse and maintainability through composition and interfaces.

---

# Lessons Learned

This project reinforced several object-oriented programming concepts:

* Interfaces create reusable contracts.
* Composition provides greater flexibility than inheritance.
* ArrayLists provide dynamic storage for collections of data.
* UML diagrams can represent object relationships and software architecture.
* Well-designed systems can be extended through new classes rather than modifying existing code.

The final design satisfies the assignment requirements while supporting future expansion through additional notification services.
