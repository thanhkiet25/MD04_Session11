<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="Form" uri="http://www.springframework.org/tags/form" %>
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
    <title>Welcom to home </title>

</head>
<body>
<form:form action="/register" method="post" modelAttribute="userRegister" enctype="multipart/form-data" >
   <form:input path="userName" placeholder="UserName"/>
    <form:errors path="userName" cssClass="error"/>
    <form:input path="email" placeholder="Email"/>
    <form:errors path="email" cssClass="error"/>
    <form:input path="passWord" placeholder="PassWord"/>
    <form:errors path="passWord" cssClass="error"/>
    <label for="avatar" >Avatar</label>
    <form:input path="avatar" type="file"/>
    <Form:errors path="avatar" cssClass="error"/>
    <button type="submit">Register</button>
</form:form>
</body>
</html>
