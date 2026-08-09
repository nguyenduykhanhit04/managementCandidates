/**
 * Copyright(C) 2026 Luvina Software Company
 *
 * DBConnection.java, 10/08/2026
 */
package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * class dinh nghia lop DBConnection dung de ket noi co so du lieu
 * @author khanh
 */
public class DBConnection {
    // Thong tin dang nhap co so du lieu
    private static final String URL = "jdbc:mysql://localhost:3306/candidate_management_db";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    /**
     * decription Ham lay ket noi den MySQL
     * @author khanh
     *
     * @return doi tuong Connection
     */
    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Tai driver ket noi MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.err.println("Khong tim thay MySQL Driver.");
        } catch (SQLException e) {
            System.err.println("Ket noi that bai: " + e.getMessage());
        }
        return conn;
    }
}
