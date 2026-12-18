<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Product Form</title></head>
<body>
    <h2>${empty product ? 'Add' : 'Edit'} Product</h2>

    <form action="${pageContext.request.contextPath}/products" method="post">
        <input type="hidden" name="id" value="${product.id}">

        Name: <input type="text" name="name" value="${product.name}" required><br><br>
        Price: <input type="number" step="0.01" name="price" value="${product.price}" required><br><br>
        Stock: <input type="number" name="stock" value="${product.stock}" required><br><br>

        <button type="submit">Save</button>
       <a href="${pageContext.request.contextPath}/products">Cancel</a>
    </form>
</body>
</html>