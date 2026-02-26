<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<nav class="navbar navbar-expand-lg navbar-dark bg-dark shadow-sm">
    <div class="container">

        <!-- LOGO -->
        <a class="navbar-brand fw-bold" href="<c:url value='/'/>">
            ShoeStore
        </a>

        <!-- TOGGLER -->
        <button class="navbar-toggler" type="button"
                data-bs-toggle="collapse"
                data-bs-target="#mainNavbar">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="mainNavbar">

            <!-- LEFT -->
            <ul class="navbar-nav me-auto mb-2 mb-lg-0">

                <li class="nav-item">
                    <a class="nav-link ${controller == 'home' ? 'active' : ''}"
                       href="<c:url value='/'/>">
                        Home
                    </a>
                </li>

                <!-- CATEGORY -->
                <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle ${controller == 'product' ? 'active' : ''}"
                       href="#" role="button"
                       data-bs-toggle="dropdown">
                        Category
                    </a>
                    <ul class="dropdown-menu">
                        <c:forEach var="c" items="${categories}">
                            <li>
                                <a class="dropdown-item"
                                   href="<c:url value='/product/search.do'>
                                       <c:param name='categoryId' value='${c.id}'/>
                                   </c:url>">
                                    ${c.name}
                                </a>
                            </li>
                        </c:forEach>
                    </ul>
                </li>

                <li class="nav-item">
                    <a class="nav-link ${action == 'sale' ? 'active' : ''}"
                       href="<c:url value='/product/sale.do'/>">
                        Sale
                    </a>
                </li>

                <!-- ORDERS -->
                <c:if test="${account != null}">
                    <li class="nav-item">
                        <a class="nav-link"
                           href="<c:url value='/orders/index.do'/>">
                            Orders
                        </a>

                    </li>
                </c:if>

                <!-- ADMIN MENU -->
                <c:if test="${account != null && account.role == 'ADMIN'}">
                    <li class="nav-item">
                        <a class="nav-link text-warning fw-bold"
                           href="<c:url value='/admin/dashboard.do'/>">
                            Admin
                        </a>
                    </li>
                </c:if>

            </ul>

            <!-- SEARCH -->
            <form class="d-flex me-3"
                  action="<c:url value='/product/search.do'/>"
                  method="get">
                <input class="form-control form-control-sm me-2"
                       type="search"
                       name="keyword"
                       placeholder="Search..."
                       value="${param.keyword}">
                <button class="btn btn-outline-light btn-sm">
                    <i class="bi bi-search"></i>
                </button>
            </form>

            <!-- RIGHT -->
            <ul class="navbar-nav align-items-center">

                <!-- NOT LOGIN -->
                <c:if test="${account == null}">
                    <li class="nav-item me-2">
                        <a class="btn btn-outline-warning btn-sm rounded-pill px-3 fw-bold"
                           href="<c:url value='/account/register.do'/>">
                            Register
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link fw-bold"
                           href="#"
                           data-bs-toggle="modal"
                           data-bs-target="#loginModal">
                            Login
                        </a>
                    </li>
                </c:if>

                <!-- LOGGED IN -->
                <c:if test="${account != null}">
                    <li class="nav-item text-white me-2">
                        Hello, ${account.name}
                    </li>
                    <li class="nav-item">
                        <a class="nav-link"
                           href="<c:url value='/account/logout.do'/>">
                            Logout
                        </a>
                    </li>
                </c:if>

                <!-- CART -->
                <li class="nav-item ms-3">
                    <a class="nav-link position-relative"
                       href="<c:url value='/cart/index.do'/>">
                        <i class="bi bi-cart fs-5"></i>
                        <span class="badge bg-danger position-absolute
                              top-0 start-100 translate-middle">
                            <c:choose>
                                <c:when test="${cart == null}">
                                    0
                                </c:when>
                                <c:otherwise>
                                    <fmt:formatNumber value="${cart.total}" type="number"/>
                                </c:otherwise>
                            </c:choose>
                        </span>
                    </a>
                </li>

            </ul>
        </div>
    </div>
</nav>

<!-- ===== FLASH MESSAGES ===== -->
<div class="container mt-3">

    <!-- LOGIN MESSAGE -->
    <c:if test="${not empty sessionScope.alert}">
    <div class="alert alert-${sessionScope.alert.type} alert-dismissible fade show">
        <strong>${sessionScope.alert.title}</strong>
        ${sessionScope.alert.message}
        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
    </div>

    <%-- XÓA ALERT SAU KHI HIỂN THỊ --%>
    <c:remove var="alert" scope="session"/>
</c:if>


    <!-- ORDER MESSAGE -->
    <c:if test="${not empty sessionScope.orderMessage}">
        <div class="alert alert-warning alert-dismissible fade show" role="alert">
            ${sessionScope.orderMessage}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
        <c:remove var="orderMessage" scope="session"/>
    </c:if>

</div>
<script>
    // Tự động ẩn alert sau 3 giây
    setTimeout(function () {
        const alerts = document.querySelectorAll('.alert');
        alerts.forEach(function (alert) {
            // Bootstrap 5
            let bsAlert = new bootstrap.Alert(alert);
            bsAlert.close();
        });
    }, 3000);
</script>
