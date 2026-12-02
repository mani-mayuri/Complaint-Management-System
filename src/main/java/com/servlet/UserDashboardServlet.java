
package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

import com.model.User;

@WebServlet("/UserDashboardServlet")
public class UserDashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public UserDashboardServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.html");
            return;
        }

        User user = (User) session.getAttribute("user");

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>User Dashboard</title>");

        out.println("<style>");

        out.println("body {");
        out.println("display: flex;");
        out.println("justify-content: center;");
        out.println("align-items: center;");
        out.println("min-height: 100vh;");
        out.println("margin: 0;");
        out.println("font-family: Arial;");
        out.println("background-color: #f2f2f2;");
        out.println("}");

        out.println(".container {");
        out.println("text-align: center;");
        out.println("background-color: white;");
        out.println("padding: 40px;");
        out.println("border-radius: 10px;");
        out.println("box-shadow: 0 0 10px gray;");
        out.println("width: 400px;");
        out.println("}");

        out.println("h2 {");
        out.println("color: #1e293b;");
        out.println("}");

        out.println("h3 {");
        out.println("color: #475569;");
        out.println("margin-bottom: 30px;");
        out.println("}");

        out.println(".link {");
        out.println("display: block;");
        out.println("padding: 12px;");
        out.println("margin: 15px 0;");
        out.println("background-color: #2563eb;");
        out.println("color: white;");
        out.println("text-decoration: none;");
        out.println("border-radius: 6px;");
        out.println("}");

        out.println(".link:hover {");
        out.println("background-color: #1d4ed8;");
        out.println("}");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        out.println("<div class='container'>");

        out.println("<h2>Welcome, " + user.getName() + "!</h2>");

        out.println("<h3>Welcome to Complaint Management System</h3>");

        out.println("<a class='link' href='raiseComplaint.html'>Raise a Complaint</a>");

        out.println("<a class='link' href='ComplaintServlet'>View My Complaints</a>");
        out.println("<a class='link' href='userAccount?action=logout'>Logout</a>");

        out.println("</div>");

        out.println("</body>");

        out.println("</html>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}
