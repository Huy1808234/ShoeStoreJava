<%-- 
    Document   : index
    Created on : Nov 26, 2025, 10:36:39 AM
    Author     : PHT
--%>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">

<style>
    /* Custom nhẹ để giống ảnh mẫu của bạn */
    .cart-table thead th { border: none; text-transform: uppercase; font-size: 0.85rem; color: #666; }
    .product-img { width: 90px; height: 90px; object-fit: cover; border-radius: 8px; }
    .price-old { text-decoration: line-through; color: #999; font-size: 0.8rem; }
    .price-new { color: #0d6efd; font-weight: bold; }
    .total-amount { font-weight: bold; color: #000; }
    .summary-box { background: #fff; border-radius: 10px; padding: 20px; border: 1px solid #eee; }
</style>

<div class="container my-5">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2 class="fw-bold"><i class="fas fa-shopping-cart me-2"></i>YOUR CART</h2>
        <span class="text-muted">${cart.items.size()} items</span>
    </div>

    <div class="table-responsive">
        <table class="table cart-table align-middle">
            <thead>
                <tr>
                    <th>Product</th>
                    <th>Price</th>
                    <th style="width: 200px;">Quantity</th>
                    <th>Total</th>
                    <th class="text-center">Action</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="item" items="${cart.items}">
                    <tr>
                        <td>
                            <div class="d-flex align-items-center">
                                <img src="<c:url value='/products/${item.product.id}.jpg' />" class="product-img me-3 shadow-sm">
                                <div>
                                    <h6 class="mb-0 fw-bold">${item.product.name}</h6>
                                    <c:if test="${item.product.discount > 0}">
                                        <span class="badge bg-danger mt-1">-${item.product.discount * 100}%</span>
                                    </c:if>
                                </div>
                            </div>
                        </td>
                        <td>
                            <div class="price-old"><fmt:formatNumber value="${item.product.price}" type="currency" /></div>
                            <div class="price-new"><fmt:formatNumber value="${item.product.newPrice}" type="currency" /></div>
                        </td>
                        <td>
                            <form action="<c:url value='/cart/update.do' />" class="d-flex gap-1 mb-0">
                                <input type="hidden" name="id" value="${item.product.id}" />
                                <input type="number" name="quantity" class="form-control text-center border-primary" 
                                       style="width: 70px;" value="${item.quantity}" min="1">
                                <button type="submit" class="btn btn-primary shadow-sm" title="Cập nhật">
                                    <i class="fas fa-sync-alt"></i> Update
                                </button>
                            </form>
                        </td>
                        <td class="total-amount">
                            <fmt:formatNumber value="${item.cost}" type="currency" />
                        </td>
                        <td class="text-center">
                            <a href="<c:url value='/cart/remove.do?id=${item.product.id}' />" 
                               class="btn btn-outline-danger btn-sm px-3 rounded-pill">
                                <i class="fas fa-trash-alt me-1"></i> Remove
                            </a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>

    <div class="row mt-4">
        <div class="col-md-6">
            <a href="<c:url value='/home' />" class="btn btn-link text-dark text-decoration-none p-0">
                <i class="fas fa-arrow-left me-2"></i> Back to shop
            </a>
        </div>
        <div class="col-md-6 d-flex flex-column align-items-end">
            <div class="summary-box shadow-sm mb-3 w-50">
                <div class="d-flex justify-content-between mb-2 text-muted">
                    <span>Subtotal:</span>
                    <span><fmt:formatNumber value="${cart.total}" type="currency" /></span>
                </div>
                <div class="d-flex justify-content-between align-items-center">
                    <span class="h4 mb-0">Total:</span>
                    <span class="h3 mb-0 text-success fw-bold"><fmt:formatNumber value="${cart.total}" type="currency" /></span>
                </div>
            </div>
            
            <div class="d-flex gap-2">
                <a href="<c:url value='/cart/empty.do' />" class="btn btn-outline-secondary rounded-pill px-4">
                    <i class="fas fa-eraser me-1"></i> Empty Cart
                </a>
                <a href="<c:url value='/cart/checkOut.do'/>" class="btn btn-primary rounded-pill px-5 py-2 shadow fw-bold">
                    Proceed to Checkout <i class="fas fa-chevron-right ms-2"></i>
                </a>
            </div>
        </div>
    </div>
</div>