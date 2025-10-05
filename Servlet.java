package in.sp.backend.Servlet;
import java.io.IOException;

import in.sp.backend.*;
import in.sp.backend.dao.*;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/reservation")

public class Servlet extends HttpServlet{
	ReservationDAO dao=new ReservationDAO();
	Reservation r=new Reservation();
	
	protected void doPost(HttpServletRequest req,HttpServletResponse res)throws IOException,ServletException
	{
		String action=req.getParameter("action");
		try
		{    
			if("new".equals(action))
			{
				r.setGuestName(req.getParameter("guestName"));
				r.setRoomNumber(Integer.parseInt(req.getParameter("roomNumber")));
				r.setContactNumber(req.getParameter("contactNumber"));
				//r.setReservationDate(req.getParameter("reservationDate"));
				dao.addReservation(r);
				res.sendRedirect("Success.jsp");//on performing action on this page. 
			}
			
			
			else if("delete".equals(action))
			{
				int resId=Integer.parseInt(req.getParameter("resId"));
				int re=dao.deleteReservation(resId);
				if(re>0)
				{
					res.sendRedirect("Success.jsp");
				}
				else
				{
					res.sendRedirect("Error.jsp");
				}
				
			}
			else if("check".equals(action)) ///if you wamt to display name on check.jsp you cannot aceess the name directly on servlet from db...fro that you need to create another method getname in reservationdao and then explicitely call that metho in servlet.
			{
				int resId=Integer.parseInt(req.getParameter("resId"));//if we want to take from jsp then getparameter ...
				//If we want to give to jsp then setAttribute in servlet and getAttribute in jsp.
				boolean exists=dao.reservationExists(resId);
				if(exists==true)
				{
					req.setAttribute("ResId",resId);
					RequestDispatcher rd=req.getRequestDispatcher("Check.jsp");
					rd.forward(req, res);
				}
				else
				{
					res.sendRedirect("Error.jsp");
		        }
				
				
			}
			else if("getRoom".equals(action))
			{
				int resId=Integer.parseInt(req.getParameter("resId"));
				int room = dao.getReservation(resId);
			    
				if (room != -1) {
			        req.setAttribute("roomNumber", room);
			        req.getRequestDispatcher("Room.jsp").forward(req, res);
			    } else {
			        res.sendRedirect("Error.jsp");
			    }
    				
			}
			else if ("fetch".equals(action)) {
		        
		            int resId = Integer.parseInt(req.getParameter("resId"));

		            if (dao.reservationIdExists(resId)) {
		                Reservation r = dao.getReservationById(resId);
		                req.setAttribute("reservation", r);
		                RequestDispatcher rd = req.getRequestDispatcher("UpdateReservation.jsp");
		                rd.forward(req, res);
		            } else {
		                req.setAttribute("errorMessage", "Reservation ID " + resId + " not found!");
		                RequestDispatcher rd = req.getRequestDispatcher("Update.jsp");
		                rd.forward(req, res);
		            }
			}
			else if("update".equals(action))
			{
				        int resId = Integer.parseInt(req.getParameter("resId"));
				        String guestName = req.getParameter("guestName");
				        int roomNumber = Integer.parseInt(req.getParameter("roomNumber"));
				        String contactNumber = req.getParameter("contactNumber");
				        String reservationDate = req.getParameter("reservationDate");

				        Reservation r = new Reservation();
				        r.setResid(resId);
				        r.setGuestName(guestName);
				        r.setRoomNumber(roomNumber);
				        r.setContactNumber(contactNumber);
				        r.setReservationDate(reservationDate);

				        dao.updateReservation(r);

				        res.sendRedirect("Success.jsp");
				 } 
			
		     
		  
		}
		catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			res.sendRedirect("Error.jsp?msg=" + e.getMessage());
		}
		
		
	}

}
