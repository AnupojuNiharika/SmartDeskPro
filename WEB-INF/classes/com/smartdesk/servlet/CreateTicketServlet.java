package com.smartdesk.servlet;

import com.smartdesk.util.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.UUID;

@WebServlet("/tickets/create")
public class CreateTicketServlet extends HttpServlet {
 protected void doPost(HttpServletRequest req,HttpServletResponse res)throws IOException {
  if(!Auth.requireRole(req,res,"USER"))return;
  req.setCharacterEncoding("UTF-8");
  String title=req.getParameter("title"), desc=req.getParameter("description");
  String category=req.getParameter("category"), priority=req.getParameter("priority");
  if(title==null||title.isBlank()||desc==null||desc.isBlank()){res.sendRedirect(req.getContextPath()+"/create-ticket.jsp?error=Fill+all+required+fields");return;}
  String number="SDP-"+UUID.randomUUID().toString().substring(0,8).toUpperCase();
  try(Connection c=DB.getConnection()){
   c.setAutoCommit(false);
   try(PreparedStatement p=c.prepareStatement("INSERT INTO tickets(ticket_number,user_id,title,description,category,priority) VALUES(?,?,?,?,?,?)",Statement.RETURN_GENERATED_KEYS)){
    p.setString(1,number);p.setInt(2,Auth.userId(req));p.setString(3,title.trim());p.setString(4,desc.trim());
    p.setString(5,category);p.setString(6,(priority==null?"MEDIUM":priority));p.executeUpdate();
    try(ResultSet keys=p.getGeneratedKeys()){keys.next();int id=keys.getInt(1);
     try(PreparedStatement h=c.prepareStatement("INSERT INTO ticket_history(ticket_id,changed_by,old_status,new_status,remarks) VALUES(?,? ,NULL,'OPEN','Ticket created')")){
      h.setInt(1,id);h.setInt(2,Auth.userId(req));h.executeUpdate();
     }
    }
   }
   c.commit();res.sendRedirect(req.getContextPath()+"/dashboard?created="+number);
  }catch(Exception e){getServletContext().log("Ticket creation failed",e);res.sendRedirect(req.getContextPath()+"/create-ticket.jsp?error=Could+not+create+ticket");}
 }
}
