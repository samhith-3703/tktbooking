<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>

<head>
    <meta charset="UTF-8" />
    <title>User Home | Movie Booking</title>

    <style>

        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #f3f4f6;
        }

        /* MAIN LAYOUT */
        .layout {
            display: grid;
            grid-template-columns: 220px auto;
            height: 100vh;
        }

        /* SIDEBAR */
        .sidebar {
            background: #111827;
            padding: 20px;
            color: #fff;
        }

        .sidebar h2 {
            font-size: 20px;
            margin-bottom: 20px;
        }

        .sidebar a {
            display: block;
            margin: 10px 0;
            color: #d1d5db;
            text-decoration: none;
            font-size: 15px;
        }

        .sidebar a:hover {
            color: #fff;
        }

        /* MAIN CONTENT */
        .content {
            padding: 20px 30px;
            overflow-y: auto;
        }

        /* HEADER BAR */
        .header {
            background: #ffffff;
            padding: 15px 20px;
            border-radius: 8px;
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 25px;
        }

        .header h1 {
            font-size: 22px;
            color: #111827;
        }

        .header form input {
            padding: 8px 12px;
            border-radius: 5px;
            border: 1px solid #9ca3af;
            width: 200px;
        }

        .header form button {
            padding: 8px 14px;
            background: #2563eb;
            border: none;
            border-radius: 5px;
            color: white;
            cursor: pointer;
        }

        /* MOVIE GRID */
        .movies {
            display: grid;
            grid-template-columns: repeat(4, 1fr);
            gap: 22px;
        }

        .movie-card {
            background: #fff;
            border-radius: 12px;
            box-shadow: 0 2px 5px rgba(0, 0, 0, 0.15);
            overflow: hidden;
            transition: 0.2s;
        }

        .movie-card:hover {
            transform: scale(1.05);
        }

        .movie-card img {
            width: 100%;
            height: 240px;
            object-fit: cover;
        }

        .movie-info {
            padding: 16px;
            text-align: center;
        }

        .movie-info h3 {
            font-size: 17px;
            font-weight: bold;
            color: #111827;
        }

        .movie-info p {
            font-size: 14px;
            color: #6b7280;
            margin-top: 6px;
        }

        .movie-info button {
            margin-top: 12px;
            padding: 8px 14px;
            background: #111827;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
        }

        .movie-info button:hover {
            background: #2563eb;
        }

    </style>
</head>

<body>

<div class="layout">

    <!-- SIDEBAR -->
    <div class="sidebar">
        <h2>Movie Booking</h2>
        <a href="/userHome">Home</a>
        <a href="/search">Search Users</a>
        <a href="#">Movies</a>
        <a href="#">Shows</a>
        <a href="#">Logout</a>
    </div>

    <!-- MAIN CONTENT -->
    <div class="content">

        <!-- HEADER BAR -->
        <div class="header">
            <h1>Welcome!</h1>

            <form action="/search" method="get">
                <input type="text" name="name" placeholder="Search users..." />
                <button type="submit">Search</button>
            </form>
        </div>

        <h2 style="margin-bottom: 20px;">Now Showing</h2>

        <!-- MOVIES LIST -->
        <div class="movies">
            <c:forEach var="movie" items="${movies}">
                <div class="movie-card">

                    <img src="${movie.posterUrl}" alt="${movie.title}">

                    <div class="movie-info">
                        <h3>${movie.title}</h3>
                        <p>${movie.description}</p>

                        <button>Book Tickets</button>
                    </div>

                </div>
            </c:forEach>
        </div>

    </div>

</div>

</body>
</html>
