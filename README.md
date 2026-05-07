# SauceDemo Test Automation

## Project Overview
Automated test suite for [SauceDemo](https://www.saucedemo.com/) using Selenium WebDriver with Java and TestNG.

## Test Scenarios Covered
- Valid login
- Invalid login (wrong password, empty username)
- Add to cart and cart count verification

## Technologies Used
- Java 17
- Selenium WebDriver 4.x
- TestNG
- Maven

## How to Run

### Prerequisites
- Java 17 installed
- Maven installed (or use IDE’s built-in Maven)
- Chrome browser installed

### Steps to Run Tests

1. **Clone the repository**  
   `git clone https://github.com/madhumithaksvct/SauceDemo-Test-Automation.git`

2. **Navigate to the project folder**  
   `cd SauceDemo-Test-Automation`

3. **Run tests using Maven**  
   `mvn clean test`

   > The `testng.xml` file is configured to run all test cases.

4. **View Test Reports**  
   After execution, open `test-output/index.html` in a browser to see the TestNG HTML report.

### Alternative: Run from Eclipse/IntelliJ
- Import as an existing Maven project.
- Right-click on `testng.xml` → Run as TestNG suite.
