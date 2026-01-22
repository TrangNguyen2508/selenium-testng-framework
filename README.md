# Selenium TestNG Automation Framework

This project is a custom Selenium automation testing framework built with Java and TestNG.  
It demonstrates real-world automation practices such as framework design, reporting, logging, and data-driven testing.

The project automates end-to-end flows on the SauceDemo website.

---

## 🚀 Technologies Used
- Java
- Selenium WebDriver
- TestNG
- Maven
- Page Object Model (POM)
- Extent Report
- CSV (Data-driven testing)

---

## 📂 Project Structure
base/ → BaseTest, BasePage
driver/ → DriverFactory
listeners/ → TestListener (screenshot & reporting)
pages/ → Page Object classes
tests/ → Test classes
utils/ → Config, CSV reader, Wait utils, Logger
resources/ → config.properties, test data
testng.xml → Test execution configuration


---

## ✅ Framework Features
- Page Object Model (POM) architecture
- WebDriver management using DriverFactory
- Configuration via `config.properties`
- Browser selection via `testng.xml`
- Data-driven testing using CSV + TestNG DataProvider
- Screenshot captured automatically on test failure
- Extent Report with step-level logging
- Custom TestNG Listener
- Support for suite, groups, and parallel execution via testng.xml

---

## ▶️ How to Run Tests

### Run with Maven
```bash
mvn test -DsuiteXmlFile=testng.xml
Run manually

Open project in IntelliJ

Right-click on testng.xml

Select Run

🌐 Demo Application

Website under test:
https://www.saucedemo.com

Test flows covered:

Login

Add product to cart

Checkout

Verify order success

📊 Test Report

After execution, HTML report is generated at:

/reports/extent-report.html


Report includes:

Pass/Fail status

Step-by-step logs

Screenshots on failure

👩‍💻 Author

Trang Nguyen – QA / Automation Engineer (Learner)

