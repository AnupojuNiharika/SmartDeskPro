package com.smartdesk.servlet;

import com.smartdesk.util.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req,HttpServletResponse res)throws IOException {
  if(!Auth.requireLogin(req,res))return;
  String role=Auth.role(req);
  if("ADMIN".equals(role)){res.sendRedirect("admin");return;}
  if("TECHNICIAN".equals(role)){res.sendRedirect("technician");return;}
  req.setAttribute("tickets",loadTickets(Auth.userId(req),false));
  try {req.getRequestDispatcher("/user-dashboard.jsp").forward(req,res);}
  catch(Exception e){throw new IOException(e);}
 }
 static java.util.List<java.util.Map<String,Object>> loadTickets(Integer userId, boolean all) {
  var list=new java.util.ArrayList<java.util.Map<String,Object>>();
  String sql="SELECT t.*,u.full_name AS owner_name FROM tickets t JOIN users u ON t.user_id=u.id "+
      (all?" ORDER BY t.updated_at DESC":" WHERE t.user_id=? ORDER BY t.created_at DESC");
  try(Connection c=DB.getConnection();PreparedStatement p=c.prepareStatement(sql)){
   if(!all)p.setInt(1,userId);
   try(ResultSet r=p.executeQuery()){while(r.next()){
    var m=new java.util.HashMap<String,Object>();
    for(String k:new String[]{"id","ticket_number","title","priority","status","created_at","owner_name"})m.put(k,r.getObject(k));
    list.add(m);
   }}
  }catch(Exception e){e.printStackTrace();}
  return list;
 }
}
