# Support Ticket API — Group 1

A plain Java Servlet that accepts a problem title and creates an OPEN ticket.
The ticket store is in memory and resets when the application restarts.

## Build and deploy

Use JDK 17 and Tomcat 10.1. Set TOMCAT_DIR to your local Tomcat folder.

```sh
TOMCAT_DIR=/path/to/apache-tomcat
mkdir -p webapp/WEB-INF/classes
javac -cp "$TOMCAT_DIR/lib/servlet-api.jar" -d webapp/WEB-INF/classes src/*.java
jar --create --file support-api.war -C webapp WEB-INF
cp support-api.war "$TOMCAT_DIR/webapps/"
"$TOMCAT_DIR/bin/catalina.sh" run
```

## Verified local behavior

```sh
curl -i -H 'Content-Type: text/plain' --data 'Cannot log in' http://localhost:8080/support-api/tickets
curl -i -H 'Content-Type: text/plain' --data '' http://localhost:8080/support-api/tickets
curl -i -H 'Content-Type: text/plain' --data 'Printer is jammed' http://localhost:8080/support-api/tickets
```

The first request returned 201, Location /support-api/tickets/1, and an OPEN
ticket. The blank request returned 400 with "Please enter a title." The last
request returned 201 with ticket 2. The Location URL is the handoff to Group
2 once the GET handler is integrated.
