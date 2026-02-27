<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Payment Failed</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #ffecd2, #fcb69f);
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
            color: #dc3545;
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
            background: #dc3545;
            border: none;
            border-radius: 0.5rem;
            text-decoration: none;
            transition: background 0.3s, transform 0.2s;
        }
        .btn:hover {
            background: #c82333;
            transform: translateY(-2px);
        }
    </style>
</head>
<body>
    <div class="card">
        <div class="icon">❌</div>
        <h2>Payment Failed</h2>
        <p>Oops! Something went wrong with your payment. Please try again.</p>
        <a href="payment.jsp" class="btn">Retry Payment</a>
    </div>
</body>
</html>
