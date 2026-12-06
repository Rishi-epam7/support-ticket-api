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

# Group 2 — Get ticket by id

`GET /support-api/tickets/{id}` returns one ticket from the in-memory store.
It is handled by `doGet()` in `TicketServlet`, which looks the ticket up with
`TicketStore.find(id)`.

```sh
curl -i http://localhost:8080/support-api/tickets/1
curl -i http://localhost:8080/support-api/tickets/abc
curl -i http://localhost:8080/support-api/tickets/999
curl -i http://localhost:8080/support-api/tickets
```

| Request | Status | Body |
| --- | --- | --- |
| Existing id, such as `/tickets/1` | 200 | `id=1`, `title=...`, `status=OPEN` |
| Non-numeric or zero id, such as `/tickets/abc` | 400 | `Invalid ticket id it must be a number.` |
| Id that does not exist, such as `/tickets/999` | 404 | `Ticket not found.` |
| No id or extra path segments, such as `/tickets` or `/tickets/1/2` | 404 | `Unknown path.` |

Create a ticket with the Group 1 POST first. The store resets when the
application restarts, so ids start again at 1.
