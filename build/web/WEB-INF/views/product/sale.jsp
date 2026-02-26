<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<h2 class="mb-4">Sale Products</h2>

<div class="row g-4">
    <c:forEach var="p" items="${list}">
        <div class="col-md-3">
            <div class="card h-100">
                <img src="<c:url value='/products/${p.id}.jpg'/>"
                     class="card-img-top" alt="${p.name}">
                <div class="card-body">
                    <h6 class="card-title">${p.name}</h6>

                    <div class="price-old">
                        <fmt:formatNumber value="${p.price}" type="currency"/>
                    </div>

                    <div class="price-new">
                        <fmt:formatNumber value="${p.newPrice}" type="currency"/>
                    </div>

                    <a href="<c:url value='/product/detail.do?id=${p.id}'/>"
                       class="btn btn-sm btn-outline-primary mt-2">
                        View
                    </a>
                </div>
            </div>
        </div>
    </c:forEach>
</div>

<!-- PAGINATION -->
<jsp:include page="/WEB-INF/views/layout/pagination.jsp"/>
