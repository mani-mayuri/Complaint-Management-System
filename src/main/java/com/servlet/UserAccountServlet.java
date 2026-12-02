package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

import com.dao.UserDAO;
import com.model.User;

@WebServlet("/userAccount")
public class UserAccountServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
  
    public UserAccountServlet() {
        super();

    }

	protected void doPost(HttpServletRequest request,
	        HttpServletResponse response)
	        throws ServletException, IOException {
	
	    String action = request.getParameter("action");
	
	    UserDAO userDAO = new UserDAO();
	
	    if ("register".equals(action)) {
	
	        String name = request.getParameter("name");
	        String email = request.getParameter("email");
	        String password = request.getParameter("password");
	
	        User user = new User();
	
	        user.setName(name);
	        user.setEmail(email);
	        user.setPassword(password);
	        user.setRole("USER");
	
	        boolean result = userDAO.registerUser(user);
	
	        if (result) {
	            response.sendRedirect("login.html");
	        } else {
	            response.getWriter().println(
	                "<h2>Registration Failed!</h2>");
	        }
	
	    } else if ("login".equals(action)) {
	
	        String email = request.getParameter("email");
	        String password = request.getParameter("password");
	
	        User user = userDAO.login(email, password);
	
	        if (user != null) {

	        	request.getSession().setAttribute("user", user);

	        	if ("ADMIN".equals(user.getRole())) {
	        	    response.sendRedirect("AdminServlet");
	        	} else {
	        	    response.sendRedirect("UserDashboardServlet");
	        	}

	        } else {
	            response.setContentType("text/html;charset=UTF-8");
	            PrintWriter out = response.getWriter();
				out.println("<html>");
				out.println("<head>");
				out.println("<style>");
				out.println("body {");
				out.println("display: flex;");
				out.println("justify-content: center;");
				out.println("align-items: center;");
				out.println("height: 100vh;");
				out.println("font-family: Arial;");
				out.println("}");
				out.println(".btn {");
				out.println("display: inline-block;");
				out.println("background-color: #007bff;");
				out.println("color: white;");
				out.println("padding: 10px 25px;");
				out.println("text-decoration: none;");
				out.println("border-radius: 5px;");
				out.println("}");
				out.println("</style>");
				out.println("</head>");
				out.println("<body>");
				out.println("<div style='text-align:center;'>");
				out.println("<h2>Invalid Email or Password!</h2>");
				out.println("<a href='login.html' class='btn'>Try Again</a>");
				out.println("</div>");
				out.println("</body>");
				out.println("</html>");

	        }
	    }
	}

	@Override

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
	
	    String action = request.getParameter("action");
	
	    if ("logout".equals(action)) {
	
	        HttpSession session = request.getSession(false);
	
	        if (session != null) {
	            session.invalidate();
	        }
	
	        response.sendRedirect("login.html");
	    }
	}


}
