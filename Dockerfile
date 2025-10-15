FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -B -q -DskipTests dependency:go-offline
COPY . .

ENV BASE_URL=https://fakerestapi.azurewebsites.net

ENTRYPOINT ["mvn","-B","-q","clean","test","-DbaseUrl=${BASE_URL}"]


