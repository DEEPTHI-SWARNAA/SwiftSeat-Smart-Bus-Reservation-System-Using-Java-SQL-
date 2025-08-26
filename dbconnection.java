package busreservation;
import java.sql.*;

public class dbconnection {
	static final String url="jdbc:mysql://localhost:3306/bus";
	static final String username="root";
	static final String password="";
	
	public static Connection getConnection() throws SQLException{  //for connection  and return its object and //exception to throw error when there is error in connection
		return DriverManager.getConnection(url,username,password);
	}

}
