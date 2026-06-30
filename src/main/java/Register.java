import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/Register")
public class Register extends HttpServlet {
	
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		PrintWriter writer = response.getWriter();
		Connection conn = null;
		PreparedStatement statement = null;
		try {
			// Load and register the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			// Establish the connection
			String url = "jdbc:mysql://localhost:3306/database-name";
			String user = "root";
			String pwd = "password";
			
			conn = DriverManager.getConnection(url, user, pwd);
			
			// Create the statement and write the query
			String sql = "INSERT INTO servlet(name, email, password) VALUES (?, ?, ?)";
			statement = conn.prepareStatement(sql);
			
			statement.setString(1, name);
			statement.setString(2, email);
			statement.setString(3, password);
			
			// Execute the query
			int result = statement.executeUpdate();
			
			if(result == 0) {
				writer.println("<h1>Could not logged</h1>");
				writer.println("<h1>Login failed...</h1>");
			} else {
				writer.print("<h1>Welcome " + name + ", you have successfully logged in...</h1>");
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (statement != null) {
				    statement.close();
				}

				if (conn != null) {
				    conn.close();
				}
				writer.close();
			} catch (SQLException e) {
				e.printStackTrace();
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		}
		
		
	
	}

}
