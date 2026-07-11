package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/studentdb";
    private static final String USER = "root";
    private static final String PASSWORD = "Vijay@2004";

    /*
     * ================= OLD CODE =================
     *
     * public static Connection getconnection() {
     *     try {
     *         Connection connection =
     *                 DriverManager.getConnection(URL, USER, PASSWORD);
     *
     *         System.out.println("✅ Database Connected Successfully");
     *         return connection;
     *
     *     } catch (Exception e) {
     *         System.out.println("❌ Connection Failed");
     *         e.printStackTrace();
     *         return null;
     *     }
     * }
     *
     * ============================================
     */


    // ================= NEW CODE =================

    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(URL, USER, PASSWORD);

    }
}