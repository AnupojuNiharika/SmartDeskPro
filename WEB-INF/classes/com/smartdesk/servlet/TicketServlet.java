package com.smartdesk.servlet;

import com.smartdesk.util.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/ticket")
public class TicketServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req,HttpServletResponse res)throws IOException {
  if(!Auth.requireLogin(req,res))return;
  int id;try{id=Integer.parseInt(req.getParameter("id"));}catch(Exception e){res.sendError(400);return;}
  try(Connection c=DB.getConnection();PreparedStatement p=c.prepareStatement(
    "SELECT t.*,u.full_name owner_name, a.full_name technician_name FROM tickets t JOIN users u ON t.user_id=u.id LEFT JOIN users a ON t.assigned_to=a.id WHERE t.id=?")){
   p.setInt(1,id);try(ResultSet r=p.executeQuery()){
    if(!r.next()){res.sendError(404);return;}
    int owner=r.getInt("user_id");
    if("USER".equals(Auth.role(req))&&owner!=Auth.userId(req)){res.sendError(403);return;}
    var t=new java.util.HashMap<String,Object>();
    for(String k:new String[]{"id","ticket_number","title","description","category","priority","status","created_at","owner_name","technician_name"})t.put(k,r.getObject(k));
    req.setAttribute("ticket",t);
   }
   req.setAttribute("history",rows(c,"SELECT h.*,u.full_name actor FROM ticket_history h JOIN users u ON h.changed_by=u.id WHERE h.ticket_id=? ORDER BY h.changed_at",id));
   req.setAttribute("comments",rows(c,"SELECT c.*,u.full_name actor FROM ticket_comments c JOIN users u ON c.user_id=u.id WHERE c.ticket_id=? ORDER BY c.created_at",id));
   req.getRequestDispatcher("/ticket.jsp").forward(req,res);
  }catch(Exception e){getServletContext().log("Ticket view failed",e);res.sendError(500);}
 }
 static java.util.List<java.util.Map<String,Object>> rows(Connection c,String sql,int id)throws SQLException{
  var a=new java.util.ArrayList<java.util.Map<String,Object>>();
  try(PreparedStatement p=c.prepareStatement(sql)){p.setInt(1,id);try(ResultSet r=p.executeQuery()){
   ResultSetMetaData md=r.getMetaData();while(r.next()){var m=new java.util.HashMap<String,Object>();for(int i=1;i<=md.getColumnCount();i++)m.put(md.getColumnLabel(i),r.getObject(i));a.add(m);}
  }}return a;
 }
}
