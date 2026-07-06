<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>

<head>

<title>Products</title>

</head>

<body>

<h2 align="center">Electronic Products</h2>

<table border="1" align="center">

<tr>

<th>ID</th>

<th>Brand</th>

<th>Name</th>

<th>Price</th>

<th>Stock</th>

</tr>

<c:forEach items="${products}" var="p">

<tr>

<td>${p.productId}</td>

<td>${p.brand}</td>

<td>${p.productName}</td>

<td>${p.productPrice}</td>

<td>${p.stock}</td>

</tr>

</c:forEach>

</table>

</body>

</html>