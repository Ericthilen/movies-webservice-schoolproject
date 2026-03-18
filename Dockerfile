# ---------- Build stage ----------
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /build

# Cacha beroenden först (sparar tid vid nästa build)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Kopiera källkod och bygg (utan att ladda ner allt igen)
COPY src ./src
RUN mvn package -DskipTests -B -T 1C

# ---------- Run stage ----------
FROM eclipse-temurin:21-jre-jammy
WORKDIR /app

# Optimera Java för snabb start
ENV JAVA_OPTS="-XX:+TieredCompilation -XX:TieredStopAtLevel=1 -Xms256m -Xmx512m"

COPY --from=build /build/target/*.jar app.jar
EXPOSE 8080

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /app/app.jar"]