<%@ page language="java"
         contentType="text/html; charset=ISO-8859-1"
         pageEncoding="ISO-8859-1"
         import="java.time.LocalDateTime"
         %>
<%@page isELIgnored="false" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

    <!DOCTYPE html>
    <html>
    <head>
    <meta charset="ISO-8859-1">
    <title>Help Page</title>
    </head>
    <body>

<h1>This is help page</h1>
<h1>Called by help Controller</h1>
<h1>URL /help</h1>

<%
String name=(String) request.getAttribute("name");
String phoneNo=(String) request.getAttribute("phoneNo");
LocalDateTime time=(LocalDateTime) request.getAttribute("time");
%>

<h1> Hello My Name is: <%=name%></h1>
<h1> My Contact Number is: <%=phoneNo%></h1>
<h1>Date and Time is: <%=time.toString() %></h1>

<c:forEach var="item" items="${m }">
<%--<h1>${item}</h1>--%>
<c:out value="item"></c:out>
</c:forEach>
</body>
</html>