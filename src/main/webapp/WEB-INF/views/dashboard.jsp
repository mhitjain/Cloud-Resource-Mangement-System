<!DOCTYPE html>
<html lang="en" xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Client Dashboard</title>
    <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container">
        <h2 class="text-center mt-5">Client Dashboard</h2>
        <div class="card mt-4">
            <div class="card-header">
                Welcome, <span th:text="${user.username}"></span>
            </div>
            <div class="card-body">
                <h5 class="card-title">Client Information</h5>
                <p class="card-text"><strong>First Name:</strong> <span th:text="${user.client.firstname}"></span></p>
                <p class="card-text"><strong>Last Name:</strong> <span th:text="${user.client.lastname}"></span></p>
                <p class="card-text"><strong>Email:</strong> <span th:text="${user.client.email}"></span></p>
                <p class="card-text"><strong>Company Name:</strong> <span th:text="${user.client.companyName}"></span></p>
                <p class="card-text"><strong>State:</strong> <span th:text="${user.client.stateCode}"></span></p>
                <p class="card-text"><strong>City:</strong> <span th:text="${user.client.city}"></span></p>
                <p class="card-text"><strong>Zip Code:</strong> <span th:text="${user.client.zipcode}"></span></p>
                <a th:href="@{/logout}" class="btn btn-primary">Logout</a>
            </div>
        </div>
    </div>

    <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.5.2/dist/umd/popper.min.js"></script>
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/js/bootstrap.min.js"></script>
</body>
</html>