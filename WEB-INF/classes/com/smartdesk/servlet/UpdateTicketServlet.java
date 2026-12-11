package com.smartdesk.servlet;
import com.smartdesk.util.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
@WebServlet("/tickets/update")
public class UpdateTicketServlet extends HttpServlet {
 protected void doPost(HttpServletRequest req,HttpServletResponse res)throws IOException{
  if(!Auth.requireRole(req,res,"TECHNICIAN","ADMIN"))return;
  try{int id=Integer.parseInt(req.getParameter("ticketId"));String status=req.getParameter("status");String remarks=req.getParameter("remarks");
   if(!java.util.Set.of("ASSIGNED","IN_PROGRESS","RESOLVED","CLOSED","OPEN").contains(status))throw new IllegalArgumentException();
   try(Connection c=DB.getConnection()){
    c.setAutoCommit(false);String old;
    try(PreparedStatement q=c.prepareStatement("SELECT status FROM tickets WHERE id=? FOR UPDATE")){q.setInt(1,id);try(ResultSet r=q.executeQuery()){if(!r.next())throw new SQLException("Ticket not found");old=r.getString(1);}}
    try(PreparedStatement p=c.prepareStatement("UPDATE tickets SET status=?,assigned_to=CASE WHEN assigned_to IS NULL THEN ? ELSE assigned_to END WHERE id=?")){p.setString(1,status);p.setInt(2,Auth.userId(req));p.setInt(3,id);p.executeUpdate();}
    try(PreparedStatement h=c.prepareStatement("INSERT INTO ticket_history(ticket_id,changed_by,old_status,new_status,remarks) VALUES(?,?,?,?,?)")){h.setInt(1,id);h.setInt(2,Auth.userId(req));h.setString(3,old);h.setString(4,status);h.setString(5,remarks);h.executeUpdate();}
    c.commit();
   }res.sendRedirect(req.getContextPath()+"/ticket?id="+id);
  }catch(Exception e){getServletContext().log("Ticket update failed",e);res.sendError(400,"Unable to update ticket");}
 }
}
