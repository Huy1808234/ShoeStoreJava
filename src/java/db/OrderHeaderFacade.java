package db;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class OrderHeaderFacade {

    // ================= INSERT ORDER (CHECKOUT) =================
    public void insert(OrderHeader orderHeader)
            throws ClassNotFoundException, SQLException {

        Connection con = DBContext.getConnection();

        try {
            con.setAutoCommit(false);

            // ===== INSERT ORDER HEADER =====
            String sqlHeader
                    = "INSERT INTO OrderHeader(date, status, customerId, employeeId) "
                    + "VALUES (?, ?, ?, ?)";

            PreparedStatement psHeader
                    = con.prepareStatement(sqlHeader, Statement.RETURN_GENERATED_KEYS);

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            psHeader.setString(1, sdf.format(orderHeader.getDate()));
            psHeader.setString(2, "PENDING");
            psHeader.setInt(3, orderHeader.getCustomerId());
            psHeader.setInt(4, 1);

            psHeader.executeUpdate();

            ResultSet rs = psHeader.getGeneratedKeys();
            if (rs.next()) {
                orderHeader.setId(rs.getInt(1));
            } else {
                throw new SQLException("Cannot get OrderHeader ID");
            }

            // ===== INSERT ORDER DETAIL =====
            String sqlDetail
                    = "INSERT INTO OrderDetail(orderHeaderId, productId, quantity, price, discount) "
                    + "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement psDetail = con.prepareStatement(sqlDetail);

            for (OrderDetail d : orderHeader.getDetails()) {
                psDetail.setInt(1, orderHeader.getId());
                psDetail.setInt(2, d.getProductId());
                psDetail.setInt(3, d.getQuantity());
                psDetail.setDouble(4, d.getPrice());
                psDetail.setDouble(5, d.getDiscount());
                psDetail.executeUpdate();
            }

            con.commit();

        } catch (SQLException ex) {
            con.rollback();
            throw ex;
        } finally {
            con.close();
        }
    }

    //PAYMENT SUCCESS
    public static void markPaid(int orderId, double totalAmount) {
        try (Connection con = DBContext.getConnection()) {

            String sql = "UPDATE OrderHeader "
                    + "SET status = 'PAID', totalAmount = ? "
                    + "WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, totalAmount);
            ps.setInt(2, orderId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //  PAYMENT FAILED 
    public static void markFailed(int orderId) {
        try (Connection con = DBContext.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE OrderHeader SET status = 'FAILED' WHERE id = ?"
            );
            ps.setInt(1, orderId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //  GET ORDERS BY CUSTOMER 
    public List<OrderHeader> getOrdersByCustomer(int customerId)
            throws SQLException, ClassNotFoundException {

        List<OrderHeader> list = new ArrayList<>();
        Connection con = DBContext.getConnection();

        String sql
                = "SELECT * FROM OrderHeader WHERE customerId = ? ORDER BY id DESC";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, customerId);

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            OrderHeader o = new OrderHeader();
            o.setId(rs.getInt("id"));
            o.setDate(rs.getDate("date"));
            o.setStatus(rs.getString("status"));
            o.setCustomerId(rs.getInt("customerId"));
            o.setEmployeeId(rs.getInt("employeeId"));
            list.add(o);
        }

        con.close();
        return list;
    }

    public int countAll() throws SQLException {
        Connection con = DBContext.getConnection();
        String sql = "SELECT COUNT(*) FROM OrderHeader";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        rs.next();
        int total = rs.getInt(1);
        con.close();
        return total;
    }

    public double getTotalRevenue() throws SQLException {
        Connection con = DBContext.getConnection();
        String sql = "SELECT SUM(totalAmount) FROM OrderHeader";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        double revenue = 0;
        if (rs.next()) {
            revenue = rs.getDouble(1);
        }
        con.close();
        return revenue;
    }

    public List<OrderHeader> getLatest(int limit) throws SQLException {
        List<OrderHeader> list = new ArrayList<>();
        Connection con = DBContext.getConnection();

        String sql
                = "SELECT TOP (?) "
                + "   oh.id, oh.date, oh.status, oh.totalAmount, "
                + "   a.name AS customerName "
                + "FROM OrderHeader oh "
                + "JOIN Customer c ON oh.customerId = c.id "
                + "JOIN Account a ON c.id = a.id "
                + "ORDER BY oh.id DESC";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, limit);

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            OrderHeader oh = new OrderHeader();
            oh.setId(rs.getInt("id"));
            oh.setDate(rs.getTimestamp("date"));
            oh.setStatus(rs.getString("status"));
            oh.setTotalAmount(rs.getDouble("totalAmount"));

            oh.setCustomerName(rs.getString("customerName"));

            list.add(oh);
        }

        con.close();
        return list;
    }

    // ================= REVENUE BY DAY =================
    public List<Object[]> revenueByDay() throws SQLException {

        List<Object[]> list = new ArrayList<>();
        Connection con = DBContext.getConnection();

        String sql
                = "SELECT CAST(date AS DATE) AS d, SUM(totalAmount) AS total "
                + "FROM OrderHeader "
                + "WHERE status = 'PAID' "
                + "GROUP BY CAST(date AS DATE) "
                + "ORDER BY d";

        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            list.add(new Object[]{
                rs.getDate("d").toString(),
                rs.getDouble("total")
            });
        }

        con.close();
        return list;
    }

// ================= REVENUE BY MONTH =================
    public List<Object[]> revenueByMonth() throws SQLException {

        List<Object[]> list = new ArrayList<>();
        Connection con = DBContext.getConnection();

        String sql
                = "SELECT YEAR(date) AS y, MONTH(date) AS m, SUM(totalAmount) AS total "
                + "FROM OrderHeader "
                + "WHERE status = 'PAID' "
                + "GROUP BY YEAR(date), MONTH(date) "
                + "ORDER BY YEAR(date), MONTH(date)";

        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            String label = rs.getInt("y") + "-" + rs.getInt("m");
            list.add(new Object[]{label, rs.getDouble("total")});
        }

        con.close();
        return list;
    }

// ================= REVENUE BY YEAR =================
    public List<Object[]> revenueByYear() throws SQLException {

        List<Object[]> list = new ArrayList<>();
        Connection con = DBContext.getConnection();

        String sql
                = "SELECT YEAR(date) AS y, SUM(totalAmount) AS total "
                + "FROM OrderHeader "
                + "WHERE status = 'PAID' "
                + "GROUP BY YEAR(date) "
                + "ORDER BY YEAR(date)";

        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            list.add(new Object[]{
                rs.getInt("y"),
                rs.getDouble("total")
            });
        }

        con.close();
        return list;
    }

}
