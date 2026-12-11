package com.smartdesk.servlet;
import com.smartdesk.util.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
@WebServlet("/admin/role")
public class RoleServlet extends HttpServlet {
 protected void doPost(HttpServletRequest req,HttpServletResponse res)throws IOException{
  if(!Auth.requireRole(req,res,"ADMIN"))return;
  try{int id=Integer.parseInt(req.getParameter("userId"));String role=req.getParameter("role");
   if(!java.util.Set.of("USER","TECHNICIAN","ADMIN").contains(role))throw new IllegalArgumentException();
   if(id==Auth.userId(req)&&!"ADMIN".equals(role)){res.sendError(400,"Cannot remove your own admin role while logged in.");return;}
   try(Connection c=DB.getConnection();PreparedStatement p=c.prepareStatement("UPDATE users SET role=? WHERE id=?")){p.setString(1,role);p.setInt(2,id);p.executeUpdate();}
   res.sendRedirect(req.getContextPath()+"/admin");
  }catch(Exception e){res.sendError(400);}
 }
}
