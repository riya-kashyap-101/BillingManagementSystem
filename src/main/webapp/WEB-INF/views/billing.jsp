<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<jsp:include page="/WEB-INF/views/header.jsp"><jsp:param name="active" value="billing"/></jsp:include>

<h1>New bill</h1>

<c:if test="${not empty error}">
    <div class="alert error"><c:out value="${error}"/></div>
</c:if>

<c:if test="${empty customers or empty products}">
    <div class="alert error">Add at least one customer and one product before creating a bill.</div>
</c:if>

<form class="card" action="${ctx}/billing" method="post">

    <label for="customerId">Customer</label>
    <select id="customerId" name="customerId" required>
        <option value="">Select a customer</option>
        <c:forEach var="cu" items="${customers}">
            <option value="${cu.id}"><c:out value="${cu.name}"/> (<c:out value="${cu.phone}"/>)</option>
        </c:forEach>
    </select>

    <h3>Products</h3>
    <div class="table-wrap">
        <table id="items">
            <thead>
                <tr><th>Product</th><th class="num">Price</th><th style="width:110px;">Quantity</th><th class="num">Total</th><th></th></tr>
            </thead>
            <tbody>
                <tr>
                    <td>
                        <select name="productId" required>
                            <option value="" data-price="0" data-stock="">Select a product</option>
                            <c:forEach var="p" items="${products}">
                                <option value="${p.id}" data-price="${p.price}" data-stock="${p.stock}" ${p.stock == 0 ? 'disabled' : ''}>
                                    <c:out value="${p.name}"/> (Stock: ${p.stock})
                                </option>
                            </c:forEach>
                        </select>
                    </td>
                    <td class="num">₹ <span class="price">0.00</span></td>
                    <td><input type="number" class="qty" name="quantity" value="1" min="1" required></td>
                    <td class="num">₹ <span class="line">0.00</span></td>
                    <td><button type="button" class="link-danger" onclick="removeRow(this)">Remove</button></td>
                </tr>
            </tbody>
        </table>
    </div>
    <p><button type="button" class="btn btn-light" onclick="addRow()">Add another product</button></p>

    <div class="bill-grid">
        <div>
            <label for="discount">Discount (%)</label>
            <input type="number" id="discount" name="discount" value="0" min="0" max="100" step="0.01">

            <label for="gst">GST (%)</label>
            <input type="number" id="gst" name="gst" value="18" min="0" max="100" step="0.01">
        </div>
        <div class="summary">
            <div><span>Subtotal</span><span>₹ <span id="sumSubtotal">0.00</span></span></div>
            <div><span>Discount</span><span>- ₹ <span id="sumDiscount">0.00</span></span></div>
            <div><span>GST</span><span>₹ <span id="sumGst">0.00</span></span></div>
            <div class="grand"><span>Total</span><span>₹ <span id="sumTotal">0.00</span></span></div>
        </div>
    </div>

    <div class="form-actions">
        <button type="submit" class="btn">Generate invoice</button>
        <a href="${ctx}/dashboard">Cancel</a>
    </div>
</form>

<script src="${ctx}/js/billing.js"></script>

<jsp:include page="/WEB-INF/views/footer.jsp"/>
