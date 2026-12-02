
package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import com.dao.ComplaintDAO;
import com.model.Complaint;
import com.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ComplaintServlet")
public class ComplaintServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // 1. Submit a new complaint
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.html");
            return;
        }

        User user = (User) session.getAttribute("user");

        String title = request.getParameter("title");
        String description = request.getParameter("description");

        Complaint complaint = new Complaint();

        complaint.setUserId(user.getId());
        complaint.setTitle(title);
        complaint.setDescription(description);

        ComplaintDAO dao = new ComplaintDAO();

        boolean result = dao.addComplaint(complaint);

        if (result) {
            response.sendRedirect("UserDashboardServlet");
        } else {
            response.getWriter().println("Failed to submit complaint.");
        }
    }


    // 2. Display complaints of the logged-in user
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.html");
            return;
        }

        User user = (User) session.getAttribute("user");

        ComplaintDAO dao = new ComplaintDAO();

        ArrayList<Complaint> complaints =
                dao.getComplaintsByUser(user.getId());

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>My Complaints</title>");

        out.println("<style>");

        out.println("body {");
        out.println("font-family: Arial;");
        out.println("display: flex;");
        out.println("justify-content: center;");
        out.println("align-items: center;");
        out.println("min-height: 100vh;");
        out.println("margin: 0;");
        out.println("background-color: #f4f4f4;");
        out.println("}");

        out.println(".container {");
        out.println("width: 95%;");
        out.println("max-width: 1200px;");
        out.println("padding: 30px;");
        out.println("box-sizing: border-box;");
        out.println("background-color: white;");
        out.println("border-radius: 10px;");
        out.println("box-shadow: 0 0 10px #ccc;");
        out.println("text-align: center;");
        out.println("}");

        out.println("h2 {");
        out.println("text-align: center;");
        out.println("margin-bottom: 25px;");
        out.println("}");

        out.println("table {");
        out.println("background-color: white;");
        out.println("border-collapse: collapse;");
        out.println("width: 100%;");
        out.println("margin: auto;");
        out.println("}");

        out.println("th {");
        out.println("background-color: #2563eb;");
        out.println("color: white;");
        out.println("padding: 12px;");
        out.println("}");

        out.println("td {");
        out.println("padding: 12px;");
        out.println("border: 1px solid #ddd;");
        out.println("}");

        out.println(".back-button {");
        out.println("display: inline-block;");
        out.println("background-color: #2563eb;");
        out.println("color: white;");
        out.println("padding: 12px 20px;");
        out.println("text-decoration: none;");
        out.println("border-radius: 6px;");
        out.println("margin-top: 25px;");
        out.println("}");

        out.println(".back-button:hover {");
        out.println("background-color: #1d4ed8;");
        out.println("}");

        out.println("</style>");
        out.println("</head>");

        out.println("<body>");

        out.println("<div class='container'>");

        out.println("<h2>My Complaints</h2>");

        if (complaints.isEmpty()) {

            out.println("<p>You have not submitted any complaints yet.</p>");

        } else {

            out.println("<table>");

            out.println("<tr>");
            out.println("<th>ID</th>");
            out.println("<th>Title</th>");
            out.println("<th>Description</th>");
            out.println("<th>Status</th>");
            out.println("<th>Created Date</th>");
            out.println("</tr>");

            for (Complaint complaint : complaints) {

                out.println("<tr>");

                out.println("<td>" + complaint.getId() + "</td>");

                out.println("<td>"
                        + escapeHtml(complaint.getTitle()) + "</td>");

                out.println("<td>"
                        + escapeHtml(complaint.getDescription()) + "</td>");

                out.println("<td>"
                        + escapeHtml(complaint.getStatus()) + "</td>");

                out.println("<td>"
                        + complaint.getCreatedDate() + "</td>");

                out.println("</tr>");
            }

            out.println("</table>");
        }

        out.println("<a href='UserDashboardServlet' class='back-button'>"
                + "Back to Dashboard</a>");

        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }


    // Convert special characters before displaying database text
    private String escapeHtml(String value) {

        if (value == null) {
            return "";
        }

        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
