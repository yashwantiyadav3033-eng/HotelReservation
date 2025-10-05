package in.sp.backend.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import in.sp.backend.Reservation;

public class ReservationDAO {
	private static final String url="jdbc:mysql://localhost:3306/hotel_db";
	private static final String User="root";
	private static final String Pass="root";
	
	//Get database connection with the help of Connection Interface
	public Connection getConnection() throws Exception
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection(url,User,Pass);
		return con;
	}
	//1.Add new Reservation
	public boolean addReservation(Reservation r)throws Exception
	{
		//res_id is auto increment so no need to add it manually.
		String sql="INSERT INTO RESERVATIONS(guest_name,room_number,contact_number) VALUES(?,?,?)";
		//if you don't want to close the resources manually then writing it inside the try block will automatically close the resources . 
		try(Connection con=getConnection();
				PreparedStatement ps=con.prepareStatement(sql);)
		{
			ps.setString(1, r.getGuestName());
			ps.setLong(2, r.getRoomNumber());
			ps.setString(3, r.getContactNumber());
			
			//If you don't insert a value for reservation_date,Mysql will automatically fill it with the current time 
			//If you do insert a value (like custom date),mysql will use that instead.
			//If you want the system to always use current time-don't insert it at all.
			int rows=ps.executeUpdate();
			return rows > 0;   // true if inserted successfully
		}
		
	}
	//Get reservation by id or get roomno
	public int getReservation(int resId)throws Exception
	{
		Reservation r=new Reservation();
		int room=0;
		String sql="Select room_number from reservations where res_id=?";
		try(Connection con=getConnection();
				PreparedStatement ps=con.prepareStatement(sql);)
		{
			ps.setInt(1, resId);
			try(ResultSet rs=ps.executeQuery();)
			{
				if(rs.next())
				{
					//reads from the current row of result set.
					//creates reservation obj that can then be returned to your servlet /jsp.
					room=rs.getInt("room_number");//(rs.getInt("room_number"))fetched from database
						
				}
			}
			
		}
		return room;
		
	}
	
	//needed for update reservation//checks if the id exists .
	public boolean reservationIdExists(int resId) throws Exception {
	    String sql = "SELECT 1 FROM reservations WHERE res_id=?";
	    try (Connection con = getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setInt(1, resId);
	        try (ResultSet rs = ps.executeQuery()) {
	            return rs.next(); // true if record exists with the given id
	        }
	    }
	}
	
	//Get reservation details by ID(Update reservation)
	public Reservation getReservationById(int resId) throws Exception
	{
		Reservation r = null;
		String sql = "SELECT * FROM reservations WHERE res_id=?";
		
		try(Connection con = getConnection();
			PreparedStatement ps = con.prepareStatement(sql);)
		{
			ps.setInt(1, resId);
			try(ResultSet rs = ps.executeQuery();)
			{
				if(rs.next())
				{
					r = new Reservation();
					r.setResid(rs.getInt("res_id"));
					r.setGuestName(rs.getString("guest_name"));
					r.setRoomNumber(rs.getInt("room_number"));
					r.setContactNumber(rs.getString("contact_number"));
					r.setReservationDate(rs.getString("reservation_date"));
				}
			}
		}
		return r;
	}

	//Update Reservation
	//Update reservation details
	public boolean updateReservation(Reservation r) throws Exception
	{
		String sql = "UPDATE reservations SET guest_name=?, room_number=?, contact_number=?, reservation_date=? WHERE res_id=?";
		
		try(Connection con = getConnection();
			PreparedStatement ps = con.prepareStatement(sql);)
		{
			ps.setString(1, r.getGuestName());
			ps.setInt(2, r.getRoomNumber());
			ps.setString(3, r.getContactNumber());
			ps.setString(4, r.getReservationDate());
			ps.setInt(5, r.getResid());
			
			int rows = ps.executeUpdate();
			return rows > 0;   // true if update successful
		}
	}

	

	
	public int deleteReservation(int resid)throws Exception
	{
		int res=0;
		String sql="delete from Reservations where res_id=?";
		
		try(Connection con=getConnection();
				PreparedStatement ps=con.prepareStatement(sql);)
		{
			ps.setInt(1, resid);
			res=ps.executeUpdate();
		}
		return res;
	}
	
	//Check Reservation exists by id
	public boolean reservationExists(int resId)throws Exception
	{
		//here 1 means it will only check the existence of the row
		String sql="select 1 from reservations where res_id=?";
		
		try(Connection con=getConnection();
				PreparedStatement ps=con.prepareStatement(sql);)
		{
			ps.setInt(1, resId);
			try(ResultSet rs=ps.executeQuery())
			{
				boolean result = rs.next();
				return result;  //First call to rs.next() moves it to the first row,if it exists
			}
		}
		
	}
	
	
}
