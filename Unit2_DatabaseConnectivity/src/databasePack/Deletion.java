package databasePack;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import javax.swing.JOptionPane;

public class Deletion {
	
	//need database connection
	Connection con;
	Statement st;
	ResultSet set;
	Scanner input;

	public Deletion()  throws ClassNotFoundException,SQLException {
		con=new Database().getConnection();// we are virtually to database
		st=con.createStatement();
		String delete="DELETE FROM student_tbl  WHERE sid=2";
		 
		st.executeUpdate(delete);
		JOptionPane.showMessageDialog(null, "Data Deleted Sucessfully");
		set=st.executeQuery("SELECT * FROM student_tbl");
		while(set.next()) {
			System.out.println("Name="+set.getString("name"));
			System.out.println("College="+set.getString("college"));
			System.out.println("Address="+set.getString("address"));
		}
	
		
	}

	public static void main(String[] args) throws ClassNotFoundException,SQLException {
		new Deletion();
		

	}

}
