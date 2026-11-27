package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import databasePack.Database;
import model.StudentModel;

public class StudentController {

	Connection con;
	PreparedStatement ps;
	Statement st;
	ResultSet set;

	public StudentController() throws ClassNotFoundException, SQLException {
		con = new Database().getConnection();
		st = con.createStatement();

	}

	public void insertStudent(StudentModel model) throws SQLException {

		String insert = "INSERT INTO student_tbl VALUES(?,?,?)";
		ps = con.prepareStatement(insert);
		ps.setString(1, model.name);
		ps.setString(2, model.college);
		ps.setString(3, model.address);
		ps.execute();
	}

	public StudentModel[] getData() throws SQLException {
		set = st.executeQuery("SELECT * FROM student_tbl");
		StudentModel[] sm =new  StudentModel[100];
		int i = 0;
		while (set.next()) {
			sm[i].name = set.getString("name");
			sm[i].college = set.getString("college");
			sm[i].address = set.getString("address");
i++;
		}
		return sm;
	}

}
