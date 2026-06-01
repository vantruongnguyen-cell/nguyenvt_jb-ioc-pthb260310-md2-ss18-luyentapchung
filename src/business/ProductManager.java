package business;

import model.Product;

import java.sql.*;

public class ProductManager {
    private final String url = "jdbc:postgresql://localhost:5432/product_management";
    private final String user = "postgres";
    private final String password = "nguyenrikkei";

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    public void addProduct(Product p) {
        String sql = "{call add_product(?, ?, ?, ?, ?, ?)}";
        try (Connection conn = getConnection()) {
            conn.setAutoCommit(false); // Bắt đầu Transaction
            try (CallableStatement cstmt = conn.prepareCall(sql)) {
                cstmt.setString(1, p.getProductName());
                cstmt.setFloat(2, p.getProductPrice());
                cstmt.setString(3, p.getProductTitle());
                cstmt.setDate(4, new java.sql.Date(p.getProductCreated().getTime()));
                cstmt.setString(5, p.getProductCatalog());
                cstmt.setObject(6, p.isProductStatus() ? "1" : "0", Types.BIT);

                cstmt.execute();
                conn.commit(); // Thành công thì commit
                System.out.println("Thêm sản phẩm thành công!");
            } catch (SQLException ex) {
                conn.rollback(); // Lỗi thì rollback
                System.err.println("Lỗi thêm mới (đã rollback): " + ex.getMessage());
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void listAll() {
        String sql = "SELECT * FROM get_all_products()";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                System.out.println(String.format("ID: %d | Tên: %s | Giá: %.2f",
                        rs.getInt("product_id"), rs.getString("product_name"), rs.getFloat("product_price")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void showStatistics() {
        String sql = "SELECT * FROM statistics_by_catalog()";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("\n--- THỐNG KÊ DANH MỤC ---");
            while (rs.next()) {
                System.out.println(rs.getString(1) + ": " + rs.getInt(2) + " sản phẩm");
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
