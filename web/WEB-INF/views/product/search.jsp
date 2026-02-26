<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<h2 class="mb-4">Search Result</h2>

<c:if test="${empty list}">
    <div class="alert alert-warning">
        No products found.
    </div>
</c:if>

<div class="row">
    <c:forEach var="p" items="${list}">
        <div class="col-md-3 mb-4">
            <div class="card h-100">
                <img src="${pageContext.request.contextPath}/products/${p.id}.jpg"
                     class="card-img-top">

                <div class="card-body">
                    <h6 class="card-title">${p.name}</h6>

                    <p class="text-danger fw-bold">
                        <fmt:formatNumber value="${p.price}" type="currency"/>
                    </p>

                    <a href="<c:url value='/product/detail.do?id=${p.id}'/>"
                       class="btn btn-sm btn-outline-dark">
                        View
                    </a>
                </div>
            </div>
        </div>
    </c:forEach>
</div>
