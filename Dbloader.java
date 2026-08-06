import java.sql.*;

public class Dbloader {

    public static ResultSet executeSql(String sql) {
        try {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
            } catch (ClassNotFoundException ex) {
                Class.forName("com.mysql.jdbc.Driver");
            }

            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://127.0.0.1:3306/bill?useSSL=false&allowPublicKeyRetrieval=true",
                "root",
                "system"
            );

            Statement stmt = conn.createStatement(
                ResultSet.TYPE_SCROLL_SENSITIVE,
                ResultSet.CONCUR_UPDATABLE
            );

            ResultSet rs = stmt.executeQuery(sql);
            return rs;
        } catch (Exception e) {
            System.err.println("Database Connection Failure: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}
