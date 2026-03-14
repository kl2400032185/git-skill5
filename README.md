# Spring Autowiring Demo

## 📋 Overview
Demonstrates Spring Autowiring using the `@Autowired` annotation with annotation-based configuration.

## 🎯 Concepts Covered
- ✅ @Component annotation
- ✅ @Autowired annotation
- ✅ Component scanning
- ✅ Dependency Injection
- ✅ XML + Annotation mixed configuration

## 🛠️ Technologies
- Java 21
- Spring Boot 3.5.11
- Spring Context 6.x
- Maven

## 🚀 How to Run
```bash
# Navigate to project
cd Spring-Autowiring

# Run application
mvn spring-boot:run
```

## 📊 Expected Output
```
Student ID   : 10
Student Name : Divya
Gender       : Female
Course       : Course [id=301, course=Spring Core, dateOfCompletion=25-Jan-2026]
```

## 📂 Project Structure
```
com.klu
├── Course.java (Bean with @Component)
├── Student.java (Bean with @Component & @Autowired)
└── SpringAutowiringApplication.java

src/main/resources
└── applicationContext.xml (Component scanning enabled)
```

## 🎓 Key Concepts

### 1. **@Component Annotation**
Marks the class as a Spring-managed bean. Spring automatically creates an instance.

### 2. **@Autowired Annotation**
Tells Spring to inject the dependency automatically. No need to manually create objects.

### 3. **Component Scanning**
The XML configuration tells Spring to scan the `com.klu` package and find all classes with `@Component`.

### 4. **Dependency Injection Flow**
1. Spring scans com.klu package
2. Finds Course with @Component → creates Course bean
3. Finds Student with @Component → creates Student bean
4. Sees @Autowired in Student → injects Course bean
5. Application gets fully configured Student object

## 📝 Author
[Your Name]

## 📅 Date
[Today's Date]
