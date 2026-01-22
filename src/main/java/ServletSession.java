import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/session")
public class ServletSession extends HttpServlet {

    private static final String FIRST_NAME = "firstName";
    private static final String LAST_NAME = "lastName";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html; charset=UTF-8");

        String firstName = req.getParameter("firstName");
        String lastName = req.getParameter("lastName");

        PrintWriter writer = resp.getWriter();
        HttpSession session = req.getSession();

        String firstNameAttr = (String) session.getAttribute(FIRST_NAME);
        String lastNameAttr = (String) session.getAttribute(LAST_NAME);

        if (firstNameAttr != null && !firstNameAttr.isEmpty() && lastNameAttr != null && !lastNameAttr.isEmpty()) {
            firstName = (String) session.getAttribute(FIRST_NAME);
            lastName = (String) session.getAttribute(LAST_NAME);
        }

        if (firstName == null || firstName.isEmpty() || lastName == null || lastName.isEmpty()) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            writer.write("Необходимо ввести имя и фамилию!");
        }

        if (firstName != null && !firstName.isEmpty()) {
            session.setAttribute(FIRST_NAME, firstName);
        }

        if (lastName != null && !lastName.isEmpty()) {
            session.setAttribute(LAST_NAME, lastName);
        }

        writer.write("Hello " + firstName + " " + lastName);

    }
    //http://localhost:8080/Session-1.0/session?firstName=Kris&lastName=Kuz
}
