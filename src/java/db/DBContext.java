package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBContext {

    // CHÚ Ý: Đã xóa "ClassNotFoundException" ở dòng này để tránh lỗi cho các file khác
    public static Connection getConnection() throws SQLException {
        try {
            // Nạp driver cho SQL Server
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            System.out.println("Lỗi: Không tìm thấy Driver!");
            e.printStackTrace();
        }

        // Cấu hình kết nối
        String url = "jdbc:sqlserver://ADMIN-PC\\SQLEXPRESS;databaseName=ShoeStore;encrypt=true;trustServerCertificate=true;";
        String user = "sa";
        String password = "1"; // <-- Sửa lại pass SQL của bạn nếu khác

        return DriverManager.getConnection(url, user, password);
    }

    public static void main(String[] args) {
        try {
            System.out.println(getConnection());
            System.out.println("Kết nối thành công!");
        } catch (Exception e) {
            System.out.println("Kết nối thất bại!");
            e.printStackTrace();
        }
    }
}