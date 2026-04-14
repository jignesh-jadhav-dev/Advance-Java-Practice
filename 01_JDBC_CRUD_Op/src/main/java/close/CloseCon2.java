package close;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

// with the help of try with resourec

public class CloseCon2 {
	public static void main(String[] args) {
		String driver = "org.postgresql.Driver";
		String url = "jdbc:postgresql://localhost:5432/01_JDBC_CRUD";
		String username = "postgres";
		String password = "root";

		try {
			Class.forName(driver);
			System.out.println("driver loaded");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

		// try with resourec
		try (Connection con = DriverManager.getConnection(url, username, password);) {
			System.out.println("connection created");

			Statement stm = con.createStatement();
			System.out.println("statement is created");

			String sql = "update student SET s_email='apna@gmail.com' WHERE s_id='102'";

			int result = stm.executeUpdate(sql);

			System.out.println("No. of rows affected : " + result);

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
