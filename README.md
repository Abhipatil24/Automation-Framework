Selenium Automation Framework

A Selenium WebDriver framework built with Java, TestNG and the Page Object Model, using the Campos Coffee website (camposcoffee.com) as the application under test.

Tech stack
Java 17
Selenium WebDriver 4.35.0
TestNG 7.11.0
Maven
Features
Page Object Model design
Chrome, Edge and Firefox support, selected in a properties file
Base test class for browser setup and page load timeout
Utilities for explicit waits, dropdowns, mouse actions and element text
Custom exceptions for invalid browser and dropdown selections
Project structure
Automation_framework/
├── pom.xml
└── src/
    ├── main/java/
    │   ├── constant/          Supported browsers
    │   ├── customexception/   Custom exceptions
    │   ├── pages/             Page classes
    │   ├── testbase/          Base test class
    │   └── utils/             Reusable utilities
    ├── main/resources/        config.properties
    └── test/java/testcases/   Test classes
Setup
Install JDK 17, Maven and a supported browser.
Clone the repository:
git clone https://github.com/Abhipatil24/Automation-Framework.git
cd Automation-Framework/Automation_framework
Update src/main/resources/config.properties:
url=https://www.camposcoffee.com/
browser=chrome
username=your-test-email
password=your-test-password

Do not commit real credentials.

Run the tests
mvn clean test

You can also right-click LoginTest in IntelliJ IDEA and choose Run.

Current coverage
Login with valid credentials
Planned
Login with invalid and empty credentials
Registration and forgot password
My Account and home page checks
TestNG suite file and test reports
Author

Abhishek Patil, QA Engineer LinkedIn | Portfolio
