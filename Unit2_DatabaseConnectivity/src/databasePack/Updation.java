package databasePack;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import javax.swing.JOptionPane;

public class Updation {


		//need database connection
				Connection con;
				Statement st;
				ResultSet set;
				Scanner input;
				
				public Updation() throws ClassNotFoundException,SQLException {
					con=new Database().getConnection();// we are virtually to database
					st=con.createStatement();
					String update="UPDATE student_tbl SET college='vedas college' WHERE college='knc'";
					
					st.executeUpdate(update);
					JOptionPane.showMessageDialog(null, "Data Updated Sucessfully");
					set=st.executeQuery("SELECT * FROM student_tbl");
					while(set.next()) {
						System.out.println("Name="+set.getString("name"));
						System.out.println("College="+set.getString("college"));
						System.out.println("Address="+set.getString("address"));
					}
					
	}

	public static void main(String[] args) throws ClassNotFoundException,SQLException {
	new Updation();

	}

}
