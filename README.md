# Webbprojekt - Movie Management System

Detta är ett Spring Boot-baserat webbprojekt för att hantera en filmdatabas. Systemet tillåter användare att lista, skapa, redigera och söka efter filmer.

## Förutsättningar

- Java 21
- Docker (för databas och SonarQube)
- Maven (ingår via `mvnw`)

## Komma igång

### 1. Starta databasen

Använd Docker Compose för att starta MySQL-databasen:

```bash
docker-compose up -d db
```

Databasen körs på port `3307` lokalt för att undvika konflikter med standardportar. Inloggningsuppgifter:
- **Databas:** `moviedb`
- **Användare:** `movieuser`
- **Lösenord:** `moviepass`

### 2. Starta applikationen

Du kan starta applikationen med Maven-wrapper:

```bash
./mvnw spring-boot:run
```

Applikationen kommer att finnas tillgänglig på [http://localhost:8080](http://localhost:8080).

## Tester

För att köra alla enhetstester och integrationstester:

```bash
./mvnw test
```

### Kodkvalitet (SonarQube)

För att köra en analys med SonarQube, starta först tjänsten:

```bash
docker-compose up -d sonarqube
```

Kör sedan analysen (vänta tills SonarQube har startat helt på [http://localhost:9000](http://localhost:9000)):

```bash
./mvnw clean verify sonar:sonar
```

## Konfiguration av TMDb (Filmomslag)

Applikationen hämtar automatiskt filmomslag via TMDb API. För att detta ska fungera med riktiga posters behöver du:
1. Skapa ett konto på [The Movie Database (TMDb)](https://www.themoviedb.org/).
2. Ansök om en API-nyckel (Settings -> API).
3. Hämta din "API Read-Only Access Token".
4. Uppdatera `src/main/resources/application.properties`:
   ```properties
   tmdb.api.token=DIN_API_TOKEN_HÄR
   ```

Om ingen token anges, eller om en film inte hittas, kommer applikationen att använda en generisk men snygg placeholder-bild från Lorem Flickr.

## Projektstruktur

- `src/main/java`: Innehåller källkod (Controllers, Services, Repositories, Entities, DTOs).
- `src/main/resources/templates`: Thymeleaf-mallar för användargränssnittet.
- `src/main/resources/static`: CSS och andra statiska resurser.
- `Dockerfile`: För att bygga en container av applikationen.
- `docker-compose.yml`: Definition av infrastrukturtjänster (MySQL, SonarQube).

## Teknologier

- **Backend:** Spring Boot 4.0.3, Spring Data JPA, Hibernate.
- **Frontend:** Thymeleaf, CSS3.
- **Databas:** MySQL 8.0 (Runtime), H2 (för tester).
- **Övrigt:** Lombok, Jacoco (kodtäckning), SonarScanner.
