package mytest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class HandleReg {
    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/demo?useSSL=false&characterEncoding=utf-8&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    Connection con;
    PreparedStatement preSql;

    public HandleReg() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception exception) {
            System.out.println("加载数据库驱动失败：" + exception);
        }

        String url = getenvOrDefault("DB_URL", DEFAULT_URL);
        String user = getenvOrDefault("DB_USER", "root");
        String password = getenvOrDefault("DB_PASSWORD", "123456");

        try {
            this.con = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            System.out.println("数据库连接失败：" + e);
        }
    }

    private static String getenvOrDefault(String key, String fallback) {
        String val = System.getenv(key);
        return (val != null && !val.trim().isEmpty()) ? val.trim() : fallback;
    }

    public boolean writeReg(Register register) {
        String id = register.getID();
        String password = register.getPassword();

        if (id == null || id.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "账号不能为空！");
            return false;
        }
        if (this.con == null) {
            JOptionPane.showMessageDialog(null, "数据库未连接，请检查 DB_URL / DB_USER / DB_PASSWORD 配置！");
            return false;
        }

        String sqlStr = "INSERT INTO user (userid, password) VALUES (?, ?)";
        int ok = 0;

        try {
            this.preSql = this.con.prepareStatement(sqlStr);
            this.preSql.setString(1, id);
            this.preSql.setString(2, password);
            ok = this.preSql.executeUpdate();
            this.con.close();
        } catch (SQLException e) {
            System.out.println("SQL执行错误：" + e);
            JOptionPane.showMessageDialog(null, "注册失败，账号可能已存在！");
            return false;
        } catch (Exception e) {
            System.out.println("其他错误：" + e);
            return false;
        }

        if (ok != 0) {
            JOptionPane.showMessageDialog(null, "注册成功！");
            return true;
        }

        return false;
    }
}
