<%@ page import="java.sql.*" %>
<%@ page import="javax.servlet.http.*" %>
<%@ page import="javax.servlet.*" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Login - Feedback System</title>
  <link rel="stylesheet" href="style.css">
</head>
<body>
  <div class="container">
    <h2>Login</h2>
    <form action="index.jsp" method="post">
      <input type="text" name="username" placeholder="Username" required>
      <input type="password" name="password" placeholder="Password" required>

      <select name="role" id="role" required>
          <option value="student">Student</option>
          <option value="admin">Teacher/Admin</option>
      </select>

      <button type="submit">Login</button>
    </form>
    <p>Not registered? <a href="register.jsp">Create account</a></p>

    <%

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");


        if(username != null && password != null && role != null) {
            String url = "jdbc:mysql://localhost:3306/tfeedback";
            String dbUser = "root";
            String dbPassword = "kale123";

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection c = DriverManager.getConnection(url, dbUser, dbPassword);


                String query = "SELECT * FROM users WHERE username=? AND password=? AND role=?";
                PreparedStatement ps = c.prepareStatement(query);
                ps.setString(1, username);
                ps.setString(2, password);
                ps.setString(3, role);

                ResultSet rs = ps.executeQuery();

                if(rs.next()) {

                    session.setAttribute("username", username);
                    session.setAttribute("role", role);

                    if("student".equals(role)) {
                        response.sendRedirect("studentDashbord.jsp");
                    } else if("admin".equals(role)) {
                        response.sendRedirect("admin.jsp");
                    }
                } else {
                    out.println("<p style='color:red;'>Invalid username, password, or role!</p>");
                }

                rs.close();
                ps.close();
                c.close();

            } catch (Exception e) {

                e.printStackTrace();
                out.println("<p style='color:red;'>Login failed. Please try again later.</p>");
            }
        }
    %>
  </div>
</body>
</html>