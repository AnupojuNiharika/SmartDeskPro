package com.smartdesk.servlet;
import com.smartdesk.util.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
@WebServlet("/tickets/comment")
public class CommentServlet extends HttpServlet {
 protected void doPost(HttpServletRequest req,HttpServletResponse res)throws IOException{
  if(!Auth.requireLogin(req,res))return;
  try{int id=Integer.parseInt(req.getParameter("ticketId"));String comment=req.getParameter("comment");
   try(Connection c=DB.getConnection()){
    if("USER".equals(Auth.role(req))){try(PreparedStatement q=c.prepareStatement("SELECT id FROM tickets WHERE id=? AND user_id=?")){q.setInt(1,id);q.setInt(2,Auth.userId(req));try(ResultSet r=q.executeQuery()){if(!r.next()){res.sendError(403);return;}}}}
    try(PreparedStatement p=c.prepareStatement("INSERT INTO ticket_comments(ticket_id,user_id,comment) VALUES(?,?,?)")){p.setInt(1,id);p.setInt(2,Auth.userId(req));p.setString(3,comment);p.executeUpdate();}
   }res.sendRedirect(req.getContextPath()+"/ticket?id="+id);
  }catch(Exception e){res.sendError(400);}
 }
}
