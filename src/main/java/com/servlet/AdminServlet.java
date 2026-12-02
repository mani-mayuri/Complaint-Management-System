
package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import com.dao.ComplaintDAO;
import com.model.Complaint;
import com.model.User;

@WebServlet("/AdminServlet")
public class AdminServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Check whether the admin is logged in
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.html");
            return;
        }

        // Get the logged-in user
        User user = (User) session.getAttribute("user");

        // Check whether the logged-in user is an admin
        if (!"ADMIN".equals(user.getRole())) {
            response.sendRedirect("UserDashboardServlet");
            return;
        }

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        String action = request.getParameter("action");

        // Display all complaints
        if ("view".equals(action)) {

            ComplaintDAO dao = new ComplaintDAO();

            ArrayList<Complaint> complaints = dao.getAllComplaints();

            out.println("<html>");
            out.println("<head>");
            out.println("<title>All Complaints</title>");

            out.println("<style>");

            out.println("body {");
            out.println("font-family: Arial;");
            out.println("background-color: #f4f4f4;");
            out.println("padding: 30px;");
            out.println("}");

            out.println("h2 { text-align: center; }");

            out.println("table {");
            out.println("width: 100%;");
            out.println("border-collapse: collapse;");
            out.println("background-color: white;");
            out.println("}");

            out.println("th, td {");
            out.println("border: 1px solid #ddd;");
            out.println("padding: 12px;");
            out.println("text-align: center;");
            out.println("}");

            out.println("th {");
            out.println("background-color: #007bff;");
            out.println("color: white;");
            out.println("}");

            out.println(".back {");
            out.println("display: inline-block;");
            out.println("background-color: #007bff;");
            out.println("color: white;");
            out.println("padding: 10px 20px;");
            out.println("text-decoration: none;");
            out.println("border-radius: 5px;");
            out.println("margin-top: 20px;");
            out.println("}");

            // Hide dropdown arrow
            out.println("select {");
            out.println("appearance: none;");
            out.println("-webkit-appearance: none;");
            out.println("-moz-appearance: none;");
            out.println("background-image: none;");
            out.println("border: 1px solid #ccc;");
            out.println("padding: 5px 10px;");
            out.println("cursor: pointer;");
            out.println("}");

            out.println("button {");
            out.println("background-color: #007bff;");
            out.println("color: white;");
            out.println("border: none;");
            out.println("padding: 6px 12px;");
            out.println("border-radius: 4px;");
            out.println("cursor: pointer;");
            out.println("}");

            out.println("</style>");
            out.println("</head>");

            out.println("<body>");

            out.println("<h2>All Complaints</h2>");
            String message = request.getParameter("message");

            if ("updated".equals(message)) {

                out.println("<p style='color:green; text-align:center;'>"
                        + "Complaint status updated successfully!"
                        + "</p>");

            } else if ("failed".equals(message)) {

                out.println("<p style='color:red; text-align:center;'>"
                        + "Complaint status update failed!"
                        + "</p>");
            }

            if (complaints.isEmpty()) {

                out.println("<h3 style='text-align:center;'>"
                        + "No complaints found!</h3>");

            } else {

                out.println("<table>");

                out.println("<tr>");
                out.println("<th>ID</th>");
                out.println("<th>User ID</th>");
                out.println("<th>Title</th>");
                out.println("<th>Description</th>");
                out.println("<th>Update Status</th>");
                out.println("<th>Delete</th>");
                out.println("<th>Created Date</th>");
                out.println("</tr>");

                for (Complaint complaint : complaints) {

                    out.println("<tr>");

                    out.println("<td>" + complaint.getId() + "</td>");

                    out.println("<td>" + complaint.getUserId() + "</td>");

                    out.println("<td>"
                            + escapeHtml(complaint.getTitle()) + "</td>");

                    out.println("<td>"
                            + escapeHtml(complaint.getDescription()) + "</td>");

                    // Status dropdown and update button
                    out.println("<td>");

                    out.println("<form action='AdminServlet' method='post'>");
                    out.println("<input type='hidden' name='action' value='update'>");

                    out.println("<input type='hidden' name='complaintId' value='"
                            + complaint.getId() + "'>");

                    out.println("<select name='status'>");

                    out.println("<option value='Pending' "
                            + ("Pending".equals(complaint.getStatus()) ? "selected" : "")
                            + ">Pending</option>");

                    out.println("<option value='In Progress' "
                            + ("In Progress".equals(complaint.getStatus()) ? "selected" : "")
                            + ">In Progress</option>");

                    out.println("<option value='Resolved' "
                            + ("Resolved".equals(complaint.getStatus()) ? "selected" : "")
                            + ">Resolved</option>");

                    out.println("</select>");

                    out.println("<button type='submit'>Update</button>");

                    out.println("</form>");

                    out.println("</td>");

                 // Delete button
                    out.println("<td>");

                    out.println("<form action='AdminServlet' method='post' "
                            + "onsubmit=\"return confirm('Are you sure you want to delete this complaint?');\">");

                    out.println("<input type='hidden' name='action' value='delete'>");

                    out.println("<input type='hidden' name='complaintId' value='"
                            + complaint.getId() + "'>");

                    out.println("<button type='submit' style='background-color:red;'>"
                            + "Delete</button>");

                    out.println("</form>");

                    out.println("</td>");

                    // Created Date
                    out.println("<td>"
                            + complaint.getCreatedDate() + "</td>");

                    out.println("</tr>");
                }

                out.println("</table>");
            }

            out.println("<a href='AdminServlet' class='back'>"
                    + "Back to Dashboard</a>");

            out.println("</body>");
            out.println("</html>");

        } else {

            // Display Admin Dashboard

            out.println("<html>");
            out.println("<head>");
            out.println("<title>Admin Dashboard</title>");

            out.println("<style>");

            out.println("body {");
            out.println("font-family: Arial;");
            out.println("display: flex;");
            out.println("justify-content: center;");
            out.println("align-items: center;");
            out.println("height: 100vh;");
            out.println("margin: 0;");
            out.println("}");

            out.println(".container {");
            out.println("text-align: center;");
            out.println("padding: 30px;");
            out.println("border: 1px solid #ddd;");
            out.println("border-radius: 10px;");
            out.println("}");

            out.println(".link {");
            out.println("display: block;");
            out.println("background: #007bff;");
            out.println("color: white;");
            out.println("padding: 12px;");
            out.println("margin: 12px;");
            out.println("text-decoration: none;");
            out.println("border-radius: 5px;");
            out.println("}");

            out.println("</style>");
            out.println("</head>");

            out.println("<body>");

            out.println("<div class='container'>");

            out.println("<h2>Welcome Admin, "
                    + escapeHtml(user.getName()) + "</h2>");

            out.println("<a class='link' href='AdminServlet?action=view'>"
                    + "View All Complaints</a>");

            out.println("<a class='link' href='userAccount?action=logout'>"
                    + "Logout</a>");

            out.println("</div>");

            out.println("</body>");
            out.println("</html>");
        }
    }

    // Update complaint status

	protected void doPost(HttpServletRequest request,
	        HttpServletResponse response)
	        throws ServletException, IOException {
	
	    HttpSession session = request.getSession(false);
	
	    if (session == null || session.getAttribute("user") == null) {
	        response.sendRedirect("login.html");
	        return;
	    }
	
	    User user = (User) session.getAttribute("user");
	
	    if (!"ADMIN".equals(user.getRole())) {
	        response.sendRedirect("UserDashboardServlet");
	        return;
	    }
	
	    String action = request.getParameter("action");
	
	    int complaintId = Integer.parseInt(
	            request.getParameter("complaintId"));
	
	    ComplaintDAO dao = new ComplaintDAO();
	
	    // Delete complaint
	    if ("delete".equals(action)) {
	
	        boolean result = dao.deleteComplaint(complaintId);
	
	        if (result) {
	            response.sendRedirect(
	                    "AdminServlet?action=view&message=deleted");
	        } else {
	            response.sendRedirect(
	                    "AdminServlet?action=view&message=deleteFailed");
	        }
	
	    }
	
	    // Update complaint status
	    else if ("update".equals(action)) {
	
	        String status = request.getParameter("status");
	
	        if (!"Pending".equals(status)
	                && !"In Progress".equals(status)
	                && !"Resolved".equals(status)) {
	
	            response.sendRedirect("AdminServlet?action=view");
	            return;
	        }
	
	        boolean result = dao.updateComplaintStatus(complaintId, status);
	
	        if (result) {
	            response.sendRedirect(
	                    "AdminServlet?action=view&message=updated");
	        } else {
	            response.sendRedirect(
	                    "AdminServlet?action=view&message=failed");
	        }
	    }
	}


    // Convert special characters before displaying database text in HTML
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
