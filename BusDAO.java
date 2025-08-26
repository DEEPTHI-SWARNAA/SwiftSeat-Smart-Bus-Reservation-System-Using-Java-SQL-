package busreservation;
import java.sql.*;

public class BusDAO {//DAO-Data Access Object-to access bus related information
	public void displayBusInfo() throws SQLException{
		String query="Select * from buss";
		Connection con=dbconnection.getConnection();
		Statement st=con.createStatement();
		ResultSet rs=st.executeQuery(query);
		while(rs.next()) {//to loop the resultset
			System.out.println("bus no:"+rs.getInt(1));
			if(rs.getInt(2)==0) {
				System.out.println("AC: no");
			}
			else {
				System.out.println("AC: yes");
				System.out.println("capacity:"+rs.getInt(3));
			}
		}
		System.out.println("-----------------");
		
	}
	public int getCapacity(int id) throws SQLException{
		String query="select capacity from buss where id="+id;
		Connection con=dbconnection.getConnection();
		Statement stmt=con.createStatement();
		ResultSet rs=stmt.executeQuery(query);
		rs.next();
		return rs.getInt(1);
		
	}

}
