package busreservation;

import java.sql.SQLException;
import java.util.Scanner;

public class busdemo {
	public static void main(String[] args)throws SQLException {
		BusDAO busDAO=new BusDAO();
		busDAO.displayBusInfo();
		
		int userOpt=1;
		Scanner s=new Scanner(System.in);
		while(userOpt==1) {
			System.out.println("enter 1 to book nad 2 to exit");
			userOpt=s.nextInt();
			if(userOpt==1) {
				Booking booking=new Booking();
				if(booking.isAvailable()) {
					bookingDAO bookingdao=new bookingDAO();
					bookingdao.addBooking(booking);
					System.out.println("yr booking is confiremed");
				}
				else {
					System.out.println("sorry,bus is full");
				}
				
			}
			
		}
	}

}
