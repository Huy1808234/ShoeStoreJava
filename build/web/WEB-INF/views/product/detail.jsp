<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<style>
    .quantity-input {
        max-width: 60px;
        text-align: center;
        border: 1px solid #ced4da;
    }
    .btn-quantity {
        border: 1px solid #ced4da;
        background: #fff;
        width: 40px;
        font-weight: bold;
    }
    .product-title {
        font-family: 'Helvetica Neue', Helvetica, Arial, sans-serif;
        letter-spacing: 0.5px;
    }
</style>

<div class="container py-5">
    <div class="row gx-5">

        <!-- IMAGE -->
        <div class="col-md-6 mb-4">
            <div class="bg-light d-flex justify-content-center align-items-center p-4">
                <img src="<c:url value='/products/${product.id}.jpg'/>"
                     class="img-fluid w-100"
                     alt="${product.name}"
                     style="object-fit: cover; max-height: 600px;">
            </div>
        </div>

        <!-- INFO -->
        <div class="col-md-6">

            <h2 class="fw-bold product-title mb-2">${product.name}</h2>
            <p class="text-muted small mb-4">SKU: ${product.id}000X</p>

            <!-- PRICE -->
            <div class="mb-4">
                <h3 class="fw-bold d-inline-block me-2">
                    <fmt:formatNumber value="${product.newPrice}" type="currency"/>
                </h3>

                <c:if test="${product.discount > 0}">
                    <span class="text-decoration-line-through text-muted fs-5">
                        <fmt:formatNumber value="${product.price}" type="currency"/>
                    </span>
                    <span class="badge bg-danger ms-2">
                        -<fmt:formatNumber value="${product.discount}" type="percent"/>
                    </span>
                </c:if>
            </div>

            <!-- QUANTITY -->
            <div class="mb-4">
                <label class="form-label fw-bold small">Quantity</label>
                <div class="input-group" style="width: 160px;">
                    <button class="btn btn-quantity" type="button" id="btnMinus">−</button>
                    <input type="text" id="qty" class="form-control quantity-input" value="1">
                    <button class="btn btn-quantity" type="button" id="btnPlus">+</button>
                </div>
            </div>

            <!-- ADD TO CART -->
            <form action="<c:url value='/cart/add.do'/>" method="get">
                <input type="hidden" name="id" value="${product.id}">
                <input type="hidden" name="qty" id="qtyHidden" value="1">

                <div class="d-grid">
                    <button type="submit"
                            class="btn btn-dark btn-lg rounded-0 text-uppercase fw-bold py-3"
                            style="letter-spacing: 1px;">
                        Add to Cart
                    </button>
                </div>
            </form>

            <!-- DESCRIPTION -->
            <div class="mt-5 pt-3 border-top">
                <h5 class="fw-bold fs-6">Description</h5>
                <p class="text-muted small">
                    This is a premium product designed for durability and style.
                </p>
            </div>
        </div>
    </div>
</div>

<!-- JS QUANTITY -->
<script>
    const qtyInput = document.getElementById("qty");
    const qtyHidden = document.getElementById("qtyHidden");
    const btnMinus = document.getElementById("btnMinus");
    const btnPlus = document.getElementById("btnPlus");

    function syncQty() {
        let qty = parseInt(qtyInput.value);
        if (isNaN(qty) || qty < 1) qty = 1;
        qtyInput.value = qty;
        qtyHidden.value = qty;
    }

    btnMinus.addEventListener("click", () => {
        let qty = parseInt(qtyInput.value);
        if (qty > 1) qtyInput.value = qty - 1;
        syncQty();
    });

    btnPlus.addEventListener("click", () => {
        let qty = parseInt(qtyInput.value);
        qtyInput.value = qty + 1;
        syncQty();
    });

    qtyInput.addEventListener("input", syncQty);
</script>
