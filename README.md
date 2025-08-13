
# AI Email Assistant Backend

Backend server powering the AI Email Assistant extension. Provides endpoints for generating smart email drafts and quick replies via AI.


##  About
This backend service handles AI-powered email functionalities for the Chrome extension. It accepts user prompts, processes them through AI logic, and returns intelligent drafts or reply suggestions to the extension.


##  Features
- Smart Draft Generation – Create email drafts based on user input.
- Quick Reply Suggestions – Return templated responses for emails.
- REST API – Lightweight, extendable endpoints for integration.
- Secure & Scalable – Designed for production readiness.


##  Built With
- Java (Spring Boot) 
- RESTful API architecture

##  Getting Started

### Prerequisites
- Java 11+ (or your project's runtime environment)
- Access to AI model (e.g., OpenAI, internal model API)


### Installation & Running

# Clone the repository
git clone https://github.com/Prajwal133/AI-Email-Assistant-backend.git
cd AI-Email-Assistant-backend

# Build the project
./mvnw clean install        # for Maven projects
# or
./gradlew build             # for Gradle projects

# Run the server
./mvnw spring-boot:run      # or `./gradlew bootRun`




## Configuration

Store sensitive data like API keys or DB credentials securely—prefer using environment variables or tools like Spring Cloud Config, not hardcoded values.


## Contributing

1. Fork the repo.
2. Create a feature branch: `feature/add-new-endpoint`.
3. Commit your changes: `feat: add draft API`.
4. Submit a Pull Request with a clear description.

---

## License

Released under the **MIT License**. See the [LICENSE](LICENSE) file for details.

---

## Contact

Created by **Prajwal**.
GitHub: [Prajwal133](https://github.com/Prajwal133)
