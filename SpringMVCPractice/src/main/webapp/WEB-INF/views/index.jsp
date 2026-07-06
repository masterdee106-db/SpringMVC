<%@ page language="java"
         contentType="text/html; charset=ISO-8859-1"
         pageEncoding="ISO-8859-1"
         import="java.util.List"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Home Page</title>
</head>
<body>

<h1>This is home page</h1>
<h1>Called by Home Controller</h1>
<h1>URL /home</h1>

<%
String name = (String) request.getAttribute("Name");
Integer age = (Integer) request.getAttribute("Age");
List<String> banks = (List<String>) request.getAttribute("bank");
%>

<h1>Name is <%= name %></h1>
<h1>Age is <%= age %></h1>

<h2>Banks:</h2>
<ul>
<%
for (String bank : banks) {
%>
    <li><%= bank %></li>
<%
}
%>
</ul>

</body>
</html>