<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<jsp:include page="/WEB-INF/views/components/product-sort.jsp"/>

<div class="row g-4 mb-5">

    <c:forEach var="product" items="${list}">

        <c:url var="detailUrl" value="/product/detail.do">
            <c:param name="id" value="${product.id}" />
        </c:url>

        <c:url var="imgUrl" value="/products/${product.id}.jpg"/>

        <!-- BOOTSTRAP GRID -->
        <div class="col-12 col-sm-6 col-md-4 col-lg-3">

            <div class="card h-100 shadow-sm border-0 rounded-4">

                <!-- IMAGE -->
                <div class="position-relative p-3 text-center"
                     style="height:280px">

                    <img src="${imgUrl}"
                         class="img-fluid h-100"
                         style="object-fit:contain"
                         alt=""
                         onerror="this.onerror=null;
                                  this.src='${pageContext.request.contextPath}/products/default.jpg'">

                    <c:if test="${product.discount > 0}">
                        <span class="badge bg-danger position-absolute top-0 start-0 m-2">
                            -<fmt:formatNumber value="${product.discount}" type="percent"/>
                        </span>
                    </c:if>
                </div>

                <!-- BODY -->
                <div class="card-body d-flex flex-column text-center">

                    <h6 class="fw-semibold mb-2" style="min-height:40px">
                        ${product.name}
                    </h6>

                    <div class="mb-3">
                        <span class="fs-5 fw-bold text-primary">
                            <fmt:formatNumber value="${product.newPrice}"
                                              type="number"
                                              groupingUsed="true"/> ₫
                        </span>

                        <c:if test="${product.discount > 0}">
                            <div class="small text-muted text-decoration-line-through">
                                <fmt:formatNumber value="${product.price}"
                                                  type="number"
                                                  groupingUsed="true"/> ₫
                            </div>
                        </c:if>
                    </div>

                    <div class="mt-auto d-grid gap-2">
                        <a href="<c:url value='/cart/add.do'>
                                     <c:param name='id' value='${product.id}'/>
                                 </c:url>"
                           class="btn btn-outline-primary">
                            <i class="bi bi-cart-plus"></i> Add to cart
                        </a>

                        <a href="${detailUrl}" class="btn btn-primary">
                            View detail
                        </a>
                    </div>

                </div>
            </div>
        </div>

    </c:forEach>

</div>

<jsp:include page="/WEB-INF/views/layout/pagination.jsp"/>
