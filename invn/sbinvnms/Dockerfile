FROM openjdk:17-oracle

LABEL mentainer="akdabesamis@mymail.mapua.edu.ph"

WORKDIR /opt/app

EXPOSE 8080

COPY target/sbinvnms-1.0-SNAPSHOT.jar /opt/app/sbinvnms.jar

ENTRYPOINT ["java", "-jar", "sbinvnms.jar"]