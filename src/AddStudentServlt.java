package src;
import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
@WebServlet("/addStudent")
public class AddStudentServlt extends HttpServlet {
 protected void doPost(HttpServletRequest req, HttpServletResponse res) {
  try {
   Connection conn = DBConnection.getConnection();
 
   PreparedStatement ps = conn.prepareStatement(
    "INSERT INTO students(name,age,course,email) VALUES(?,?,?,?)");
 
   ps.setString(1, req.getParameter("name"));
   ps.setInt(2, Integer.parseInt(req.getParameter("age")));
   ps.setString(3, req.getParameter("course"));
   ps.setString(4, req.getParameter("email"));
 
   ps.executeUpdate();
 
   res.sendRedirect("viewStudents");
  } catch(Exception e){e.printStackTrace();}
 }
}