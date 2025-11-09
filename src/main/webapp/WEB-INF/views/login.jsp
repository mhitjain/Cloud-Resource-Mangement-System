<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login</title>
    <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container">
        <h2 class="text-center mt-5">Login</h2>
        <form:form action="/login" method="post" modelAttribute="user" class="mt-4">
            <div class="form-group">
                <label for="username">Username</label>
                <form:input path="username" id="username" class="form-control" placeholder="Enter username" required="true"/>
            </div>
            <div class="form-group">
                <label for="password">Password</label>
                <form:input path="password" id="password" class="form-control" type="password" placeholder="Enter password" required="true"/>
            </div>
            <button type="submit" class="btn btn-primary btn-block">Login</button>
        </form:form>
    </div>

    <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.5.2/dist/umd/popper.min.js"></script>
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/js/bootstrap.min.js"></script>
</body>
</html>