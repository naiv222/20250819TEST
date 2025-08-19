<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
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
      padding-bottom: 500px;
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

    .buttons a {
      text-decoration: none;
      padding: 15px 30px;
      background-color: #007BFF;
      color: white;
      border-radius: 8px;
      font-size: 18px;
      transition: background-color 0.3s;
    }

    .buttons a:hover {
      background-color: #0056b3;
    }
    
    table, th, td {
	border: 1px solid #ccc;
	border-collapse: collapse;
	}
	
	th, td {
	padding: 10px 20px;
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
    <table>
    <th>
    <td>이름</td><td>직종</td><td>사수 사번</td><td>계약일</td><td>급여</td><td>추가 급여</td><td>부서 번호</td>
    </th>
	<c:forEach var="dto" items="${list}">
	<tr>
		<td><a href="update?empno=${dto.empno}">${dto.empno}</a></td>
		<td>${dto.ename}</td>
		<td>${dto.job}</td>
		<td>${dto.mgr}</td>
		<td>${dto.hiredate}</td>
		<td>${dto.sal}</td>
		<td>${dto.comm}</td>
		<td>${dto.deptno}</td>
		<td><input type="button" value="삭제" onclick="location.href='delete?empno=${dto.empno}'"></td>
	</tr>
	</c:forEach>
	</table>
	
	<br/>
	
	<table>
	<form action="insert" method="post">
		<input type="hidden" name="isUpdate" value="${isUpdate}" />
		<tr><td>empno</td><td><input type="text" name="empno" value="${dto.empno}" /></td></tr>
		<tr><td>ename</td><td><input type="text" name="ename" value="${dto.ename}" /></td></tr>
		<tr><td>job</td><td><input type="text" name="job" value="${dto.job}" /></td></tr>
		<tr><td>mgr</td><td><input type="text" name="mgr" value="${dto.mgr}" /></td></tr>
		<tr><td>hiredate</td><td><input type="text" name="hiredate" value="${dto.hiredate}" /></td></tr>
		<tr><td>sal</td><td><input type="text" name="sal" value="${dto.sal}" /></td></tr>
		<tr><td>comm</td><td><input type="text" name="comm" value="${dto.comm}" /></td></tr>
		<tr><td>deptno</td><td><input type="text" name="deptno" value="${dto.deptno}" /></td></tr>
		<tr><td>입력/수정</td><td><input type="submit" /></td></tr>
		</form>
	</table>
  </div>

  <footer>
    2570002 이주희
  </footer>

</body>
</html>
