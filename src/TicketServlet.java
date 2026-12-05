import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/tickets")
public class TicketServlet extends HttpServlet {
    private final TicketStore store = new TicketStore();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response) throws IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/plain;charset=UTF-8");

        String title = request.getReader().readLine();

        if (title == null || title.isBlank()) {
            response.setStatus(400);
            response.getWriter().println("Please enter a title.");
            return;
        }

        Ticket ticket = store.create(title.trim());

        response.setStatus(201);
        response.setHeader("Location",
                request.getContextPath() + "/tickets/" + ticket.getId());

        response.getWriter().println("id=" + ticket.getId());
        response.getWriter().println("title=" + ticket.getTitle());
        response.getWriter().println("status=" + ticket.getStatus());
    }
}