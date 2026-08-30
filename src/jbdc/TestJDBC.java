package jbdc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestJDBC {

    public static void main(String[] args) {
        // Thông tin kết nối MySQL
        String url = "jdbc:mysql://localhost:3307/QuanLyBenhNhan?useSSL=false&serverTimezone=UTC";
        String user = "root";          // đổi nếu user MySQL khác
        String password = "29061612"; // đổi thành mật khẩu MySQL của bạn

        try {
            // Nạp driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Tạo kết nối
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Kết nối thành công tới MySQL!");

            // Tạo statement
            Statement stmt = conn.createStatement();

            // Thực hiện truy vấn
            String sql = "SELECT * FROM BenhNhan";
            ResultSet rs = stmt.executeQuery(sql);

            // Duyệt kết quả
            System.out.println("===== DANH SÁCH BỆNH NHÂN =====");
            while (rs.next()) {
                String maBn = rs.getString("ma_bn");
                String hoTen = rs.getString("ho_ten");
                int tuoi = rs.getInt("tuoi");
                String gioiTinh = rs.getString("gioi_tinh");
                String benh = rs.getString("benh");

                System.out.printf("%s | %s | %d | %s | %s%n", maBn, hoTen, tuoi, gioiTinh, benh);
            }

            // Đóng kết nối
            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
