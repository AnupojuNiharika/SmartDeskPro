
package com.smartdesk.servlet;

import com.smartdesk.util.DB;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.mindrot.jbcrypt.BCrypt;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest req,
            HttpServletResponse res
    ) throws IOException {

        req.setCharacterEncoding("UTF-8");

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        String sql = "SELECT id, full_name, email, password_hash, role "
                   + "FROM users WHERE email = ?";

        try (
            Connection con = DB.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(
                1,
                email == null ? "" : email.trim().toLowerCase()
            );

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()
                        && password != null
                        && BCrypt.checkpw(
                            password,
                            rs.getString("password_hash")
                        )) {

                    // Invalidate the previous session
                    HttpSession oldSession = req.getSession(false);

                    if (oldSession != null) {
                        oldSession.invalidate();
                    }

                    // Create a new session
                    HttpSession session = req.getSession(true);

                    session.setAttribute("userId", rs.getInt("id"));

                    session.setAttribute(
                        "userName",
                        rs.getString("full_name")
                    );

                    session.setAttribute(
                        "userEmail",
                        rs.getString("email")
                    );

                    // Store role under both names for compatibility
                    String userRole = rs.getString("role");

                    session.setAttribute("role", userRole);
                    session.setAttribute("userRole", userRole);

                    session.setMaxInactiveInterval(30 * 60);

                    res.sendRedirect(
                        req.getContextPath() + "/dashboard"
                    );

                    return;
                }
            }

            res.sendRedirect(
                req.getContextPath()
                + "/login.jsp?error=Invalid+email+or+password"
            );

        } catch (Exception e) {

            getServletContext().log("Login failed", e);

            res.sendRedirect(
                req.getContextPath()
                + "/login.jsp?error=Login+failed.+Check+database+and+driver"
            );
        }
    }
}

