
FROM tomcat:10.1-jdk17-temurin

RUN rm -rf /usr/local/tomcat/webapps/*

WORKDIR /app

COPY src/main/java/ /app/src/

COPY src/main/webapp/ /usr/local/tomcat/webapps/ROOT/

RUN test -f /usr/local/tomcat/webapps/ROOT/WEB-INF/lib/postgresql-42.7.15.jar

RUN mkdir -p /usr/local/tomcat/webapps/ROOT/WEB-INF/classes \
    && find /app/src -name "*.java" > /tmp/sources.txt \
    && javac -cp "/usr/local/tomcat/lib/servlet-api.jar:/usr/local/tomcat/webapps/ROOT/WEB-INF/lib/*" \
       -d /usr/local/tomcat/webapps/ROOT/WEB-INF/classes @/tmp/sources.txt

EXPOSE 8080

CMD ["catalina.sh", "run"]
