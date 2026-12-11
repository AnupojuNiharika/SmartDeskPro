package com.smartdesk.servlet;
import com.smartdesk.util.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req,HttpServletResponse res)throws IOException{
  if(!Auth.requireRole(req,res,"ADMIN"))return;
  req.setAttribute("tickets",DashboardServlet.loadTickets(null,true));
  var users=new java.util.ArrayList<java.util.Map<String,Object>>();
  try(Connection c=DB.getConnection();PreparedStatement p=c.prepareStatement("SELECT id,full_name,email,role,created_at FROM users ORDER BY created_at DESC");ResultSet r=p.executeQuery()){
   while(r.next()){var m=new java.util.HashMap<String,Object>();for(String k:new String[]{"id","full_name","email","role","created_at"})m.put(k,r.getObject(k));users.add(m);}
  }catch(Exception e){getServletContext().log("Admin user list failed",e);}
  req.setAttribute("users",users);
  try{req.getRequestDispatcher("/admin-dashboard.jsp").forward(req,res);}catch(Exception e){throw new IOException(e);}
 }
}
