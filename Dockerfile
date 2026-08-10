FROM eclipse-temurin:17-jdk AS builder

WORKDIR /app

COPY . .

RUN mkdir -p build/classes

RUN javac \
    -cp "lib/servlet-api.jar:lib/mysql-connector-j-9.4.0.jar" \
    -d build/classes \
    src/com/students/*.java

RUN mkdir -p build/war/WEB-INF/classes

RUN cp -r webContent/* build/war/

RUN cp -r build/classes/* build/war/WEB-INF/classes/

RUN jar -cvf build/StudentRegistrationApp.war -C build/war .

FROM tomcat:9-jdk17-temurin

COPY --from=builder /app/build/StudentRegistrationApp.war /usr/local/tomcat/webapps/

COPY --from=builder /app/lib/mysql-connector-j-9.4.0.jar /usr/local/tomcat/lib/

EXPOSE 8080
