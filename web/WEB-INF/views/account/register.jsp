<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Register Account</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css">
        
        <style>
            body {
                background-color: #f8f9fa; /* Màu nền nhẹ nhàng */
            }
            .card-registration {
                border-radius: 1rem; /* Bo tròn góc card */
            }
        </style>
    </head>
    <body>

        <div class="container py-5">
            <div class="row justify-content-center align-items-center">
                <div class="col-12 col-md-8 col-lg-6 col-xl-5">
                    
                    <div class="card shadow card-registration">
                        <div class="card-body p-5">

                            <h3 class="mb-4 text-center text-primary text-uppercase fw-bold">
                                <i class="bi bi-person-plus-fill me-2"></i>Register
                            </h3>

                            <form action="<c:url value='/account/register.do'/>" method="post">

                                <div class="form-floating mb-3">
                                    <input type="text" class="form-control" id="floatingName" name="name" placeholder="John Doe" required>
                                    <label for="floatingName"><i class="bi bi-person"></i> Full name</label>
                                </div>

                                <div class="form-floating mb-3">
                                    <input type="email" class="form-control" id="floatingEmail" name="email" placeholder="name@example.com" required>
                                    <label for="floatingEmail"><i class="bi bi-envelope"></i> Email address</label>
                                </div>

                                <div class="form-floating mb-3">
                                    <input type="password" class="form-control" id="floatingPassword" name="password" placeholder="Password" required>
                                    <label for="floatingPassword"><i class="bi bi-lock"></i> Password</label>
                                </div>

                                <div class="form-floating mb-3">
                                    <input type="text" class="form-control" id="floatingAddress" name="address" placeholder="123 Street">
                                    <label for="floatingAddress"><i class="bi bi-geo-alt"></i> Address</label>
                                </div>

                                <div class="d-grid gap-2 mt-4">
                                    <button class="btn btn-primary btn-lg" type="submit">
                                        Register Now
                                    </button>
                                </div>
                                
                                <div class="text-center mt-3">
                                    <p class="small fw-bold mt-2 pt-1 mb-0">Already have an account? 
                                        <a href="<c:url value='/login'/>" class="link-danger">Login</a>
                                    </p>
                                </div>

                            </form>
                        </div>
                    </div>

                </div>
            </div>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>