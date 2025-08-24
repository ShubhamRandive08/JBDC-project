package Utility;
import java.sql.Connection;
import java.sql.DriverManager;

public class DB {
	// Load the driver class
	private static final String url = "jdbc:mysql://localhost:3306/randive";
	private static final String username = "root";
	private static final String password = "root";
	private static final String name = "root";
	

	public Connection dataBaseConnection() {
		Connection con = null;
		try {
			// Load the driver class
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Establish the connection
			con = DriverManager.getConnection(url, username, password);

		} catch (Exception e) {
			e.getStackTrace();
		}
		return con;
	}

}
