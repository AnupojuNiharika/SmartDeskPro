
<%@ page import="java.util.*" %>
<%@ include file="/WEB-INF/jspf/header.jspf" %>

<%
    Map<String, Object> ticket =
        (Map<String, Object>) request.getAttribute("ticket");

    List<Map<String, Object>> ticketHistory =
        (List<Map<String, Object>>) request.getAttribute("history");

    List<Map<String, Object>> ticketComments =
        (List<Map<String, Object>>) request.getAttribute("comments");

    if (ticketHistory == null) {
        ticketHistory = new ArrayList<>();
    }

    if (ticketComments == null) {
        ticketComments = new ArrayList<>();
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Ticket Details | SmartDeskPro</title>
<link rel="stylesheet"
      href="${pageContext.request.contextPath}/assets/style.css">
    <link rel="stylesheet" href="<%= ctx %>/assets/style.css">
</head>

<body>

<nav class="nav">
    <a class="brand" href="<%= ctx %>/dashboard">SmartDeskPro</a>
    <a href="<%= ctx %>/logout">Logout</a>
</nav>

<main class="container">

<% if (ticket == null) { %>

    <section class="card">
        <h2>Ticket not found</h2>
        <p class="muted">The requested ticket could not be found.</p>
        <a class="btn" href="<%= ctx %>/dashboard">Back to Dashboard</a>
    </section>

<% } else { %>

    <!-- TICKET DETAILS -->
    <section class="hero">

        <p class="pill">
            <%= ticket.get("ticket_number") %>
        </p>

        <h1>
            <%= ticket.get("title") %>
        </h1>

        <p class="muted">
            Status: <%= ticket.get("status") %>
            · Priority: <%= ticket.get("priority") %>
        </p>

        <p>
            <%= ticket.get("description") %>
        </p>

        <p class="muted">
            Submitted by: <%= ticket.get("owner_name") %>
            · Assigned to:
            <%= ticket.get("technician_name") == null
                ? "Not assigned"
                : ticket.get("technician_name") %>
        </p>

    </section>


    <!-- UPDATE TICKET -->
    <% if ("TECHNICIAN".equals(currentRole)
            || "ADMIN".equals(currentRole)) { %>

        <section class="card">

            <h2>Update Ticket</h2>

            <form method="post" action="<%= ctx %>/tickets/update">

                <input type="hidden"
                       name="ticketId"
                       value="<%= ticket.get("id") %>">

                <div class="field">
                    <label>New Status</label>

                    <select name="status" required>
                        <option value="ASSIGNED">ASSIGNED</option>
                        <option value="IN_PROGRESS">IN_PROGRESS</option>
                        <option value="RESOLVED">RESOLVED</option>
                        <option value="CLOSED">CLOSED</option>
                    </select>
                </div>

                <div class="field">
                    <label>Remarks</label>
                    <input type="text"
                           name="remarks"
                           placeholder="Enter update remarks">
                </div>

                <button type="submit" class="btn">
                    Save Update
                </button>

            </form>

        </section>

    <% } %>


    <!-- STATUS HISTORY -->
    <section class="card">

        <h2>Status History</h2>

        <div class="timeline">

            <% if (ticketHistory.isEmpty()) { %>

                <p class="muted">No status history available.</p>

            <% } else { %>

                <% for (Map<String, Object> historyItem : ticketHistory) { %>

                    <article>

                        <b>
                            <%= historyItem.get("new_status") %>
                        </b>

                        <p class="muted">
                            <%= historyItem.get("actor") %>
                            ·
                            <%= historyItem.get("changed_at") %>
                        </p>

                        <p>
                            <%= historyItem.get("remarks") == null
                                ? ""
                                : historyItem.get("remarks") %>
                        </p>

                    </article>

                <% } %>

            <% } %>

        </div>

    </section>


    <!-- COMMENTS -->
    <section class="card">

        <h2>Comments</h2>

        <% if (ticketComments.isEmpty()) { %>

            <p class="muted">No comments yet.</p>

        <% } else { %>

            <% for (Map<String, Object> commentItem : ticketComments) { %>

                <p>
                    <b><%= commentItem.get("actor") %></b>:
                    <%= commentItem.get("comment") %>

                    <small class="muted">
                        <%= commentItem.get("created_at") %>
                    </small>
                </p>

            <% } %>

        <% } %>


        <form method="post" action="<%= ctx %>/tickets/comment">

            <input type="hidden"
                   name="ticketId"
                   value="<%= ticket.get("id") %>">

            <div class="field">

                <textarea name="comment"
                          required
                          placeholder="Write a comment..."></textarea>

            </div>

            <button type="submit" class="btn">
                Add Comment
            </button>

        </form>

    </section>

<% } %>

</main>

</body>
</html>
