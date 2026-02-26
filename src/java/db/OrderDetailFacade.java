package db;

import java.sql.*;
import java.util.*;

public class OrderDetailFacade {

    public List<OrderDetail> getByOrderId(int orderId) throws SQLException {
        List<OrderDetail> list = new ArrayList<>();
        Connection con = DBContext.getConnection();

        String sql =
            "SELECT od.quantity, od.price, p.name " +
            "FROM OrderDetail od " +
            "JOIN Product p ON od.productId = p.id " +
            "WHERE od.orderHeaderId = ?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, orderId);

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            OrderDetail d = new OrderDetail();
            d.setQuantity(rs.getInt("quantity"));
            d.setPrice(rs.getDouble("price"));
            d.setProductName(rs.getString("name"));
            list.add(d);
        }

        con.close();
        return list;
    }
}
