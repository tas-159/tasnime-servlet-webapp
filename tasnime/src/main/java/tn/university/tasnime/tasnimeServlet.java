package tn.university.tasnime;
import java.io.PrintWriter;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class tasnimeServlet
 */
@WebServlet("/tasnimeServlet")
public class tasnimeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public tasnimeServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String fullName = "Tasnime";

        out.println("<html><body>");
        out.println("<h1>My name is: " + fullName + "</h1>");

        out.println("<h2>Server name: " + request.getServerName() + "</h2>");
        out.println("<h2>Server port: " + request.getServerPort() + "</h2>");
        out.println("<h2>Client IP Address: " + request.getRemoteAddr() + "</h2>");

        out.println("<h2>Current Time: " + new java.util.Date() + "</h2>");

        try {
            out.println("<h2>Computer name: " +
                    java.net.InetAddress.getLocalHost().getHostName() + "</h2>");
        } catch (Exception e) {
            out.println("<h2>Computer name: not available</h2>");
        }

        out.println("<h2>Windows user: " + System.getProperty("user.name") + "</h2>");

        out.println("</body></html>");
    }
	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
