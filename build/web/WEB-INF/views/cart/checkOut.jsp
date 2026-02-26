<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<h3>Checkout</h3>

<p>Mã đơn: <b>ORDER_${order.id}</b></p>
<p>Tổng tiền: <b>${order.totalAmount}</b></p>

<form action="<c:url value='/momo/create.do'/>" method="post">
    <!-- 👇 GỬI SANG MOMO DẠNG STRING -->
    <input type="hidden" name="orderId" value="ORDER_${order.id}">
    <input type="hidden" name="amount" value="${order.totalAmount}">
    <button class="btn btn-danger btn-lg">
        Thanh toán bằng MoMo
    </button>
</form>
