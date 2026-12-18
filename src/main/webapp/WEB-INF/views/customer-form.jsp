<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<jsp:include page="/WEB-INF/views/header.jsp"><jsp:param name="active" value="customers"/></jsp:include>

<h1>${customer.id > 0 ? 'Edit customer' : 'Add customer'}</h1>

<c:if test="${not empty error}">
    <div class="alert error">${error}</div>
</c:if>

<form class="card form-card" action="${ctx}/customers" method="post">
    <input type="hidden" name="id" value="${customer.id > 0 ? customer.id : ''}">

    <label for="name">Name</label>
    <input type="text" id="name" name="name" value="<c:out value='${customer.name}'/>" required>

    <label for="phone">Phone (10 digits)</label>
    <input type="tel" id="phone" name="phone" value="<c:out value='${customer.phone}'/>"
           inputmode="numeric" maxlength="10" pattern="[6-9][0-9]{9}"
           title="Enter a 10-digit mobile number starting with 6, 7, 8 or 9"
           oninput="this.value = this.value.replace(/[^0-9]/g, '')" required>

    <label for="email">Email</label>
    <input type="email" id="email" name="email" value="<c:out value='${customer.email}'/>">

    <label for="address">Address</label>
    <input type="text" id="address" name="address" value="<c:out value='${customer.address}'/>">

    <div class="form-actions">
        <button type="submit" class="btn">Save customer</button>
        <a href="${ctx}/customers">Cancel</a>
    </div>
</form>

<jsp:include page="/WEB-INF/views/footer.jsp"/>