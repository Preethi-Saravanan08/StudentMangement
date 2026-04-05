package src;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
@WebServlet("/viewStudents")
public class ViewStudentsServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
  PrintWriter out = res.getWriter();
 
  try {
   Connection conn = DBConnection.getConnection();
   ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM students");
 
   out.println("<table border=1>");
   while(rs.next()){
    out.println("<tr><td>"+rs.getInt(1)+"</td><td>"+rs.getString(2)+"</td></tr>");
   }
   out.println("</table>");
  } catch(Exception e){e.printStackTrace();}
 }
}