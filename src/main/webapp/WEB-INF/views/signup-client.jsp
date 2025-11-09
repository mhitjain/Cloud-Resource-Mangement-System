<!DOCTYPE html>
<html lang="en" xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Client Details</title>
    <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container">
        <h2 class="text-center mt-5">Client Details</h2>
        <form th:action="@{/signup-client}" th:object="${client}" method="post" class="mt-4">
            <div class="form-group">
                <label for="firstname">First Name</label>
                <input type="text" th:field="*{firstname}" id="firstname" class="form-control" placeholder="Enter first name" required="true"/>
            </div>
            <div class="form-group">
                <label for="lastname">Last Name</label>
                <input type="text" th:field="*{lastname}" id="lastname" class="form-control" placeholder="Enter last name" required="true"/>
            </div>
            <div class="form-group">
                <label for="email">Email</label>
                <input type="email" th:field="*{email}" id="email" class="form-control" placeholder="Enter email" required="true"/>
            </div>
            <div class="form-group">
                <label for="phoneNumber">Phone Number</label>
                <input type="text" th:field="*{phoneNumber}" id="phoneNumber" class="form-control" placeholder="Enter phone number"/>
            </div>
            <div class="form-group">
                <label for="companyName">Company Name</label>
                <input type="text" th:field="*{companyName}" id="companyName" class="form-control" placeholder="Enter company name"/>
            </div>
            <div class="form-group">
                <label for="street">Street</label>
                <input type="text" th:field="*{street}" id="street" class="form-control" placeholder="Enter street"/>
            </div>
            <div class="form-group">
                <label for="state">State</label>
                <select th:field="*{state}" id="state" class="form-control">
                    <option th:each="state : ${states}" th:value="${state.stateCode}" th:text="${state.stateCode}"></option>
                </select>
            </div>
            <div class="form-group">
                <label for="city">City</label>
                <input type="text" th:field="*{city}" id="city" class="form-control" placeholder="Enter city"/>
            </div>
            <div class="form-group">
                <label for="zipcode">Zip Code</label>
                <input type="text" th:field="*{zipcode}" id="zipcode" class="form-control" placeholder="Enter zip code"/>
            </div>
            <button type="submit" class="btn btn-primary btn-block">Submit</button>
        </form>
    </div>
</body>
</html>