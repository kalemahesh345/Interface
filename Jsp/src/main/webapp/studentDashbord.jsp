<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Student Dashboard</title>
  <link rel="stylesheet" href="style.css">
  <style>
    body { font-family: Arial, sans-serif; }
    nav { background: #333; color: #fff; padding: 10px 20px; display: flex; justify-content: space-between; }
    nav a { color: #fff; text-decoration: none; }
    table { width: 100%; border-collapse: collapse; margin-top: 20px; }
    th, td { border: 1px solid #ccc; padding: 10px; text-align: center; }
    button, a.btn { padding: 6px 12px; background: #007BFF; color: white; border: none; border-radius: 4px; text-decoration: none; }
  </style>
</head>
<body>
  <nav>
    <h2>Student Dashboard</h2>
    <a href="index.jsp">Logout</a>
  </nav>

  <div class="dashboard">
    <h3>Teachers & Subjects</h3>
    <table>
      <thead>
        <tr>
          <th>Teacher</th>
          <th>Subject</th>
          <th>Action</th>
        </tr>
      </thead>
      <tbody>
        <tr>
          <td>Mr. Sharma</td>
          <td>Math</td>
          <td><a class="btn" href="feedbackform.jsp?teacher=Mr. Sharma&subject=Math">Give Feedback</a></td>
        </tr>
        <tr>
          <td>Ms. Gupta</td>
          <td>English</td>
          <td><a class="btn" href="feedbackform.jsp?teacher=Ms. Gupta&subject=English">Give Feedback</a></td>
        </tr>
      </tbody>
    </table>
  </div>
</body>
</html>