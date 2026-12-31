import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MySQLList {

    // JDBC URL, 用户名和密码
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/yzzdnb";
    private static final String JDBC_USER = "root";
    private static final String JDBC_PASSWORD = "YOUR_PASSWORD";

    // 加载JDBC驱动
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            e.printStackTrace();
        }
    }

    // 获取数据库连接
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
    }

    // 测试连接
    public static void main(String[] args) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            // 加载JDBC驱动 (对于现代驱动程序，这一步通常是可选的)
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("JDBC驱动加载成功");

            // 建立连接，并在URL中指定数据库名称
            conn = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
            System.out.println("数据库连接成功");

            // 创建PreparedStatement
            String sql = "SELECT `好java` FROM `java表`"; // 查询java表的所有数据
            pstmt = conn.prepareStatement(sql);

            // 执行查询
            rs = pstmt.executeQuery();
            System.out.println("查询执行完毕");

            // 处理结果集
            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                String value = rs.getString("好java");

                System.out.println("值: " + value);
            }

            if (!hasData) {
                System.out.println("查询结果为空");
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            // 关闭资源
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}