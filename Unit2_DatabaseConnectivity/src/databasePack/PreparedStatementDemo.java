package databasePack;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PreparedStatementDemo {

	Connection con;
	PreparedStatement ps; // focus on this
	ResultSet set;
	Statement st;

	public PreparedStatementDemo() throws ClassNotFoundException, SQLException {
		con = new Database().getConnection();
		st = con.createStatement();
		String insertps = "INSERT INTO student_tbl VALUES(?,?,?)";
		ps = con.prepareStatement(insertps);
		ps.setString(1, "AAshika"); // 1 indicates first parameter maker
		ps.setString(2, "morgan");
		ps.setString(3, "pyuthan");
		ps.execute(); // insert data in a table student_tbl-querty execuation
		set = st.executeQuery("SELECT * FROM student_tbl");
		while (set.next()) {
			System.out.println("ID=" + set.getInt("sid") + "Name=" + set.getString("name"));
			System.out.println("College=" + set.getString("college") + "Address=" + set.getString("address"));

		}

	}

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		new PreparedStatementDemo();

	}

}
