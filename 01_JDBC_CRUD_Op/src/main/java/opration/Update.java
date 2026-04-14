package opration;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Update {

	public static void main(String[] args) {
		String driver = "org.postgresql.Driver";
		String url = "jdbc:postgresql://localhost:5432/01_JDBC_CRUD";
		String username = "postgres";
		String password = "root";

		try {
			Class.forName(driver);
			System.out.println("driver loaded");

			Connection con = DriverManager.getConnection(url, username, password);
			System.out.println("connection created");

			Statement stm = con.createStatement();
			System.out.println("statement is created");

			String sql = "update student SET s_email='jadhav@gmail.com' WHERE s_id='101'";

			int result = stm.executeUpdate(sql);

			System.out.println("No. of rows affected : " + result);

			con.close();
			System.out.println("connection closed");

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
