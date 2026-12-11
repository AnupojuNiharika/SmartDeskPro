package com.smartdesk.servlet;
import com.smartdesk.util.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
@WebServlet("/technician")
public class TechnicianServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req,HttpServletResponse res)throws IOException{
  if(!Auth.requireRole(req,res,"TECHNICIAN","ADMIN"))return;
  var list=new java.util.ArrayList<java.util.Map<String,Object>>();
  try(Connection c=DB.getConnection();PreparedStatement p=c.prepareStatement(
   "SELECT t.id,t.ticket_number,t.title,t.priority,t.status,u.full_name owner_name FROM tickets t JOIN users u ON t.user_id=u.id WHERE t.assigned_to=? OR t.assigned_to IS NULL ORDER BY t.created_at DESC")){
   p.setInt(1,Auth.userId(req));try(ResultSet r=p.executeQuery()){while(r.next()){var m=new java.util.HashMap<String,Object>();for(String k:new String[]{"id","ticket_number","title","priority","status","owner_name"})m.put(k,r.getObject(k));list.add(m);}}
   req.setAttribute("tickets",list);req.getRequestDispatcher("/technician-dashboard.jsp").forward(req,res);
  }catch(Exception e){getServletContext().log("Technician dashboard failed",e);res.sendError(500);}
 }
}
