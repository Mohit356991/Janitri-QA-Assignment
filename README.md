# Janitri Login Automation Framework

This project is a **Selenium Automation Framework** built for the **Janitri Dashboard Login Page**  
using **Java, Selenium WebDriver, TestNG, and Page Object Model (POM)**.

---

## 🚀 Tech Stack
- Java
- Selenium WebDriver
- TestNG
- Maven
- WebDriverManager

---

## 📂 Project Structure
```
JanitriLoginAutomation/
 ├── src/main/java/
 │    ├── base/
 │    │    └── BaseTest.java        # Browser setup & teardown
 │    ├── pages/
 │    │    └── LoginPage.java       # Page Object for Login Page
 │
 ├── src/test/java/
 │    └── tests/
 │         └── LoginTests.java      # Test Cases
 │
 ├── pom.xml                        # Maven dependencies
 └── README.md                      # Project documentation
```

---

## ⚙️ Setup Instructions
1. Clone this repository:
   ```bash
   git clone https://github.com/your-username/JanitriLoginAutomation.git
   ```
2. Import the project into **IntelliJ IDEA / Eclipse** as a **Maven Project**
3. Run the following command to install dependencies:
   ```bash
   mvn clean install
   ```

---

## 🧪 Test Cases Implemented
- Verify Login button disabled when fields are empty  
- Verify password masking and unmasking with Eye Icon  
- Verify invalid login shows error message  

---

## ▶️ Run Tests
Run tests with TestNG:
```bash
mvn test
```

---

## 🔧 Notes
- Update the **locators** in `LoginPage.java` according to the actual login page HTML (`https://dev-dash.janitri.in`).  
- Framework is kept simple (no Cucumber/BDD) as per assignment requirements.  

---

✅ Ready for submission 🚀
