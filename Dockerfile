# 1. Use Java (already installed inside container)
FROM openjdk:17

# 2. Set working folder inside container
WORKDIR /app

# 3. Copy your JAR into container
COPY BankOfKigali.jar app.jar

# 4. Run your program
CMD ["java", "-jar", "app.jar"]