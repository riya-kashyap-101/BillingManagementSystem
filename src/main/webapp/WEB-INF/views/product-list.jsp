<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<jsp:include page="/WEB-INF/views/header.jsp"><jsp:param name="active" value="products"/></jsp:include>

<div class="page-head">
    <h1>Products</h1>
    <a class="btn" href="${ctx}/products?action=new">Add product</a>
</div>

<c:if test="${param.error == 'inuse'}">
    <div class="alert error">This product is used in an invoice, so it cannot be deleted.</div>
</c:if>

<c:choose>
    <c:when test="${empty products}">
        <p class="empty">No products yet. Add your first product.</p>
    </c:when>
    <c:otherwise>
        <div class="table-wrap">
            <table>
                <tr><th>ID</th><th>Name</th><th class="num">Price</th><th class="num">Stock</th><th>Actions</th></tr>
                <c:forEach var="p" items="${products}">
                    <tr>
                        <td>${p.id}</td>
                        <td><c:out value="${p.name}"/></td>
                        <td class="num">₹ <fmt:formatNumber value="${p.price}" minFractionDigits="2" maxFractionDigits="2"/></td>
                        <td class="num">${p.stock}</td>
                        <td>
                            <a href="${ctx}/products?action=edit&id=${p.id}">Edit</a> &nbsp;
                            <a class="link-danger" href="${ctx}/products?action=delete&id=${p.id}"
                               onclick="return confirm('Delete this product?')">Delete</a>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </div>
    </c:otherwise>
</c:choose>

<jsp:include page="/WEB-INF/views/footer.jsp"/>
