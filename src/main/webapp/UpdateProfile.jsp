<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Update Profile</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #f8f9fa, #e8f0fe);
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
        }
        .profile-container {
            background: #fff;
            padding: 2rem;
            border-radius: 1rem;
            box-shadow: 0 8px 20px rgba(0,0,0,0.1);
            max-width: 450px;
            width: 90%;
        }
        h2 {
            text-align: center;
            margin-bottom: 1.5rem;
            color: #333;
        }
        label {
            display: block;
            margin-top: 1rem;
            margin-bottom: 0.5rem;
            font-weight: bold;
            color: #555;
        }
        input[type="text"],
        input[type="email"],
        input[type="tel"] {
            width: 100%;
            padding: 0.8rem;
            border: 1px solid #ccc;
            border-radius: 0.5rem;
            outline: none;
            transition: border-color 0.3s, box-shadow 0.3s;
        }
        input[type="text"]:focus,
        input[type="email"]:focus,
        input[type="tel"]:focus {
            border-color: #007bff;
            box-shadow: 0 0 0 4px rgba(0,123,255,0.1);
        }
        .btn {
            display: inline-block;
            width: 100%;
            margin-top: 1.5rem;
            padding: 0.9rem;
            font-size: 1rem;
            background: #007bff;
            color: #fff;
            border: none;
            border-radius: 0.5rem;
            cursor: pointer;
            transition: background 0.3s, transform 0.2s;
        }
        .btn:hover {
            background: #0056b3;
            transform: translateY(-2px);
        }
        .btn:active {
            background: #004494;
            transform: translateY(1px);
        }
        .small-btn {
            background: #28a745;
            margin-top: 0.5rem;
        }
        .small-btn:hover {
            background: #218838;
        }
    </style>
</head>
<body>
    <div class="profile-container">
        <h2>Update Your Profile</h2>
        <form action="UpdateProfileServlet" method="post">
            <label for="name">Name</label>
            <input type="text" id="name" name="name" required>

            <label for="email">Email</label>
            <input type="email" id="email" name="email" required>

            <label for="phone">Phone</label>
            <input type="tel" id="phone" name="phone" required>

            <label for="address">Address</label>
            <input type="text" id="address" name="address">

            <label for="location">Location (Lat,Lng or City)</label>
            <input type="text" id="location" name="location" readonly>

            <button type="button" class="btn small-btn" onclick="setLocation()">📍 Set Location from Map</button>

            <button type="submit" class="btn">Update Profile</button>
        </form>
    </div>

    <script>
        function setLocation() {
            if (navigator.geolocation) {
                navigator.geolocation.getCurrentPosition(function(position) {
                    var coords = position.coords.latitude + "," + position.coords.longitude;
                    document.getElementById("location").value = coords;
                    alert("Location set to: " + coords);
                }, function(error) {
                    alert("Error fetching location.");
                });
            } else {
                alert("Geolocation not supported.");
            }
        }
    </script>
</body>
</html>
