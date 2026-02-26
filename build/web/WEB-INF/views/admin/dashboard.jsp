<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<div class="container-fluid">

    <!-- TITLE -->
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h3 class="fw-bold"> Admin Dashboard</h3>

        <!-- QUICK BUTTON -->
        <a href="<c:url value='/admin/product/index.do'/>"
           class="btn btn-warning fw-bold">
            <i class="bi bi-box-seam"></i> Quản lý sản phẩm
        </a>
    </div>

    <!-- STAT CARDS -->
    <div class="row g-4 mb-4">

        <!-- TOTAL PRODUCTS -->
        <div class="col-md-3">
            <div class="card shadow-sm border-0">
                <div class="card-body">
                    <div class="d-flex justify-content-between">
                        <div>
                            <h6 class="text-muted">Tổng sản phẩm</h6>
                            <h3 class="fw-bold">${totalProducts}</h3>
                        </div>
                        <i class="bi bi-box fs-1 text-warning"></i>
                    </div>
                </div>
            </div>
        </div>

        <!-- TOTAL ORDERS -->
        <div class="col-md-3">
            <div class="card shadow-sm border-0">
                <div class="card-body">
                    <div class="d-flex justify-content-between">
                        <div>
                            <h6 class="text-muted">Tổng đơn hàng</h6>
                            <h3 class="fw-bold">${totalOrders}</h3>
                        </div>
                        <i class="bi bi-receipt fs-1 text-primary"></i>
                    </div>
                </div>
            </div>
        </div>

        <!-- REVENUE -->
        <div class="col-md-3">
            <div class="card shadow-sm border-0">
                <div class="card-body">
                    <div class="d-flex justify-content-between">
                        <div>
                            <h6 class="text-muted">Doanh thu</h6>
                            <h4 class="fw-bold text-success">
                                <fmt:formatNumber value="${revenue}" type="currency"/>
                            </h4>
                        </div>
                        <i class="bi bi-cash-coin fs-1 text-success"></i>
                    </div>
                </div>
            </div>
        </div>

        <!-- EMPTY CARD (DỰ PHÒNG) -->
        <div class="col-md-3">
            <div class="card shadow-sm border-0 bg-light">
                <div class="card-body text-center text-muted">
                    <i class="bi bi-bar-chart fs-1"></i>
                    <p class="mb-0">Thống kê khác</p>
                </div>
            </div>
        </div>
    </div>

    <!-- LATEST ORDERS -->
    <div class="card shadow-sm border-0">
        <div class="card-header bg-white fw-bold">
             Đơn hàng mới nhất
        </div>

        <div class="table-responsive">
            <table class="table align-middle mb-0">
                <thead class="table-light">
                    <tr>
                        <th>ID</th>
                        <th>Khách hàng</th>
                        <th>Ngày</th>
                        <th>Trạng thái</th>
                        <th class="text-end">Tổng tiền</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="o" items="${latestOrders}">
                        <tr>
                            <td>#${o.id}</td>
                            <td>${o.customerName}</td>

                            <td>
                                <fmt:formatDate value="${o.date}" pattern="dd/MM/yyyy"/>
                            </td>
                            <td>
                                <span class="badge bg-warning text-dark">
                                    ${o.status}
                                </span>
                            </td>
                            <td class="text-end fw-bold">
                                <fmt:formatNumber value="${o.totalAmount}" type="currency"/>
                            </td>
                        </tr>
                    </c:forEach>

                    <c:if test="${empty latestOrders}">
                        <tr>
                            <td colspan="5" class="text-center text-muted">
                                Chưa có đơn hàng
                            </td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>

</div>
