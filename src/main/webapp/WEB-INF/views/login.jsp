<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%--
  Created by IntelliJ IDEA.
  User: thanh
  Date: 2025/09/03
  Time: 18:30
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h2>login</h2>
<c:if test="${not empty message}">
    <script>
        alert(${message})
    </script>
</c:if>
<form:form action="/login" modelAttribute="userLogin" method="post">
    <form:input path="userName" placeholder="Username"/>
    <form:errors path="userName" cssClass="error"/>

    <form:input path="passWord" type="password" placeholder="Password"/>
    <form:errors path="passWord" cssClass="error"/>

    <button type="submit">Login</button>
</form:form>
</body>
</html>
