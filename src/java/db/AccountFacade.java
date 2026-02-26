/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package db;

import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import utils.Hasher;

/**
 *
 * @author PHT
 */
public class AccountFacade {

    public boolean emailExists(String email) throws SQLException {
        Connection con = DBContext.getConnection();
        PreparedStatement stm
                = con.prepareStatement("SELECT id FROM Account WHERE email = ?");
        stm.setString(1, email);
        ResultSet rs = stm.executeQuery();
        boolean exists = rs.next();
        con.close();
        return exists;
    }

    public boolean register(Account acc) throws Exception {

        Connection con = DBContext.getConnection();
        con.setAutoCommit(false);

        try {
            //  CHECK EMAIL TRƯỚC
            if (emailExists(acc.getEmail())) {
                throw new Exception("Email already exists");
            }

            PreparedStatement stmAcc = con.prepareStatement(
                    "INSERT INTO Account(name, address, phone, email, password, role) VALUES (?,?,?,?,?,?)",
                    PreparedStatement.RETURN_GENERATED_KEYS
            );

            stmAcc.setString(1, acc.getName());
            stmAcc.setString(2, acc.getAddress());
            stmAcc.setString(3, "");
            stmAcc.setString(4, acc.getEmail());
            stmAcc.setString(5, Hasher.hash(acc.getPassword()));
            stmAcc.setString(6, "ROLE_CUSTOMER");

            stmAcc.executeUpdate();

            ResultSet rs = stmAcc.getGeneratedKeys();
            if (!rs.next()) {
                throw new Exception("Cannot get account id");
            }
            int accountId = rs.getInt(1);

            PreparedStatement stmCus = con.prepareStatement(
                    "INSERT INTO Customer(id, shipToAddress) VALUES (?,?)"
            );
            stmCus.setInt(1, accountId);
            stmCus.setString(2, acc.getAddress());
            stmCus.executeUpdate();

            con.commit();
            return true;

        } catch (Exception e) {
            con.rollback();
            throw e;
        } finally {
            con.close();
        }
    }

    public Account login(String email, String password) throws SQLException, NoSuchAlgorithmException {
        Account account = null;
        //Tạo connection để kết nối vào db
        Connection con = DBContext.getConnection();
        //Tạo đối tượng Statement để thực hiện lệnh SQL
        PreparedStatement stm = con.prepareStatement("select * from Account where enabled = 1 and email = ? and password=?");
        //Thực hiện câu lệnh SQL
        stm.setString(1, email);
        stm.setString(2, Hasher.hash(password));
        ResultSet rs = stm.executeQuery();
        //Đọc một record và lưu vào account
        if (rs.next()) {
            //Đọc một record và lưu vào đối tượng account
            account = new Account();
            account.setId(rs.getInt("id"));
            account.setName(rs.getString("name"));
            account.setAddress(rs.getString("address"));
            account.setPhone(rs.getString("phone"));
            account.setEmail(rs.getString("email"));
            //account.setPassword(rs.getString("password"));
            //account.setEnabled(rs.getBoolean("enabled"));
            account.setRole(rs.getString("role"));
        }
        //Đóng kết nối từ ứng dụng vào db để giải phóng tài nguyên
        con.close();
        return account;
    }
}
