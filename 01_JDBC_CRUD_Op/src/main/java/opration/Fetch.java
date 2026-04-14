package opration;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Fetch {

	public static void main(String[] args) {
		String driver = "org.postgresql.Driver";
		String url = "jdbc:postgresql://localhost:5432/01_JDBC_CRUD?user=postgres&password=root";

		try {
			Class.forName(driver);

			Connection con = DriverManager.getConnection(url);

			Statement stm = con.createStatement();

			String sql = "SELECT * FROM student";

			ResultSet rs = stm.executeQuery(sql);

			System.out.println("*************Students**************");

			while (rs.next()) {
				int s_id = rs.getInt(1);
				String s_name = rs.getString(2);
				String s_email = rs.getString(3);
				String s_location = rs.getString(4);

				System.out.println("Sid : " + s_id);
				System.out.println("Name : " + s_name);
				System.out.println("Email : " + s_email);
				System.out.println("Address :" + s_location);
				System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
			}

			con.close();

			System.out.println("records fetched");

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
