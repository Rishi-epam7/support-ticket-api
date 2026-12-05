import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(urlPatterns = {"/tickets", "/tickets/*"})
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

    // implement GET request part using doGet()
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        //1. Set response type
        response.setContentType("text/plain;charset=UTF-8");
        //2.Extract the path information
        String pathInfo = request.getPathInfo();
        //3.Check whether the URL contains exactly one ticket ID
        if(pathInfo == null || !pathInfo.matches("/[^/]+")){
            response.setStatus(400);
            response.getWriter().println("Unknown path.");
            return;
        }
        //4.Extract ID from URL
        String idText = pathInfo.substring(1);

        //5.Validate that the ID contains only digits
        if(!idText.matches("[0-9]+")){
            response.setStatus(400);
            response.getWriter().println("Invalid ticket id it must be a number.");
            return;
        }
        long id;
        //6.Convert String ID into long
        try {
            id = Long.parseLong(idText);
        }catch (NumberFormatException e){
            response.setStatus(400);
            response.getWriter().println("Invalid ticket id it must be a number.");
            return;
        }
        //7. Check ID is positive
        if(id<=0){
            response.setStatus(400);
            response.getWriter().println("Invalid ticket id it must be a number.");
            return;
        }
        // 8. Find ticket in TicketStore
        Ticket ticket = store.find(id);

        //9. Ticket does not exist
        if(ticket == null){
            response.setStatus(400);
            response.getWriter().println("Ticket not found.");
            return;
        }
        // 10. Ticket found successfully
        response.setStatus(200);
        response.getWriter().println("id=" + ticket.getId());
        response.getWriter().println("title=" + ticket.getTitle());
        response.getWriter().println("status=" + ticket.getStatus());
    }
}