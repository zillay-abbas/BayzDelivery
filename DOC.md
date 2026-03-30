
### 1. Start the Database
Run the following command in the project root directory to start PostgreSQL:

```bash
docker compose up
```

This will start a PostgreSQL container as defined in `docker-compose.yml`.

### 2. Run the Application

**Option A: Using Gradle Wrapper**
```bash
./gradlew bootRun
```

**Option B: Using an IDE**
- Import the project as a Gradle project in your IDE (IntelliJ IDEA, Eclipse, etc.)
- Run the `BayzDeliveryApplication` main class

### 3. Access the API
The application will be available at `http://localhost:8081`
