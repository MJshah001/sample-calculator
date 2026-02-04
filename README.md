# Sample Calculator Project

A simple Java Maven project with calculator functionality. Perfect for testing automated test generation tools.

## 📦 Project Structure

```
sample-calculator-project/
├── pom.xml
└── src/
    └── main/
        └── java/
            └── com/
                └── example/
                    └── calculator/
                        ├── Calculator.java           # Basic arithmetic operations
                        ├── MathUtils.java            # Utility math functions
                        ├── CalculatorService.java    # Business logic service
                        └── StringCalculator.java     # String-based calculations
```

## 🎯 Features

### Calculator.java
- Basic arithmetic: add, subtract, multiply, divide, modulo
- Advanced operations: power, square root, absolute value
- Comprehensive error handling for edge cases

### MathUtils.java
- Number validation: isEven, isOdd, isPrime
- Mathematical functions: factorial, GCD, LCM
- Statistical operations: average, max, min
- Utility functions: round

### CalculatorService.java
- High-level calculation interface
- Calculation history tracking
- Complex operations: compound interest, distance calculation
- Array operations: sum, average
- Percentage calculations

### StringCalculator.java
- String-based number operations
- Expression evaluation
- Multiple number summation
- Input validation and parsing

## 🚀 Build & Run

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher

### Build the project
```bash
mvn clean compile
```

### Run tests (after test generation)
```bash
mvn test
```

### Generate coverage report (after test generation)
```bash
mvn jacoco:report
```

## 📊 Test Coverage Target

This project is designed to test automated test generation. Expected coverage:
- **Calculator.java**: 80%+ achievable with proper mocking
- **MathUtils.java**: 90%+ (pure utility methods)
- **CalculatorService.java**: 75%+ (complex business logic)
- **StringCalculator.java**: 80%+ (string parsing and validation)

## 🧪 Testing Strategy

### What Should Be Tested
1. **Normal operations**: Standard calculations with valid inputs
2. **Edge cases**: Division by zero, negative square roots, empty arrays
3. **Boundary values**: Large numbers, small decimals, negative values
4. **Error handling**: Invalid operations, null inputs, malformed strings

### What Should Be Mocked
- **CalculatorService**: Mock the Calculator instance to test business logic independently
- **StringCalculator**: Mock the Calculator instance to test string parsing separately

### What Should NOT Be Mocked
- **Calculator**: Pure mathematical operations (no external dependencies)
- **MathUtils**: Static utility methods (no state or dependencies)

## 📝 Example Usage

```java
// Basic calculator
Calculator calc = new Calculator();
double result = calc.add(5, 3); // 8.0

// Service with history
CalculatorService service = new CalculatorService();
double distance = service.calculateDistance(0, 0, 3, 4); // 5.0
List<String> history = service.getHistory(); // See all calculations

// String calculator
StringCalculator strCalc = new StringCalculator();
String result = strCalc.evaluate("10 + 5"); // "15"
String sum = strCalc.sumMultiple("1,2,3,4,5"); // "15"

// Math utilities
boolean isPrime = MathUtils.isPrime(17); // true
long factorial = MathUtils.factorial(5); // 120
int gcd = MathUtils.gcd(48, 18); // 6
```

## 🎓 Learning Objectives

This project demonstrates:
- ✅ Clean architecture with separation of concerns
- ✅ Proper exception handling
- ✅ JavaDoc documentation
- ✅ Dependency injection patterns
- ✅ Stateful vs stateless design
- ✅ Input validation and sanitization

## 🔧 Configuration

The project uses:
- **Java Version**: 11
- **Maven Compiler Plugin**: 3.11.0
- **Encoding**: UTF-8

## 📄 License

This is a sample project for testing purposes. Feel free to use and modify as needed.

## 🤝 Contributing

This project is designed for testing automated test generation. To contribute:
1. Keep the code simple and well-documented
2. Add more calculator features if needed
3. Ensure proper error handling
4. Maintain clean separation of concerns

## 🎯 Use Cases

Perfect for testing:
- Automated test generation tools
- Code coverage analysis
- Mocking frameworks (Mockito)
- JUnit 5 test frameworks
- Static code analysis tools
- CI/CD pipelines

---

**Note**: This project intentionally has NO tests. It's designed to be used with automated test generation tools that will create comprehensive test suites.
