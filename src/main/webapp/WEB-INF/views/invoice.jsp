<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<jsp:include page="/WEB-INF/views/header.jsp"><jsp:param name="active" value="billing"/></jsp:include>

<div class="card">
    <div class="invoice-head">
        <div>
            <h2>INVOICE</h2>
            <p>Billing Management System</p>
        </div>
        <div class="invoice-meta">
            <p><strong>Invoice no:</strong> #${invoice.id}</p>
            <p><strong>Date:</strong> <fmt:formatDate value="${invoice.invoiceDate}" pattern="dd MMM yyyy, hh:mm a"/></p>
        </div>
    </div>

    <div class="bill-to">
        <strong>Bill to</strong><br>
        <c:out value="${invoice.customerName}"/><br>
        <c:out value="${invoice.customerPhone}"/><br>
        <c:out value="${invoice.customerAddress}"/>
    </div>

    <div class="table-wrap">
        <table>
            <tr><th>#</th><th>Product</th><th class="num">Price</th><th class="num">Qty</th><th class="num">Total</th></tr>
            <c:forEach var="it" items="${invoice.items}" varStatus="st">
                <tr>
                    <td>${st.count}</td>
                    <td><c:out value="${it.productName}"/></td>
                    <td class="num">₹ <fmt:formatNumber value="${it.price}" minFractionDigits="2" maxFractionDigits="2"/></td>
                    <td class="num">${it.quantity}</td>
                    <td class="num">₹ <fmt:formatNumber value="${it.lineTotal}" minFractionDigits="2" maxFractionDigits="2"/></td>
                </tr>
            </c:forEach>
        </table>
    </div>

    <div class="invoice-totals">
        <div><span>Subtotal</span><span>₹ <fmt:formatNumber value="${invoice.subtotal}" minFractionDigits="2" maxFractionDigits="2"/></span></div>
        <div><span>Discount</span><span>- ₹ <fmt:formatNumber value="${invoice.discount}" minFractionDigits="2" maxFractionDigits="2"/></span></div>
        <div><span>GST</span><span>₹ <fmt:formatNumber value="${invoice.gst}" minFractionDigits="2" maxFractionDigits="2"/></span></div>
        <div class="grand"><span>Total</span><span>₹ <fmt:formatNumber value="${invoice.totalAmount}" minFractionDigits="2" maxFractionDigits="2"/></span></div>
    </div>

    <p class="thanks">Thank you for your business.</p>
</div>

<div class="no-print form-actions">
    <button type="button" class="btn" onclick="window.print()">Print invoice</button>
    <a class="btn btn-light" href="${ctx}/billing">New bill</a>
    <a href="${ctx}/dashboard">Back to dashboard</a>
</div>

<jsp:include page="/WEB-INF/views/footer.jsp"/>
