import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MySQLRule {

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
    public static void updatedoghunger(int hunger){
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            // 1. 加载JDBC驱动 (对于现代驱动程序，这一步通常是可选的)
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("JDBC驱动加载成功");

            // 2. 建立连接，并在URL中指定数据库名称
            conn = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
            System.out.println("数据库连接成功");

            // 3. 创建PreparedStatement
            String sql = "INSERT INTO `java表` (`好java`) VALUES (?)"; // 插入语句
            pstmt = conn.prepareStatement(sql);

            // 4. 设置参数
            String newValue = "狗的饱食度" + hunger; // 要插入的值
            pstmt.setString(1, newValue);

            // 5. 执行插入
            int rowsAffected = pstmt.executeUpdate();
            System.out.println("插入成功，影响行数: " + rowsAffected);

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            // 6. 关闭资源
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
