
package com.smartdesk.util;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

public final class Auth {

    private Auth() {
    }

    public static Integer userId(HttpServletRequest req) {
        HttpSession session = req.getSession(false);

        if (session == null) {
            return null;
        }

        Object id = session.getAttribute("userId");

        if (id instanceof Integer) {
            return (Integer) id;
        }

        return null;
    }

    public static String role(HttpServletRequest req) {
        HttpSession session = req.getSession(false);

        if (session == null) {
            return null;
        }

        Object role = session.getAttribute("role");

        return role == null ? null : role.toString();
    }

    public static boolean requireLogin(
            HttpServletRequest req,
            HttpServletResponse res
    ) throws IOException {

        if (userId(req) == null) {
            res.sendRedirect(req.getContextPath() + "/login.jsp");
            return false;
        }

        return true;
    }

    public static boolean requireRole(
            HttpServletRequest req,
            HttpServletResponse res,
            String... allowedRoles
    ) throws IOException {

        if (!requireLogin(req, res)) {
            return false;
        }

        String currentRole = role(req);

        if (currentRole != null) {
            for (String allowed : allowedRoles) {
                if (allowed.equalsIgnoreCase(currentRole)) {
                    return true;
                }
            }
        }

        res.sendError(
            HttpServletResponse.SC_FORBIDDEN,
            "You do not have permission to access this page."
        );

        return false;
    }
}
