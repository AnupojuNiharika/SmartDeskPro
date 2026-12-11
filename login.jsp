
<%@ include file="/WEB-INF/jspf/header.jspf" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>Login - SmartDeskPro</title>

    <link rel="stylesheet" href="<%= ctx %>/assets/style.css">
</head>

<body>

    <!-- NAVIGATION -->

    <nav class="nav">

        <a class="brand" href="<%= ctx %>/">
            SmartDeskPro
        </a>

        <a href="<%= ctx %>/register.jsp">
            Create Account
        </a>

    </nav>

    <!-- LOGIN FORM -->

    <main class="container">

        <section class="card form">

            <h1>Welcome Back!</h1>

            <p class="muted">
                Sign in to continue to your helpdesk.
            </p>

            <% if (request.getParameter("error") != null) { %>

                <p class="error">
                    <%= request.getParameter("error") %>
                </p>

            <% } %>


            <% if (request.getParameter("registered") != null) { %>

                <p class="success">
                    Account created successfully. Please sign in.
                </p>

            <% } %>

<form action="${pageContext.request.contextPath}/login" method="post">
            <form method="post" action="<%= ctx %>/login">

                <div class="field">

                    <label for="email">Email Address</label>

                    <input
                        type="email"
                        id="email"
                        name="email"
                        placeholder="Enter your email"
                        required>

                </div>


                <div class="field">

                    <label for="password">Password</label>

                    <input
                        type="password"
                        id="password"
                        name="password"
                        placeholder="Enter your password"
                        required>

                </div>


                <button type="submit" class="btn">
                    Login
                </button>

            </form>


            <p class="muted">
                New here?

                <a href="<%= ctx %>/register.jsp">
                    Register Now
                </a>
            </p>

        </section>

    </main>

</body>
</html>
