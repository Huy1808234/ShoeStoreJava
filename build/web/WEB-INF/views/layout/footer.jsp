<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<footer class="bg-dark text-light mt-auto pt-5 pb-3">
    <div class="container">
        <div class="row gy-4">
            <div class="col-lg-4 col-md-6">
                <h5 class="fw-bold mb-3 text-warning">PetStore</h5>
                <p class="small text-secondary">The best place to find everything your pet needs. Quality products, affordable prices, and dedicated support.</p>
                <div class="d-flex gap-3 mt-3">
                    <a href="#" class="text-light fs-5"><i class="bi bi-facebook"></i></a>
                    <a href="#" class="text-light fs-5"><i class="bi bi-instagram"></i></a>
                    <a href="#" class="text-light fs-5"><i class="bi bi-twitter-x"></i></a>
                </div>
            </div>
            <div class="col-lg-2 col-md-6">
                <h6 class="fw-bold mb-3">Links</h6>
                <ul class="list-unstyled small">
                    <li><a href="#" class="text-secondary text-decoration-none">Privacy Policy</a></li>
                    <li><a href="#" class="text-secondary text-decoration-none">Terms of Service</a></li>
                </ul>
            </div>
        </div>
        <hr class="my-4 border-secondary">
        <div class="text-center small text-secondary">
            © 2025 ShoeStore | Developed by <span class="text-white">HSU Students</span>
        </div>
    </div>
</footer>

<c:if test="${alert != null}">
    <div class="alert alert-${alert.type} alert-dismissible fade show 
                position-fixed top-0 start-50 translate-middle-x mt-4 shadow-lg border-0" 
         role="alert" style="z-index: 2000; min-width: 350px; border-radius: 12px;">
        <div class="d-flex align-items-center">
            <i class="bi bi-info-circle-fill me-2 fs-5"></i>
            <div>
                <strong class="me-1">${alert.title}</strong> ${alert.message}
            </div>
        </div>
        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
    </div>
</c:if>