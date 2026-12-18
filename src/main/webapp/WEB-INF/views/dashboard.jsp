<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<jsp:include page="/WEB-INF/views/header.jsp"><jsp:param name="active" value="dashboard"/></jsp:include>

<div class="page-head">
    <h1>Dashboard</h1>
    <a class="btn" href="${ctx}/billing">New Bill</a>
</div>

<div class="stats">
    <div class="stat"><span>Products</span><strong><fmt:formatNumber value="${stats.products}" maxFractionDigits="0"/></strong></div>
    <div class="stat"><span>Customers</span><strong><fmt:formatNumber value="${stats.customers}" maxFractionDigits="0"/></strong></div>
    <div class="stat"><span>Invoices</span><strong><fmt:formatNumber value="${stats.invoices}" maxFractionDigits="0"/></strong></div>
    <div class="stat"><span>Total sales</span><strong>₹ <fmt:formatNumber value="${stats.sales}" minFractionDigits="2" maxFractionDigits="2"/></strong></div>
</div>

<h2>Recent invoices</h2>
<c:choose>
    <c:when test="${empty recentInvoices}">
        <p class="empty">No invoices yet. Create your first bill with New Bill.</p>
    </c:when>
    <c:otherwise>
        <div class="table-wrap">
            <table>
                <tr><th>Invoice</th><th>Customer</th><th>Date</th><th class="num">Total</th><th></th></tr>
                <c:forEach var="inv" items="${recentInvoices}">
                    <tr>
                        <td>#${inv.id}</td>
                        <td><c:out value="${inv.customerName}"/></td>
                        <td><fmt:formatDate value="${inv.invoiceDate}" pattern="dd MMM yyyy, hh:mm a"/></td>
                        <td class="num">₹ <fmt:formatNumber value="${inv.totalAmount}" minFractionDigits="2" maxFractionDigits="2"/></td>
                        <td><a href="${ctx}/invoice?id=${inv.id}">View</a></td>
                    </tr>
                </c:forEach>
            </table>
        </div>
    </c:otherwise>
</c:choose>

<jsp:include page="/WEB-INF/views/footer.jsp"/>
