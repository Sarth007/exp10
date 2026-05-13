import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        request.getRequestDispatcher("link.html").include(request, response);

        String name = request.getParameter("name");
        String password = request.getParameter("password");

        if(password.equals("admin123")) {

            HttpSession session = request.getSession();
            session.setAttribute("name", name);

            out.print("Welcome, " + name);

        } else {
            out.print("Wrong Password!");
            request.getRequestDispatcher("login.html").include(request, response);
        }

        out.close();
    }
}