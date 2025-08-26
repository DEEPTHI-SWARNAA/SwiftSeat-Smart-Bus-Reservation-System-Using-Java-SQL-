package busreservation;

public class BusRes {
	private int busno;
	private boolean ac;
	private int capacity;//get and set
    BusRes(int no,boolean ac,int cap){//constructor-grt all the information from bus and initializes its object
		this.busno=no;
		this.ac=ac;
		this.capacity=cap;
	}
	public int getBusNo() {//accessor
		return busno;
	}
	public boolean isAc() {
		return ac;
	}
	public int getCapacity() {//accessor method
		return capacity;
	} 
	public void setAc(boolean val) {//mutator
		this.ac=val;	
	}
	public void setCapacity(int cap) {//mutator
		capacity=cap;
	}
	public void diplayBusInfo() {
		System.out.println("bus no:"+ busno +"AC:"+ac+"Total capacity:"+capacity);
	}

}
