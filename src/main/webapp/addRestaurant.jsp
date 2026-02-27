<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Restaurant</title>
    <link rel="stylesheet" href="resadmin.css">
</head>
<body>
<div class="container">
    <h1>Add New Restaurant</h1>
    <form action="addRestaurant" method="post">
    
        <label>Restaurant Name:</label><br>
        <input type="text" name="name" required /><br><br>

        <label>Address:</label><br>
        <input type="text" name="address" required /><br><br>

        <label>Contact:</label><br>
        <input type="text" name="contact" required /><br><br>
        
        <label>Cuisine Type:</label><br>
        <input type="text" name="cuisineType" required /><br><br>
        
        <label>Active or Not:</label><br>
        <input type="text" name="isActive" placeholder="Active/NotActive" required /><br><br>
		
        <button type="submit" class="btn">Add Restaurant</button>
    </form>
</div>
</body>
</html>
