package busreservation;
//import java.sql.*;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
public class Booking {
	String passengerName;
	int busNo;
	Date date;
	Booking(){
		Scanner s=new Scanner(System.in);
		System.out.println("enter name of passenger:");
		passengerName=s.next();
		System.out.println("enter bus no:");
		busNo=s.nextInt();
		System.out.println("Enter date dd-mm-yyyy");
		String dateInput=s.next();
		SimpleDateFormat dateFormat =new SimpleDateFormat("dd-MM-yyyy");
		
		try {
			date=dateFormat.parse(dateInput);
		}catch(ParseException e) {
			e.printStackTrace();
		}
		
	}
	public boolean isAvailable() throws SQLException{
		BusDAO busdao=new BusDAO();
		bookingDAO bookingDAO =new bookingDAO();
		int capacity=busdao.getCapacity(busNo);//the method tells the bus capacity
		int booked=bookingDAO.getBookCount(busNo,date);
		return booked<capacity?true:false;
	}

}
