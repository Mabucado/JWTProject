<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Payment Page</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f6f9;
            text-align: center;
            margin-top: 60px;
        }

        .container {
            background: white;
            padding: 30px;
            width: 400px;
            margin: auto;
            border-radius: 8px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
        }

        input {
            width: 90%;
            padding: 10px;
            margin: 10px 0;
        }

        button {
            padding: 10px 20px;
            background-color: #2d89ef;
            color: white;
            border: none;
            cursor: pointer;
        }

        button:hover {
            background-color: #1b5fad;
        }
    </style>
</head>
<body>

<div class="container">
    <h2>Payment Page</h2>

    <!-- Logged-in user from JWT -->
    <p>Welcome, <strong>${username}</strong></p>

    <form action="/payment/process" method="post">
        <input type="number" name="amount" placeholder="Enter Amount" required />
        <br/>
        <input type="text" name="cardNumber" placeholder="Card Number" required />
        <br/>
        <button type="submit">Pay Now</button>
    </form>

    <br/>
    <form action="/dashboard" method="get">
        <button type="submit">Back to Dashboard</button>
    </form>
</div>

</body>
</html>