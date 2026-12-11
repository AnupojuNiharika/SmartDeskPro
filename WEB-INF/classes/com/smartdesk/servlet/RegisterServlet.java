package com.smartdesk.servlet;

import com.smartdesk.util.DB;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import org.mindrot.jbcrypt.BCrypt;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        req.setCharacterEncoding("UTF-8");
        String name=req.getParameter("fullName"), email=req.getParameter("email"), password=req.getParameter("password");
        if (name==null || email==null || password==null || name.isBlank() || email.isBlank() || password.length()<8) {
            res.sendRedirect("register.jsp?error=Please+enter+all+fields+and+use+8%2B+character+password"); return;
        }
        String hash=BCrypt.hashpw(password, BCrypt.gensalt(12));
        try (Connection c=DB.getConnection();
             PreparedStatement ps=c.prepareStatement("INSERT INTO users(full_name,email,password_hash,role) VALUES(?,?,?,'USER')")) {
            ps.setString(1,name.trim()); ps.setString(2,email.trim().toLowerCase()); ps.setString(3,hash);
            ps.executeUpdate(); res.sendRedirect("login.jsp?registered=1");
        } catch (SQLIntegrityConstraintViolationException e) {
            res.sendRedirect("register.jsp?error=That+email+is+already+registered");
        } catch (Exception e) {
            getServletContext().log("Registration failed",e);
            res.sendRedirect("register.jsp?error=Registration+failed.+Check+database+configuration");
        }
    }
}
