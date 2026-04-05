# Student Management Project

Simple Java servlet-based student management application.

## Files

- `WebContent/index.html` - add student and view students page
- `WebContent/updateform.html` - update student page
- `src/DBConnection.java` - MySQL database connection helper
- `src/AddStudentServlt.java` - servlet to add a student
- `src/DeleteStudentServlet.java` - servlet to delete a student
- `src/UpdateStudentServlet.java` - servlet to update a student
- `src/ViewStudentsServlet.java` - servlet to view students
- `WebContent/WEB-INF/web.xml` - web deployment descriptor

## Notes

- Compile with the Jakarta Servlet API jar in `lib`:
  - `javac -classpath "lib\servlet-api.jar;lib\mysql-connector-j-9.6.0.jar" -d WebContent/WEB-INF/classes src\*.java`
- Deploy this project to a servlet container such as Apache Tomcat.
- The JDBC URL currently points to `jdbc:mysql://localhost:3306/student_db`.
- Adjust database credentials as needed in `src/DBConnection.java`.
