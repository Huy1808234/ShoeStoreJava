<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<div class="col-6 col-md-3">
    <div class="card h-100 shadow-sm border-0">

        <!-- IMAGE -->
        <div class="position-relative">
            <img src="${pageContext.request.contextPath}/products/${p.id}.jpg"
                 class="card-img-top"
                 style="height:200px; object-fit:cover"
                 alt="${p.name}" />


            <c:if test="${p.discount > 0}">
                <span class="badge bg-danger position-absolute top-0 start-0 m-2">
                    -<fmt:formatNumber value="${p.discount}" type="percent"/>
                </span>
            </c:if>
        </div>

        <!-- BODY -->
        <div class="card-body d-flex flex-column">

            <h6 class="card-title text-truncate">
                ${p.name}
            </h6>

            <div class="mb-2">
                <span class="fw-bold text-danger">
                    <fmt:formatNumber value="${p.newPrice}" type="currency"/>
                </span>

                <c:if test="${p.discount > 0}">
                    <small class="text-muted text-decoration-line-through ms-1">
                        <fmt:formatNumber value="${p.price}" type="currency"/>
                    </small>
                </c:if>
            </div>

            <a href="<c:url value='/product/detail.do?id=${p.id}'/>"
               class="btn btn-outline-primary btn-sm mt-auto">
                View
            </a>

        </div>
    </div>
</div>
