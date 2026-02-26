package db;

import java.sql.*;
import java.util.*;

public class CategoryFacade {

    public List<Category> getAll() throws SQLException {
        List<Category> list = new ArrayList<>();
        Connection con = DBContext.getConnection();

        String sql = "SELECT id, name FROM Category";
        PreparedStatement stm = con.prepareStatement(sql);
        ResultSet rs = stm.executeQuery();

        while (rs.next()) {
            Category c = new Category();
            c.setId(rs.getInt("id"));
            c.setName(rs.getString("name"));
            list.add(c);
        }

        con.close();
        return list;
    }
}
