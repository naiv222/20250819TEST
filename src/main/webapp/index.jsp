<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <title>COM 페이지</title>
  <style>
    body {
      margin: 0;
      padding: 0;
      font-family: sans-serif;
      display: flex;
      flex-direction: column;
      min-height: 100vh;
    }

    .container {
      flex: 1;
      display: flex;
      flex-direction: column;
      justify-content: center;
      align-items: center;
      text-align: center;
      padding-bottom: 120px;
    }

    h1 {
      font-weight: bold;
      font-size: 48px;
      margin-bottom: 30px;
    }

    .buttons {
      display: flex;
      gap: 20px;
    }

    .buttons button {
      text-decoration: none;
      padding: 15px 30px;
      background-color: #007BFF;
      color: white;
      border-radius: 8px;
      font-size: 18px;
      transition: background-color 0.3s;
    }

    .buttons button:hover {
      background-color: #0056b3;
    }

    footer {
      background-color: #f1f1f1;
      padding: 20px;
      text-align: center;
    }
  </style>
</head>
<body>

  <div class="container">
    <h1>COM</h1>
    
    <div class="buttons">
      <button type="button" onclick="location.href='emp'">사원 관리</button>
      <button type="button" onclick="location.href='dept'">부서 관리</button>
    </div>
  </div>

  <footer>
    2570002 이주희
  </footer>

</body>
</html>
