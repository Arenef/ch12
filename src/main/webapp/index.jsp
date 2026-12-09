<%--
  Created by IntelliJ IDEA.
  User: baokh
  Date: 12/9/2026
  Time: 6:58 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <meta charset="utf-8">
  <title>Murach's Java Servlets and JSP</title>
  <link rel="stylesheet" href="styles/main.css" type="text/css"/>
</head>
<body>

<c:if test="${sqlStatement == null}">
  <c:set var="sqlStatement" value='select * from "user"' />
</c:if>

<h1>The SQL Gateway</h1>
<p>Enter an SQL statement and click the Execute button.</p>

<p><b>SQL statement:</b></p>
<form action="<c:url value='/sqlGateway' />" method="post">
  <textarea name="sqlStatement" cols="60" rows="8"><c:out value="${sqlStatement}" /></textarea>
  <input type="submit" value="Execute">
</form>

<p><b>SQL result:</b></p>
${sqlResult}

</body>
</html>
