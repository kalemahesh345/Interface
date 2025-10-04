<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewp ort" content="width=device-width, initial-scale=1.0">
  <title>Admin Dashboard</title>
  <link rel="stylesheet" href="style.css">
</head>
<body>
  <nav>
    <h2>Admin Dashboard</h2>
    <a href="index.jsp">Logout</a>
  </nav>

  <div class="dashboard">
    <h3>Feedback Reports</h3>
    <table border="1" width="100%" cellpadding="10">
      <tr>
        <th>Teacher</th>
        <th>Student</th>
        <th>Rating</th>
        <th>Comment</th>
      </tr>
      <tr>
        <td>Mr. Sharma</td>
        <td>Rahul</td>
        <td>5</td>
        <td>Excellent teaching</td>
      </tr>
    </table>
  </div>

  <div class="dashboard">
    <h3>Manage Teachers</h3>
    <form>
      <input type="text" placeholder="Teacher Name" required>
      <button type="submit">Add Teacher</button>
    </form>
  </div>
</body>
</html>