
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Home - Food Delivery</title>
      <style>
        .search-container {
            text-align: center;
        }
        .search-container h1 {
            margin-bottom: 20px;
            font-size: 2.5rem;
            color: #333;
        }
        .search-box {
            display: flex;
            justify-content: center;
            gap: 10px;
        }
        .search-box input[type="search"] {
            width: 350px;
            padding: 12px 20px;
            border: 2px solid #fc8019; /* Swiggy orange */
            border-radius: 30px;
            outline: none;
            font-size: 1rem;
            transition: 0.3s;
        }
        .search-box input[type="search"]:focus {
            box-shadow: 0 0 8px #fc8019;
        }
        .search-box button {
            background: #fc8019; /* Swiggy orange */
            color: white;
            border: none;
            border-radius: 30px;
            padding: 12px 25px;
            font-size: 1rem;
            cursor: pointer;
            transition: background 0.3s;
        }
        .search-box button:hover {
            background: #e6730f; /* darker on hover */
        }
    </style>
    <link rel="stylesheet" href="Home.css">
</head>
<body>

<!-- ================== HEADER / NAVBAR =================== -->
<header>
    <div class="logo">FoodieExpress</div>
    <nav>
        <ul>
            <li><a href="Home.jsp">Home</a></li>
            <li><a href="offers">Offers</a></li>
            <li><a href="Restaurants">Restaurants</a></li>
            <li><a href="Cart.jsp">Cart</a></li>
            <li class="dropdown">
                <a href="#">Profile ▼</a>
                <div class="dropdown-content">
                    <a href="UpdateProfile.jsp">Update</a>
                    <a href="myOrders">My Orders</a>
                    <a href="FavoritesServlet">My Favorites</a>
                    <a href="logout">Logout</a>
                </div>
            </li>
        </ul>
    </nav>
</header>

<!-- ================== MAIN SECTION =================== -->
<main>
    <section class="hero">
        <h1>Delicious food delivered to your door</h1>
        <p>Discover top restaurants, exclusive offers, and quick delivery.</p>
        <a href="Restaurants" class="btn">Order Now</a>
    </section>

	<section>
	<div class="search-container">
    	<h1>Find your favorite food</h1>
    	<form class="search-box" action="searchMenu" method="get">
        	<input type="search" name="searchText" placeholder="Search for restaurants or dishes">
        	<button type="submit">Search</button>
    	</form>
	</div></section><br>

    <section class="grid">
        <a href="Restaurants"><div class="card">
            <img src="RestImages/pexels-pixabay-460537.jpg" alt="Restaurant">
            <h3>Top Restaurants</h3>
            <p>Explore the best restaurants in your area.</p>
        </div></a>
        <a href="trendingMenus"><div class="card">
            <img src="NewImage/pexels-marvin-ozz-1297854-2474661.jpg" alt="Menus">
            <h3>Trending Menus</h3>
            <p>Try out new cuisines and chef specials.</p>
        </div></a>
        <a href="offers"><div class="card">
            <img src="Images/pexels-kampus-5920638.jpg" alt="Offers">
            <h3>Exciting Offers</h3>
            <p>Save more on your favorite meals.</p>
        </div></a>
        <a href="topPicks"><div class="card">
            <img src="Images/pexels-enginakyurt-2347311.jpg" alt="Top Picks">
            <h3>Top Picks</h3>
            <p>Handpicked dishes you’ll love.</p>
        </div></a>
    </section>
</main>

<!-- ================== FOOTER =================== -->

<footer>
    <div class="footer-container">
        <div>
            <h4>FoodieExpress</h4>
            <p>Delivering happiness since 2025.</p>
        </div>
        <div>
            <h4>Contact</h4>
            <p>Email: support@foodieexpress.com</p>
            <p>Phone: +91 98765 43210</p>
        </div>
        <div>
            <h4>Company</h4>
            <p>About Us</p>
            <p>Careers</p>
            <p>Privacy Policy</p>
        </div>
    </div>
</footer>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
