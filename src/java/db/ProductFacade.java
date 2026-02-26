package db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductFacade {

    // ================= BUILD ORDER BY (SORT) =================
    private String buildOrderBy(String order) {
        if ("asc".equalsIgnoreCase(order)) {
            return " ORDER BY price ASC ";
        }
        if ("desc".equalsIgnoreCase(order)) {
            return " ORDER BY price DESC ";
        }
        return " ORDER BY id ";
    }

    // ================= BUILD WHERE (FILTER) =================
    private String buildWhere(String keyword, int categoryId, boolean sale) {
        String where = " WHERE 1=1 ";

        if (keyword != null && !keyword.trim().isEmpty()) {
            where += " AND name LIKE ? ";
        }

        if (categoryId > 0) {
            where += " AND categoryId = ? ";
        }

        if (sale) {
            where += " AND discount > 0 ";
        }

        return where;
    }

    // ================= SET PARAMS =================
    private int setParams(PreparedStatement stm,
            String keyword,
            int categoryId,
            int index) throws SQLException {

        if (keyword != null && !keyword.trim().isEmpty()) {
            stm.setString(index++, "%" + keyword + "%");
        }

        if (categoryId > 0) {
            stm.setInt(index++, categoryId);
        }

        return index;
    }

    // ================= SEARCH + FILTER + SORT + PAGINATION =================
    public List<Product> search(String keyword,
            int categoryId,
            boolean sale,
            String order,
            int page,
            int pageSize) throws SQLException {

        List<Product> list = new ArrayList<>();
        Connection con = DBContext.getConnection();

        String where = buildWhere(keyword, categoryId, sale);
        String orderBy = buildOrderBy(order);

        int from = (page - 1) * pageSize + 1;
        int to = page * pageSize;

        String sql
                = "SELECT * FROM ( "
                + "   SELECT *, ROW_NUMBER() OVER (" + orderBy + ") AS rn "
                + "   FROM Product " + where
                + ") t WHERE rn BETWEEN ? AND ?";

        PreparedStatement stm = con.prepareStatement(sql);

        int i = 1;
        i = setParams(stm, keyword, categoryId, i);

        stm.setInt(i++, from);
        stm.setInt(i++, to);

        ResultSet rs = stm.executeQuery();

        while (rs.next()) {
            Product p = new Product();
            p.setId(rs.getInt("id"));
            p.setName(rs.getString("name"));
            p.setPrice(rs.getDouble("price"));
            p.setDiscount(rs.getDouble("discount"));
            p.setCategoryId(rs.getInt("categoryId"));
            list.add(p);
        }

        con.close();
        return list;
    }

    // ================= COUNT (FOR PAGINATION) =================
    public int count(String keyword,
            int categoryId,
            boolean sale) throws SQLException {

        Connection con = DBContext.getConnection();

        String where = buildWhere(keyword, categoryId, sale);
        String sql = "SELECT COUNT(*) FROM Product " + where;

        PreparedStatement stm = con.prepareStatement(sql);

        int i = 1;
        i = setParams(stm, keyword, categoryId, i);

        ResultSet rs = stm.executeQuery();
        rs.next();

        int total = rs.getInt(1);
        con.close();
        return total;
    }

    // ================= GET PRODUCT DETAIL =================
    public Product getProduct(int id) throws SQLException {

        Connection con = DBContext.getConnection();
        String sql = "SELECT * FROM Product WHERE id = ?";

        PreparedStatement stm = con.prepareStatement(sql);
        stm.setInt(1, id);

        ResultSet rs = stm.executeQuery();

        Product p = null;
        if (rs.next()) {
            p = new Product();
            p.setId(rs.getInt("id"));
            p.setName(rs.getString("name"));
            p.setPrice(rs.getDouble("price"));
            p.setDiscount(rs.getDouble("discount"));
            p.setCategoryId(rs.getInt("categoryId"));
        }

        con.close();
        return p;
    }

    public void updatePriceDiscount(int id, double price, double discount)
            throws SQLException {

        String sql = "UPDATE Product SET price=?, discount=? WHERE id=?";
        try (Connection con = DBContext.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, price);
            ps.setDouble(2, discount);
            ps.setInt(3, id);
            ps.executeUpdate();
        }
    }

    // ================= INSERT PRODUCT (ADMIN) =================
    public void insert(Product p) throws SQLException {

        String sql = "INSERT INTO Product(name, price, discount, categoryId) VALUES (?, ?, ?, ?)";
        Connection con = DBContext.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, p.getName());
        ps.setDouble(2, p.getPrice());
        ps.setDouble(3, p.getDiscount());
        ps.setInt(4, p.getCategoryId());

        ps.executeUpdate();
        con.close();
    }

// ================= DELETE PRODUCT (ADMIN) =================
    public void delete(int id) throws SQLException {

        String sql = "DELETE FROM Product WHERE id=?";
        Connection con = DBContext.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }

    // ================= GET ALL PRODUCTS (ADMIN LIST) =================
public List<Product> getAll() throws SQLException {

    List<Product> list = new ArrayList<>();
    Connection con = DBContext.getConnection();

    String sql = "SELECT * FROM Product ORDER BY id";

    PreparedStatement stm = con.prepareStatement(sql);
    ResultSet rs = stm.executeQuery();

    while (rs.next()) {
        Product p = new Product();
        p.setId(rs.getInt("id"));
        p.setName(rs.getString("name"));
        p.setPrice(rs.getDouble("price"));
        p.setDiscount(rs.getDouble("discount"));
        p.setCategoryId(rs.getInt("categoryId"));
        list.add(p);
    }

    con.close();
    return list;
}

public int countAll() throws SQLException {
    Connection con = DBContext.getConnection();
    String sql = "SELECT COUNT(*) FROM Product";
    PreparedStatement ps = con.prepareStatement(sql);
    ResultSet rs = ps.executeQuery();
    rs.next();
    int total = rs.getInt(1);
    con.close();
    return total;
}

}
