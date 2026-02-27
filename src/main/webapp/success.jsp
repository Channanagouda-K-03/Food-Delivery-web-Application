<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Payment Successful</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #d4fc79, #96e6a1);
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }
        .card {
            background: #fff;
            padding: 2rem 3rem;
            border-radius: 1rem;
            box-shadow: 0 8px 20px rgba(0,0,0,0.15);
            text-align: center;
            max-width: 400px;
        }
        .icon {
            font-size: 4rem;
            color: #28a745;
            margin-bottom: 1rem;
        }
        h2 {
            margin-bottom: 1rem;
            color: #333;
        }
        p {
            margin-bottom: 1.5rem;
            font-size: 1.1rem;
            color: #555;
        }
        .btn {
            display: inline-block;
            padding: 0.7rem 2rem;
            font-size: 1rem;
            color: #fff;
            background: #28a745;
            border: none;
            border-radius: 0.5rem;
            text-decoration: none;
            transition: background 0.3s, transform 0.2s;
        }
        .btn:hover {
            background: #218838;
            transform: translateY(-2px);
        }
    </style>
</head>
<body>
    <div class="card">
        <div class="icon">✅</div>
        <h2>Payment Successful!</h2>
        <p>Your payment has been processed and your order is confirmed.</p>
        <a href="Home.jsp" class="btn">Continue Shopping</a>
    </div>
</body>
</html>
