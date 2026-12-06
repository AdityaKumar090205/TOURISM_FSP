package master.utilities;

import java.sql.*;

public class ConnectionFactory {

	public Connection getConn() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			return DriverManager.getConnection(System.getenv("TOURISM_DB_URL"),
					System.getenv("TOURISM_DB_USER"), System.getenv("TOURISM_DB_PASSWORD"));
		} catch (ClassNotFoundException | SQLException exception) {
			exception.printStackTrace();
			return null;
		}
	}
}
