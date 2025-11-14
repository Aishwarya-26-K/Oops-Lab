import java.sql.*;
public class JDBCExample {
 public static void main(String[] args) {
 String url = "jdbc:mysql://localhost:3306/testdb";
 String user = "root";
 String password = "root";
 Connection conn = null;
 try {
 conn = DriverManager.getConnection(url, user, password);
 System.out.println("TC1: Connect to DB successfully → Output: Connected");
 } catch (SQLException e) {
 System.out.println("TC1: Connect to DB successfully → Output: Failed to connect");
 }
 if (conn != null) {
 try (Statement stmt = conn.createStatement();
 ResultSet rs = stmt.executeQuery("SELECT * FROM employees")) { // replace table
 if (rs.next()) {
 System.out.println("TC2: Execute SELECT query → Output: Records displayed");
 } else {
 System.out.println("TC2: Execute SELECT query → Output: No records found");
 }
 } catch (SQLException e) {
 System.out.println("TC2: Execute SELECT query → Output: Error executing query");
 }
 } else {
 System.out.println("TC2: Execute SELECT query → Output: Skipped due to failed
connection");
 }
 try {
 Connection wrongConn = DriverManager.getConnection(url, "wrongUser",
"wrongPass");
 System.out.println("TC3: Invalid credentials → Output: Connected");
 } catch (SQLException e) {
 System.out.println("TC3: Invalid credentials → Output: Access denied");
 }
 if (conn != null) {
 try (Statement stmt = conn.createStatement()) {
 ResultSet rs = stmt.executeQuery("");
 if (!rs.next()) {
 System.out.println("TC4: Execute empty query → Output: No results");
 }
 } catch (SQLException e) {
 System.out.println("TC4: Execute empty query → Output: No results");
 }
 } else {
 System.out.println("TC4: Execute empty query → Output: Skipped due to failed
connection");
 }
 if (conn != null) {
 try (Statement stmt = conn.createStatement()) {
 stmt.executeQuery("SELEC * FORM employees");
 } catch (SQLException e) {
 System.out.println("TC5: Malformed SQL → Output: SQLSyntaxErrorException");
 }
 } else {
 System.out.println("TC5: Malformed SQL → Output: Skipped due to failed
connection");
 }

 try {
 if (conn != null) conn.close();
 } catch (SQLException e) {
 // ignore
 }
 }
}