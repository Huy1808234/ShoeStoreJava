<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>My Orders</title>

        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">

        <style>
            .order-card {
                transition: all 0.3s ease;
                border: none;
            }
            .order-card:hover {
                transform: translateY(-2px);
                box-shadow: 0 .5rem 1rem rgba(0,0,0,.15)!important;
            }
            .table th {
                font-weight: 600;
                color: #555;
            }
        </style>
    </head>

    <body class="bg-light">

        <div class="container py-5">
            <div class="row justify-content-center">
                <div class="col-lg-10">

                    <h2 class="mb-4 text-primary fw-bold border-bottom pb-2">
                        <i class="fas fa-shopping-bag me-2"></i> Đơn hàng của tôi
                    </h2>

                    <c:if test="${empty orders}">
                        <div class="alert alert-info text-center">
                            Bạn chưa có đơn hàng nào.
                        </div>
                    </c:if>

                    <c:forEach var="o" items="${orders}">
                        <div class="card order-card shadow-sm mb-4 rounded-3">

                            <!-- HEADER -->
                            <div class="card-header bg-white py-3 d-flex justify-content-between align-items-center">
                                <div>
                                    <span class="fw-bold text-dark">Order #${o.id}</span>
                                    <span class="text-muted small ms-2">
                                        <i class="far fa-clock"></i>
                                        <fmt:formatDate value="${o.date}" pattern="dd/MM/yyyy"/>
                                    </span>
                                </div>

                                <c:choose>
                                    <c:when test="${o.status == 'PAID'}">
                                        <span class="badge bg-success rounded-pill px-3 py-2">
                                            <i class="fas fa-check-circle me-1"></i> Đã thanh toán
                                        </span>
                                    </c:when>

                                    <c:when test="${o.status == 'PENDING'}">
                                        <span class="badge bg-warning text-dark rounded-pill px-3 py-2">
                                            <i class="fas fa-hourglass-half me-1"></i> Chờ thanh toán
                                        </span>
                                    </c:when>

                                    <c:otherwise>
                                        <span class="badge bg-danger rounded-pill px-3 py-2">
                                            <i class="fas fa-times-circle me-1"></i> Thất bại
                                        </span>
                                    </c:otherwise>
                                </c:choose>
                            </div>

                            <!-- BODY -->
                            <div class="card-body p-0">
                                <div class="table-responsive">
                                    <table class="table table-hover align-middle mb-0">
                                        <thead class="table-light">
                                            <tr>
                                                <th class="ps-4">Sản phẩm</th>
                                                <th class="text-center" style="width:100px">SL</th>
                                                <th class="text-end pe-4" style="width:150px">Đơn giá</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <c:forEach var="d" items="${o.details}">
                                                <tr>
                                                    <td class="ps-4">${d.productName}</td>
                                                    <td class="text-center">x${d.quantity}</td>
                                                    <td class="text-end pe-4 fw-bold text-primary">
                                                        <fmt:formatNumber value="${d.price}" type="currency"/>
                                                    </td>
                                                </tr>
                                            </c:forEach>
                                        </tbody>
                                    </table>
                                </div>
                            </div>

                            <!-- FOOTER -->
                            <div class="card-footer bg-white border-top-0 d-flex justify-content-end py-3">

                                <!-- CHỈ CHO THANH TOÁN KHI CHƯA PAID -->
                                <c:if test="${o.status != 'PAID'}">
                                    <a href="${pageContext.request.contextPath}/checkout.do?orderId=${o.id}"
   class="btn btn-success fw-bold">
    <i class="fas fa-wallet me-2"></i> Thanh toán MoMo
</a>

                                </c:if>


                                <c:if test="${o.status == 'PAID'}">
                                    <button class="btn btn-secondary" disabled>
                                        Đã hoàn tất
                                    </button>
                                </c:if>

                            </div>
                        </div>
                    </c:forEach>

                </div>
            </div>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

    </body>
</html>
