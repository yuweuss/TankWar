package mytest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class HandleChange {
    Connection con;

    PreparedStatement sql;

    ResultSet rs;

    public HandleChange() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception exception) {}
        String uri = "jdbc:mysql://localhost:3306/demo?useSSL=true&characterEncoding=utf-8";
        try {
            this.con = DriverManager.getConnection(uri, "root", "083912abc");
        } catch (Exception e) {
            System.out.println(e.toString());
        }
        if (this.con == null)
            return;
    }

    public Change query(Change ch) {
        String sqlStr = "update user set password=? where userid =?";
        try {
            this.sql = this.con.prepareStatement(sqlStr);
            this.sql.setString(1, ch.getPassword());
            this.sql.setString(2, ch.getID());
            int ok = this.sql.executeUpdate();
            ch.setSuccess(true);
            System.out.println(ok);
        } catch (Exception e) {
            System.out.println(e.toString());
        }
        return ch;
    }
}
