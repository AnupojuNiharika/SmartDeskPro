
<%@ include file="/WEB-INF/jspf/header.jspf" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Create Ticket - SmartDeskPro</title>
<link rel="stylesheet"
      href="${pageContext.request.contextPath}/assets/style.css">
    <link rel="stylesheet" href="<%= ctx %>/assets/style.css">
</head>

<body>

    <nav class="nav">
        <a class="brand" href="<%= ctx %>/dashboard">
            SmartDeskPro
        </a>

        <a href="<%= ctx %>/dashboard">Back to Dashboard</a>
    </nav>

    <main class="container">

        <section class="card form">

            <h1>New Support Ticket</h1>
            <p class="muted">
                Describe your issue. Our support team will help you.
            </p>

            <% if (request.getParameter("error") != null) { %>
                <p class="error">
                    <%= request.getParameter("error") %>
                </p>
            <% } %>

            <form method="post" action="<%= ctx %>/tickets/create">

                <div class="field">
                    <label for="title">Ticket Title</label>
                    <input
                        type="text"
                        id="title"
                        name="title"
                        maxlength="200"
                        placeholder="Enter a short title"
                        required>
                </div>

                <div class="field">
                    <label for="category">Category</label>

                    <select id="category" name="category" required>
                        <option value="Hardware">Hardware</option>
                        <option value="Software">Software</option>
                        <option value="Network">Network</option>
                        <option value="Account access">Account access</option>
                        <option value="Other">Other</option>
                    </select>
                </div>

                <div class="field">
                    <label for="priority">Priority</label>

                    <select id="priority" name="priority" required>
                        <option value="LOW">Low</option>
                        <option value="MEDIUM" selected>Medium</option>
                        <option value="HIGH">High</option>
                        <option value="CRITICAL">Critical</option>
                    </select>
                </div>

                <div class="field">
                    <label for="description">Describe the Issue</label>

                    <textarea
                        id="description"
                        name="description"
                        rows="6"
                        placeholder="Explain your problem..."
                        required></textarea>
                </div>

                <button type="submit" class="btn">
                    Submit Ticket
                </button>

            </form>

        </section>

    </main>

</body>
</html>
