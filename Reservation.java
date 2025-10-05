package in.sp.backend;


//Bean for getters and setters.
public class Reservation {
	private int res_id;
	private String guest_name;
	private int room_number;
	private String contact_number;
	private String reservation_date;
	
	//default constructor
	public Reservation()
	{
		
	}
	public Reservation(int res_id, String guest_name,int room_number,String contact_number,String reservation_date)
	{
		this.res_id=res_id;
		this.guest_name=guest_name;
		this.room_number=room_number;
		this.contact_number=contact_number;
		this.reservation_date=reservation_date;
	}
	
	//Getters and Setters.
	
	public int getResid()
	{
		return res_id;
	}
	public void setResid(int res_id)
	{
		this.res_id=res_id;
	}
	public String getGuestName()
	{
		return guest_name;
	}
	public void setGuestName(String guest_name)
	{
		this.guest_name=guest_name;
		
	}
	public int getRoomNumber()
	{
		return room_number;
	}
	public void setRoomNumber(int room_number)
	{
		this.room_number=room_number;
	}
	public String getContactNumber()
	{
		return contact_number;
	}
	public void setContactNumber(String contact_number) {
		this.contact_number=contact_number;
	}
	public String getReservationDate() 
	{
		
	    return reservation_date;
	}

	public void setReservationDate(String reservation_date)
	{
		this.reservation_date=reservation_date;
	}
	
	

}
