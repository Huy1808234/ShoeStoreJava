<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div class="modal fade" id="loginModal" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered">
        <div class="modal-content border-0 shadow-lg">

            <form action="<c:url value='/account/login.do'/>" method="post">

                <div class="modal-header border-0 pb-0">
                    <button type="button"
                            class="btn-close"
                            data-bs-dismiss="modal"
                            aria-label="Close">
                    </button>
                </div>

                <div class="modal-body p-5 pt-0">

                    <div class="text-center mb-4">
                        <h3 class="fw-bold">Welcome Back</h3>
                        <p class="text-muted small">
                            Please enter your details to login
                        </p>
                    </div>

                    <div class="form-floating mb-3">
                        <input type="email"
                               name="email"
                               class="form-control rounded-3"
                               id="floatingInput"
                               placeholder="name@example.com"
                               value="${param.email}"
                               required>
                        <label for="floatingInput">Email address</label>
                    </div>

                    <div class="form-floating mb-4">
                        <input type="password"
                               name="password"
                               class="form-control rounded-3"
                               id="floatingPassword"
                               placeholder="Password"
                               required>
                        <label for="floatingPassword">Password</label>
                    </div>

                    <button type="submit"
                            class="w-100 mb-2 btn btn-lg rounded-3 btn-dark fw-bold">
                        Login
                    </button>

                    <div class="text-center mt-3">
                        <small class="text-muted">
                            Don't have an account?
                            <a href="<c:url value='/account/register.do'/>">
                                Register
                            </a>

                        </small>
                    </div>

                </div>
            </form>

        </div>
    </div>
</div>

