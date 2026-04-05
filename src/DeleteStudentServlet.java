package src;
import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
@WebServlet("/deleteStudent")
public class DeleteStudentServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req, HttpServletResponse res){
  try{
   Connection conn = DBConnection.getConnection();
 
   PreparedStatement ps = conn.prepareStatement(
   "DELETE FROM students WHERE id=?");
 
   ps.setInt(1, Integer.parseInt(req.getParameter("id")));
 
   ps.executeUpdate();
   res.sendRedirect("viewStudents");
 
  }catch(Exception e){e.printStackTrace();}
 }
}