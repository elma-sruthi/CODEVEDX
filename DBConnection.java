import java.sql.Connection;
import java.sql.DriverManager;
public class DBConnection {
	private static final String URL = "jdbc:mysql://localhost:3306/StudentDB";
	private static final String USER ="root";
	private static final String PASSWORD = "sruthi9505";
	public static Connection getConnection() {
		Connection conn = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection(URL, USER, PASSWORD);
		} catch (Exception e) {
			System.out.println(" " + e.getMessage());
		}
		return conn;
	}
}
