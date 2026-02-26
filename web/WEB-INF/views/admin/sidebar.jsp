<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div class="bg-dark text-light vh-100 p-3">

    <h5 class="text-warning mb-4">
        <i class="bi bi-speedometer2"></i> Admin Panel
    </h5>

    <ul class="nav flex-column gap-2">

        <!-- DASHBOARD -->
        <li class="nav-item">
            <a href="<c:url value='/admin/dashboard.do'/>"
               class="nav-link text-white ${action == 'dashboard' ? 'fw-bold text-warning' : ''}">
                <i class="bi bi-speedometer2 me-2"></i>
                Dashboard
            </a>

        </li>

        <!-- PRODUCTS -->
        <li class="nav-item">
            <a href="<c:url value='/admin/product/index.do'/>"
               class="nav-link text-white ${action.startsWith('product') ? 'fw-bold text-warning' : ''}">
                <i class="bi bi-box-seam me-2"></i>
                Products
            </a>
        </li>

        <!-- ORDERS -->
        <li class="nav-item">
            <a href="<c:url value='/admin/orders'/>"
   class="nav-link text-white ${action == 'orders' ? 'fw-bold text-warning' : ''}">
   Orders
</a>

        </li>

        <!-- REVENUE -->
        <li class="nav-item">
            <a class="nav-link ${action == 'revenue' ? 'active' : ''}"
               href="<c:url value='/admin/revenue.do'/>">
                <i class="bi bi-graph-up"></i> Revenue
            </a>
        </li>


    </ul>
</div>
