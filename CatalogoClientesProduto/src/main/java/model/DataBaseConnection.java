package model;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;

public class DataBaseConnection {
	
	public static Connection OpenConnection(String DB) throws ClassNotFoundException {
		final String URL = "jdbc:mysql://localhost:3306/"+DB;
		final String USER = "root";
		final String PASSWORD = "Arthur.tz16";
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		try {			
			
			return DriverManager.getConnection(URL, USER, PASSWORD);
		}catch (SQLException e) {
			throw new RuntimeException("Ocorreu um erro ao se conectar ao banco de dados");
		}
	}
	
	public static void CloseConnection(Connection connection) throws SQLException {
		connection.close();
	}
	
}	
