<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Offer</title>
    <link rel="stylesheet" href="resadmin.css" />
</head>
<body>
<div class="container">
    <h1>Create New Offer</h1>
    <form action="addOffer" method="post">
        <label>Offer Title:</label><br>
        <input type="text" name="title" required /><br><br>

        <label>Description:</label><br>
        <textarea name="description" rows="3" required></textarea><br><br>

        <label>Discount Percentage:</label><br>
        <input type="number" name="discount" min="1" max="90" required /><br><br>

        <label>Valid Until (YYYY-MM-DD):</label><br>
        <input type="date" name="validUntil" required /><br><br>

        <button type="submit" class="btn">Create Offer</button>
    </form>
</div>
</body>
</html>
