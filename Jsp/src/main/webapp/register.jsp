<%@ page import="java.sql.*" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Register</title>
  <link rel="stylesheet" href="style.css">
</head>
<body>
<div class="container">
    <h2>Student Registration</h2>
    <form action="register.jsp" method="post">
      <input type="text" name="fullname" placeholder="Full Name" required>
      <input type="text" name="username" placeholder="Username" required>
      <input type="password" name="password" placeholder="Password" required>
      <button type="submit">Register</button>
    </form>
    <p>Already registered? <a href="index.jsp">Login here</a></p>

<%
    String fullname = request.getParameter("fullname");
    String username = request.getParameter("username");
    String passwordInput = request.getParameter("password");

    if(fullname != null && username != null && passwordInput != null &&
       !fullname.trim().isEmpty() && !username.trim().isEmpty() && !passwordInput.trim().isEmpty()) {

        String url = "jdbc:mysql://localhost:3306/tfeedback";
        String dbUser = "root";
        String dbPassword = "kale123";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection(url, dbUser, dbPassword);

            String query = "INSERT INTO users(full_name, username, password) VALUES (?, ?, ?)";
            PreparedStatement ps = c.prepareStatement(query);
            ps.setString(1, fullname);
            ps.setString(2, username);
            ps.setString(3, passwordInput);

            int rows = ps.executeUpdate(); // execute the insert
            if(rows > 0) {
%>
                <script>
                    alert("Registration successful!");
                    window.location.href = "index.jsp"; // redirect to login page
                </script>
<%
            } else {
%>
                <script>
                    alert("Registration failed. Try again!");
                </script>
<%
            }

            ps.close();
            c.close();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
%>
            <script>
                alert("Error: <%= e.getStackTrace() %>");
            </script>
<%
        }
    }
%>

</div>
</body>
</html>