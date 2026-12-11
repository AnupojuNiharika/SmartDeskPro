
<%@ include file="/WEB-INF/jspf/header.jspf" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
<link rel="stylesheet"
      href="${pageContext.request.contextPath}/assets/style.css">
    <title>Register - SmartDeskPro</title>

    <link rel="stylesheet" href="<%= ctx %>/assets/style.css">
</head>

<body>

    <!-- NAVIGATION -->

    <nav class="nav">

        <a class="brand" href="<%= ctx %>/">
            SmartDeskPro
        </a>

        <a href="<%= ctx %>/login.jsp">
            Login
        </a>

    </nav>

    <!-- REGISTRATION FORM -->

    <main class="container">

        <section class="card form">

            <h1>Create Your Account</h1>

            <p class="muted">
                Register to access SmartDeskPro support services.
            </p>

            <% if (request.getParameter("error") != null) { %>

                <p class="error">
                    <%= request.getParameter("error") %>
                </p>

            <% } %>

            <form method="post" action="<%= ctx %>/register">

                <div class="field">

                    <label for="fullName">Full Name</label>

                    <input
                        type="text"
                        id="fullName"
                        name="fullName"
                        maxlength="100"
                        placeholder="Enter your full name"
                        required>

                </div>

                <div class="field">

                    <label for="email">Email Address</label>

                    <input
                        type="email"
                        id="email"
                        name="email"
                        maxlength="150"
                        placeholder="Enter your email"
                        required>

                </div>

                <div class="field">

                    <label for="password">
                        Password (Minimum 8 characters)
                    </label>

                    <input
                        type="password"
                        id="password"
                        name="password"
                        minlength="8"
                        placeholder="Create a password"
                        required>

                </div>

                <button type="submit" class="btn">
                    Create Account
                </button>

            </form>

            <p class="muted">
                Already have an account?

                <a href="<%= ctx %>/login.jsp">
                    Login Here
                </a>
            </p>

        </section>

    </main>

</body>
</html>
