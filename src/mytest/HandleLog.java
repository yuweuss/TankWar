package mytest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class HandleLog {
    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/demo?useSSL=false&characterEncoding=utf-8&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    Connection con;
    PreparedStatement pre;
    ResultSet rs;

    public HandleLog() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            System.out.println("加载数据库驱动失败：" + e);
        }

        String url = getenvOrDefault("DB_URL", DEFAULT_URL);
        String user = getenvOrDefault("DB_USER", "root");
        String password = getenvOrDefault("DB_PASSWORD", "123456");

        try {
            this.con = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            System.out.println("数据库连接失败：" + e);
        }
    }

    private static String getenvOrDefault(String key, String fallback) {
        String val = System.getenv(key);
        return (val != null && !val.trim().isEmpty()) ? val.trim() : fallback;
    }

    public Login queryVerify(Login logins) {
        if (this.con == null) {
            JOptionPane.showMessageDialog(null, "数据库未连接，请检查 DB_URL / DB_USER / DB_PASSWORD 配置！");
            return logins;
        }
        String id = logins.getID();
        String pw = logins.getPassword();
        String sqlStr = "select userid,password from user where userid = ? and password = ?";
        try {
            this.pre = this.con.prepareStatement(sqlStr);
            this.pre.setString(1, id);
            this.pre.setString(2, pw);
            this.rs = this.pre.executeQuery();

            if (this.rs.next()) {
                logins.setSuccess(true);
                JOptionPane.showMessageDialog(null, "登录成功！");
            } else {
                logins.setSuccess(false);
                JOptionPane.showMessageDialog(null, "账号或密码错误！");
            }
        } catch (Exception e) {
            System.out.println("查询出错：" + e);
        }
        return logins;
    }
}
