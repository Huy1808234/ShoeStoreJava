<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<!-- HEADER -->
<jsp:include page="/WEB-INF/views/admin/header.jsp"/>

<!-- SIDEBAR -->
<jsp:include page="/WEB-INF/views/admin/sidebar.jsp"/>

<div class="container mt-4">
    <h3>Order Management</h3>

    <table class="table table-bordered table-hover align-middle">
        <thead class="table-dark">
            <tr>
                <th>ID</th>
                <th>Date</th>
                <th>Total</th>
                <th>Status</th>
                <th style="width:120px">Action</th>
            </tr>
        </thead>

        <tbody>
            <c:forEach var="o" items="${orders}">
                <tr>
                    <td>${o.id}</td>

                    <td>
                        <fmt:formatDate value="${o.date}" pattern="dd/MM/yyyy"/>
                    </td>

                    <td>
                        <fmt:formatNumber value="${o.totalAmount}" type="currency"/>
                    </td>

                    <td>
                        <form method="post"
                              action="${pageContext.request.contextPath}/admin/orders">
                            <input type="hidden" name="orderId" value="${o.id}"/>

                            <select name="status" class="form-select form-select-sm">
                                <option value="NEW" ${o.status == 'NEW' ? 'selected' : ''}>Mới</option>
                                <option value="SHIPPING" ${o.status == 'SHIPPING' ? 'selected' : ''}>Đang vận chuyển</option>
                                <option value="PAID" ${o.status == 'PAID' ? 'selected' : ''}>Đã thanh toán</option>
                            </select>
                    </td>

                    <td>
                            <button type="submit" class="btn btn-sm btn-primary">
                                Update
                            </button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>

<!-- FOOTER -->
<jsp:include page="/WEB-INF/views/admin/footer.jsp"/>
