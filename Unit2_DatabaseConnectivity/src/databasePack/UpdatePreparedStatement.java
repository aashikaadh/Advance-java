package databasePack;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UpdatePreparedStatement {

	Connection con;
	PreparedStatement ps; // focus on this
	ResultSet set;
	Statement st;

	public UpdatePreparedStatement() throws ClassNotFoundException, SQLException {
		con = new Database().getConnection();
		st = con.createStatement();
		String updateps = "UPDATE student_tbl SET name=?, college=? WHERE sid=?";
		ps = con.prepareStatement(updateps);
		ps.setString(1, "muskan"); // 1 indicates first parameter maker
		ps.setString(2, "knc");
		ps.setInt(3, 4);
		ps.execute(); // insert data in a table student_tbl-querty execuation
		set = st.executeQuery("SELECT * FROM student_tbl");
		while (set.next()) {
			System.out.println("ID=" + set.getInt("sid") + "Name=" + set.getString("name"));
			System.out.println("College=" + set.getString("college") + "Address=" + set.getString("address"));

		}

	}

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		new UpdatePreparedStatement();

	}

}



