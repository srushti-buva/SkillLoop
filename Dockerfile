FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN sed 's#^upload.dir=.*#upload.dir=/tmp/skillloop-uploads#' src/main/resources/db.properties.example > src/main/resources/db.properties
RUN printf '<settings><mirrors><mirror><id>google</id><mirrorOf>central</mirrorOf><url>https://maven-central.storage-download.googleapis.com/maven2/</url></mirror></mirrors></settings>' > /tmp/settings.xml
RUN mvn -s /tmp/settings.xml -q clean package -DskipTests

FROM tomcat:10.1-jdk17-temurin
COPY --from=build /app/target/SkillLoop.war /usr/local/tomcat/webapps/SkillLoop.war
RUN mkdir -p /usr/local/tomcat/webapps/ROOT && echo '<% response.sendRedirect("/SkillLoop/"); %>' > /usr/local/tomcat/webapps/ROOT/index.jsp
EXPOSE 8080
