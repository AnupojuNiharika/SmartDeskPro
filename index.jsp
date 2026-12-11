
<%@ include file="/WEB-INF/jspf/header.jspf" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
<link rel="stylesheet"
      href="${pageContext.request.contextPath}/assets/style.css">
    <title>SmartDeskPro - Smart IT Helpdesk</title>

    <link rel="stylesheet" href="<%= ctx %>/assets/style.css">
</head>

<body>

    <!-- NAVIGATION BAR -->

    <nav class="nav">

        <a class="brand" href="<%= ctx %>/">
            SmartDeskPro
        </a>

        <div class="navlinks">

            <a href="<%= ctx %>/login.jsp">
                Login
            </a>

            <a class="btn" href="<%= ctx %>/register.jsp">
                Get Started
            </a>

        </div>

    </nav>

    <!-- MAIN CONTENT -->

    <main class="container">

        <section class="hero">

            <p class="pill">
                SMART IT HELPDESK
            </p>

            <h1>
                Support Requests, Organised.
            </h1>

            <p class="muted">
                Create incidents, follow every status update
                and collaborate with your IT support team
                in one place.
            </p>

            <a class="btn" href="<%= ctx %>/register.jsp">
                Create an Account
            </a>

        </section>

        <!-- FEATURES -->

        <div class="grid">

            <section class="card">

                <h3>Raise a Ticket</h3>

                <p class="muted">
                    Submit technical issues with category
                    and priority.
                </p>

            </section>

            <section class="card">

                <h3>Track Progress</h3>

                <p class="muted">
                    See assignment, status history
                    and support comments.
                </p>

            </section>

            <section class="card">

                <h3>Team Workspace</h3>

                <p class="muted">
                    Technicians and administrators manage
                    requests from dedicated dashboards.
                </p>

            </section>

        </div>

    </main>

    <!-- FOOTER -->

    <footer class="footer">
        SmartDeskPro | Advanced Java Project
    </footer>

</body>
</html>
