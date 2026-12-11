
<%@ include file="/WEB-INF/jspf/header.jspf" %>
<%@ page import="java.util.*" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>Admin Dashboard - SmartDeskPro</title>
<link rel="stylesheet"
      href="${pageContext.request.contextPath}/assets/style.css">
    <link rel="stylesheet" href="<%= ctx %>/assets/style.css">
</head>

<body>

    <nav class="nav">
        <a class="brand" href="<%= ctx %>/admin">
            SmartDeskPro - Admin
        </a>

        <a href="<%= ctx %>/logout">Logout</a>
    </nav>

    <main class="container">

        <section class="hero">
            <h1>Administration Dashboard</h1>
            <p class="muted">
                Monitor support tickets and manage user roles.
            </p>
        </section>

        <!-- ALL TICKETS -->

        <section class="card">

            <h2>All Tickets</h2>

            <div class="tablewrap">

                <table>
                    <thead>
                        <tr>
                            <th>Ticket Number</th>
                            <th>Title</th>
                            <th>Requester</th>
                            <th>Priority</th>
                            <th>Status</th>
                        </tr>
                    </thead>

                    <tbody>

                        <%
                            List<Map<String, Object>> tickets =
                                (List<Map<String, Object>>) request.getAttribute("tickets");

                            if (tickets != null && !tickets.isEmpty()) {
                                for (Map<String, Object> ticket : tickets) {
                        %>

                        <tr>
                            <td>
                                <a href="<%= ctx %>/ticket?id=<%= ticket.get("id") %>">
                                    <%= ticket.get("ticket_number") %>
                                </a>
                            </td>

                            <td><%= ticket.get("title") %></td>

                            <td><%= ticket.get("owner_name") %></td>

                            <td><%= ticket.get("priority") %></td>

                            <td><%= ticket.get("status") %></td>
                        </tr>

                        <%
                                }
                            } else {
                        %>

                        <tr>
                            <td colspan="5">No tickets available.</td>
                        </tr>

                        <% } %>

                    </tbody>
                </table>

            </div>

        </section>

        <!-- USER MANAGEMENT -->

        <section class="card">

            <h2>User Management</h2>

            <div class="tablewrap">

                <table>
                    <thead>
                        <tr>
                            <th>Name</th>
                            <th>Email</th>
                            <th>Current Role</th>
                            <th>Change Role</th>
                        </tr>
                    </thead>

                    <tbody>

                        <%
                            List<Map<String, Object>> users =
                                (List<Map<String, Object>>) request.getAttribute("users");

                            if (users != null && !users.isEmpty()) {
                                for (Map<String, Object> user : users) {
                        %>

                        <tr>

                            <td><%= user.get("full_name") %></td>

                            <td><%= user.get("email") %></td>

                            <td><%= user.get("role") %></td>

                            <td>

                                <form method="post" action="<%= ctx %>/admin/role">

                                    <input
                                        type="hidden"
                                        name="userId"
                                        value="<%= user.get("id") %>">

                                    <select name="role" required>

                                        <option value="USER"
                                            <%= "USER".equals(user.get("role")) ? "selected" : "" %>>
                                            USER
                                        </option>

                                        <option value="TECHNICIAN"
                                            <%= "TECHNICIAN".equals(user.get("role")) ? "selected" : "" %>>
                                            TECHNICIAN
                                        </option>

                                        <option value="ADMIN"
                                            <%= "ADMIN".equals(user.get("role")) ? "selected" : "" %>>
                                            ADMIN
                                        </option>

                                    </select>

                                    <button type="submit" class="btn">
                                        Update
                                    </button>

                                </form>

                            </td>

                        </tr>

                        <%
                                }
                            } else {
                        %>

                        <tr>
                            <td colspan="4">No users available.</td>
                        </tr>

                        <% } %>

                    </tbody>
                </table>

            </div>

        </section>

    </main>

</body>
</html>
