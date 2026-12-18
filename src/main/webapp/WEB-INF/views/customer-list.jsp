<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<jsp:include page="/WEB-INF/views/header.jsp"><jsp:param name="active" value="customers"/></jsp:include>

<div class="page-head">
    <h1>Customers</h1>
    <a class="btn" href="${ctx}/customers?action=new">Add customer</a>
</div>

<c:if test="${param.error == 'inuse'}">
    <div class="alert error">This customer has invoices, so they cannot be deleted.</div>
</c:if>

<c:choose>
    <c:when test="${empty customers}">
        <p class="empty">No customers yet. Add your first customer.</p>
    </c:when>
    <c:otherwise>
        <div class="table-wrap">
            <table>
                <tr><th>ID</th><th>Name</th><th>Phone</th><th>Email</th><th>Address</th><th>Actions</th></tr>
                <c:forEach var="cu" items="${customers}">
                    <tr>
                        <td>${cu.id}</td>
                        <td><c:out value="${cu.name}"/></td>
                        <td><c:out value="${cu.phone}"/></td>
                        <td><c:out value="${cu.email}"/></td>
                        <td><c:out value="${cu.address}"/></td>
                        <td>
                            <a href="${ctx}/customers?action=edit&id=${cu.id}">Edit</a> &nbsp;
                            <a class="link-danger" href="${ctx}/customers?action=delete&id=${cu.id}"
                               onclick="return confirm('Delete this customer?')">Delete</a>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </div>
    </c:otherwise>
</c:choose>

<jsp:include page="/WEB-INF/views/footer.jsp"/>
