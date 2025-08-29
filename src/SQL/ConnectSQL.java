package SQL;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ConnectSQL {

	public static String kn = "jdbc:sqlserver://Admin-PC:1433;"
            + "databaseName=master;"
            + "encrypt=false;"
            + "trustServerCertificate=true";
	private static final String username = "sa";
	private static final String password = "123456789";
	public static Connection cnn;
	Statement stmt;

	public ConnectSQL() {
		super();
		try {
			// Load the JDBC driver
			Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
			cnn = DriverManager.getConnection(kn, username, password);
			System.out.println("Connected to the database successfully!");
		} catch (ClassNotFoundException | SQLException ex) {
			ex.printStackTrace(); // Print the stack trace for debugging
			Logger.getLogger(ConnectSQL.class.getName()).log(Level.SEVERE, null, ex);
		}
	}

	public static boolean open() {
		try {
			// Load the JDBC driver
			Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
			cnn = DriverManager.getConnection(kn, username, password);
			System.out.println("Connected to the database successfully!");
			return true;
		} catch (ClassNotFoundException | SQLException ex) {
			ex.printStackTrace(); // Print the stack trace for debugging
			Logger.getLogger(ConnectSQL.class.getName()).log(Level.SEVERE, null, ex);
		}
		return false;
	}

	public static void close() {
		try {
			if (cnn != null) {
				cnn.close();
			}
		} catch (SQLException ex) {
			Logger.getLogger(ConnectSQL.class.getName()).log(Level.SEVERE, null, ex);
		}
	}

	public static void close(PreparedStatement ps) {
		try {
			if (ps != null) {
				ps.close();
			}
		} catch (SQLException ex) {
			Logger.getLogger(ConnectSQL.class.getName()).log(Level.SEVERE, null, ex);
		}
		close();
	}

	public static void close(PreparedStatement ps, ResultSet rs) {
		try {
			if (rs != null) {
				rs.close();
			}
		} catch (SQLException ex) {
			Logger.getLogger(ConnectSQL.class.getName()).log(Level.SEVERE, null, ex);
		}
		close(ps);
	}

	public static void main(String[] args) {
		if (open()) {
			System.out.println("Database connection test successful!");
			close();
		} else {
			System.out.println("Database connection test failed!");
		}
	}

	// thao tac voi du lieu
	public int executeDB(String sql) {
		int n = 0;
		try {
			stmt = cnn.createStatement();
			n = stmt.executeUpdate(sql);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return n;
	}
}
