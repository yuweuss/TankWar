package mytest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class HandleChange {
    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/demo?useSSL=false&characterEncoding=utf-8&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    Connection con;
    PreparedStatement sql;
    ResultSet rs;

    public HandleChange() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception ignored) {
        }

        String uri = getenvOrDefault("DB_URL", DEFAULT_URL);
        String user = getenvOrDefault("DB_USER", "root");
        String password = getenvOrDefault("DB_PASSWORD", "123456");

        try {
            this.con = DriverManager.getConnection(uri, user, password);
        } catch (Exception e) {
            System.out.println("数据库连接失败：" + e);
        }
    }

    private static String getenvOrDefault(String key, String fallback) {
        String val = System.getenv(key);
        return (val != null && !val.trim().isEmpty()) ? val.trim() : fallback;
    }

    public Change query(Change ch) {
        if (this.con == null) {
            return ch;
        }
        String sqlStr = "update user set password=? where userid =?";
        try {
            this.sql = this.con.prepareStatement(sqlStr);
            this.sql.setString(1, ch.getPassword());
            this.sql.setString(2, ch.getID());
            int ok = this.sql.executeUpdate();
            ch.setSuccess(ok > 0);
        } catch (Exception e) {
            System.out.println(e.toString());
        }
        return ch;
    }
}
