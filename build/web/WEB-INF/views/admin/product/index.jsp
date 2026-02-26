<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<div class="container-fluid my-4">

    <!-- HEADER -->
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h3 class="fw-bold">
            <i class="bi bi-box-seam me-2"></i> Product Management
        </h3>
        <span class="text-muted">${products.size()} products</span>
    </div>

    <!-- TABLE -->
    <div class="table-responsive">
        <table class="table align-middle table-hover">
            <thead class="table-light">
                <tr>
                    <th>Product</th>
                    <th>Price</th>
                    <th style="width:280px;">Update</th>
                    <th>Total</th>
                    <th class="text-center">Action</th>
                </tr>
            </thead>

            <tbody>
                <c:forEach var="p" items="${products}">
                    <tr>
                        <!-- PRODUCT -->
                        <td>
                            <div class="d-flex align-items-center">
                                <img src="<c:url value='/products/${p.id}.jpg'/>"
                                     class="me-3 rounded shadow-sm"
                                     style="width:80px;height:80px;object-fit:cover">

                                <div>
                                    <div class="fw-bold">${p.name}</div>
                                    <c:if test="${p.discount > 0}">
                                        <span class="badge bg-danger">
                                            -<fmt:formatNumber value="${p.discount * 100}" maxFractionDigits="0"/>%
                                        </span>
                                    </c:if>
                                </div>
                            </div>
                        </td>

                        <!-- PRICE -->
                        <td>
                            <div class="text-muted small">
                                <fmt:formatNumber value="${p.price}" type="currency"/>
                            </div>
                            <div class="fw-bold text-primary">
                                <fmt:formatNumber value="${p.newPrice}" type="currency"/>
                            </div>
                        </td>

                        <!-- UPDATE -->
                        <td>
                            <form action="<c:url value='/admin/product/update.do'/>"
                                  method="post"
                                  class="d-flex gap-2">

                                <input type="hidden" name="id" value="${p.id}"/>

                                <input type="number"
                                       name="price"
                                       value="${p.price}"
                                       class="form-control form-control-sm text-center"
                                       style="width:110px"
                                       required>

                                <input type="number"
                                       name="discount"
                                       step="0.01"
                                       value="${p.discount}"
                                       class="form-control form-control-sm text-center"
                                       style="width:90px"
                                       required>

                                <button class="btn btn-sm btn-primary">
                                    <i class="bi bi-arrow-repeat"></i>
                                </button>
                            </form>
                        </td>

                        <!-- TOTAL -->
                        <td class="fw-bold">
                            <fmt:formatNumber value="${p.newPrice}" type="currency"/>
                        </td>

                        <!-- DELETE -->
                        <td class="text-center">
                            <form action="<c:url value='/admin/product/delete.do'/>"
                                  method="post"
                                  onsubmit="return confirm('Delete this product?')">

                                <input type="hidden" name="id" value="${p.id}"/>

                                <button class="btn btn-outline-danger btn-sm rounded-pill">
                                    <i class="bi bi-trash"></i> Remove
                                </button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>

                <c:if test="${empty products}">
                    <tr>
                        <td colspan="5" class="text-center text-muted">
                            No products found
                        </td>
                    </tr>
                </c:if>
            </tbody>
        </table>
    </div>
    <jsp:include page="/WEB-INF/views/layout/pagination.jsp"/>

    <!-- ADD BUTTON -->
    <div class="mt-4">
        <button class="btn btn-success"
                data-bs-toggle="modal"
                data-bs-target="#addProductModal">
            <i class="bi bi-plus-circle"></i> Add Product
        </button>
    </div>
</div>

<!-- ADD PRODUCT MODAL -->
<div class="modal fade" id="addProductModal" tabindex="-1">
    <div class="modal-dialog modal-lg modal-dialog-centered">
        <div class="modal-content shadow-lg border-0 rounded-4">

            <!-- FORM BAO TRÙM -->
            <form id="addProductForm"
                  method="post"
                  action="<c:url value='/admin/product/create.do'/>">

                <!-- HEADER -->
                <div class="modal-header bg-light rounded-top-4">
                    <h5 class="modal-title fw-bold">
                        <i class="bi bi-plus-circle me-2 text-success"></i>
                        Add New Product
                    </h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>

                <!-- BODY -->
                <div class="modal-body px-4 py-4">

                    <!-- PRODUCT NAME -->
                    <div class="mb-4">
                        <label class="form-label fw-semibold">Product Name</label>
                        <input type="text"
                               name="name"
                               class="form-control form-control-lg rounded-3"
                               required>
                    </div>

                    <div class="row g-3">
                        <!-- PRICE -->
                        <div class="col-md-4">
                            <label class="form-label fw-semibold">Price</label>
                            <input type="number"
                                   name="price"
                                   class="form-control"
                                   min="0"
                                   required>
                        </div>

                        <!-- DISCOUNT -->
                        <div class="col-md-4">
                            <label class="form-label fw-semibold">Discount</label>
                            <input type="number"
                                   name="discount"
                                   step="0.01"
                                   min="0"
                                   max="0.9"
                                   value="0"
                                   class="form-control">
                        </div>

                        <!-- CATEGORY SELECT -->
                        <div class="col-md-4">
                            <label class="form-label fw-semibold">Category</label>
                            <select name="categoryId"
                                    class="form-select"
                                    required>
                                <option value="">-- Select category --</option>

                                <c:forEach var="c" items="${categories}">
                                    <option value="${c.id}">
                                        ${c.name}
                                    </option>
                                </c:forEach>
                            </select>
                        </div>
                    </div>

                </div>

                <!-- FOOTER -->
                <div class="modal-footer border-0 px-4 pb-4">
                    <button type="button"
                            class="btn btn-outline-secondary rounded-pill px-4"
                            data-bs-dismiss="modal">
                        Cancel
                    </button>

                    <!-- ✅ SUBMIT ĐÚNG -->
                    <button type="submit"
                            class="btn btn-success rounded-pill px-4 fw-semibold">
                        <i class="bi bi-check-circle me-1"></i> Save
                    </button>
                </div>

            </form>
        </div>
    </div>
</div>

