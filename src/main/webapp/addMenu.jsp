<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="jakarta.servlet.http.HttpSession" %>
<%
    // You might store restaurantID in session after login
    Integer restaurantID = (Integer) session.getAttribute("restaurantID");

    // fallback if passed as request param
    if (restaurantID == null && request.getParameter("restaurantID") != null) {
        restaurantID = Integer.parseInt(request.getParameter("restaurantID"));
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Menu Item</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-5">
    <h2 class="mb-4">Add New Menu Item</h2>

    <form action="addMenu" method="post" enctype="multipart/form-data" class="needs-validation" novalidate>
        <input type="hidden" name="restaurantID" value="<%= restaurantID != null ? restaurantID : "0" %>">

		
			
        <div class="mb-3">
            <label class="form-label">Item Name</label>
            <input type="text" name="itemName" class="form-control" required>
            <div class="invalid-feedback">Please enter item name.</div>
        </div>

        <div class="mb-3">
            <label class="form-label">Description</label>
            <textarea name="description" class="form-control" required></textarea>
            <div class="invalid-feedback">Please enter description.</div>
        </div>

        <div class="mb-3">
            <label class="form-label">Price</label>
            <input type="number" name="price" step="0.01" class="form-control" required>
            <div class="invalid-feedback">Please enter valid price.</div>
        </div>

        <div class="mb-3">
            <label class="form-label">Image</label>
            <input type="file" name="image" accept="image/*" class="form-control" required>
            <div class="invalid-feedback">Please select an image.</div>
        </div>

        <button type="submit" class="btn btn-success">Add Menu Item</button>
    </form>
</div>

<script>
    (() => {
      'use strict'
      const forms = document.querySelectorAll('.needs-validation')
      Array.from(forms).forEach(form => {
        form.addEventListener('submit', event => {
          if (!form.checkValidity()) {
            event.preventDefault()
            event.stopPropagation()
          }
          form.classList.add('was-validated')
        }, false)
      })
    })()
</script>
</body>
</html>
