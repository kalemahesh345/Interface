<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Submit Feedback</title>
  <link rel="stylesheet" href="style.css">
  <style>
    body { font-family: Arial, sans-serif; padding: 20px; }
    form { max-width: 400px; margin: auto; background: #f9f9f9; padding: 20px; border-radius: 6px; }
    input, textarea { width: 100%; margin-bottom: 12px; padding: 8px; }
    button { padding: 8px 14px; background: #007BFF; color: white; border: none; border-radius: 4px; }
  </style>
</head>
<body>
  <h2>Submit Feedback</h2>
  <form action="SaveFeedbackServlet" method="post">
    <label>Teacher</label>
    <input type="text" name="teacher" value="<%= request.getParameter("teacher") %>" readonly>

    <label>Subject</label>
    <input type="text" name="subject" value="<%= request.getParameter("subject") %>" readonly>

    <label>Rating (1-5)</label>
    <input type="number" name="rating" min="1" max="5" required>

    <label>Your Feedback</label>
    <textarea name="comment" rows="4" required></textarea>

    <button type="submit">Submit</button>
  </form>
</body>
</html>