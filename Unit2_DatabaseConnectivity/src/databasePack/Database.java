package databasePack;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import javax.swing.JOptionPane;

public class Database {
	Connection con;

	public Database() throws ClassNotFoundException, SQLException {
	Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
	String server="//AASHIKA\\SQLEXPRESS"; //found in ssms serever portion
	String databaseName= "AdvanceJava_db";
	int port =1433;
	String jdbcUrl="jdbc:sqlserver:"+server+":"+port+";databaseName="+databaseName+";"
			+ "integratedSecurity=true;encrypt=true;trustServerCertificate=true";
	
	con=DriverManager.getConnection(jdbcUrl);
	JOptionPane.showMessageDialog(null, "Connection Obtained");
	}

	
	public Connection getConnection() {
		return con;
	}
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
	 new Database();

	}

}
