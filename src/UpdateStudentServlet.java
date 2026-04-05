package src;
import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
@WebServlet("/updateStudent")
public class UpdateStudentServlet extends HttpServlet {
 protected void doPost(HttpServletRequest req, HttpServletResponse res){
  try{
   Connection conn = DBConnection.getConnection();
 
   PreparedStatement ps = conn.prepareStatement(
   "UPDATE students SET name=?,course=? WHERE id=?");
 
   ps.setString(1, req.getParameter("name"));
   ps.setString(2, req.getParameter("course"));
   ps.setInt(3, Integer.parseInt(req.getParameter("id")));
 
   ps.executeUpdate();
   res.sendRedirect("viewStudents");
 
  }catch(Exception e){e.printStackTrace();}
 }
}