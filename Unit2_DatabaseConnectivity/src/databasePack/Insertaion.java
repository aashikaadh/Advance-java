package databasePack;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import javax.swing.JOptionPane;

public class Insertaion {

		//need database connection
		Connection con;
		Statement st;
		ResultSet set;
		Scanner input;
		
		public Insertaion() throws ClassNotFoundException,SQLException {
			con=new Database().getConnection();// we are virtually to database
			input=new Scanner(System.in);
			String name,college,address;
			System.out.println("Enter your  name:");
			name=input.nextLine();
			System.out.println("Enter your  college:");
			college=input.nextLine();
			System.out.println("Enter your  address:");
			address=input.nextLine();
			
			String insert="INSERT INTO student_tbl VALUES('"+ name +"','"+college+"','"+address+"')";
			st=con.createStatement();
			st.executeUpdate(insert);
			JOptionPane.showMessageDialog(null, "Data Inserted Sucessfully");
			set=st.executeQuery("SELECT * FROM student_tbl");
			while(set.next()) {
				System.out.println("Name="+set.getString("name"));
				System.out.println("College="+set.getString("college"));
				System.out.println("Address="+set.getString("address"));
			}
			
		
	}

	public static void main(String[] args) throws ClassNotFoundException,SQLException{
		new Insertaion();

	}

}
