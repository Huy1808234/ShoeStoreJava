<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>ShoeStore</title>

        <!-- Bootstrap CSS -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.1/font/bootstrap-icons.min.css" rel="stylesheet">
        <link href="<c:url value='/css/site.css'/>" rel="stylesheet">

        <!-- Bootstrap Icons -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.1/font/bootstrap-icons.min.css"
              rel="stylesheet">
    </head>
    <body class="d-flex flex-column min-vh-100">

        <!-- HEADER -->
        <jsp:include page="header.jsp"/>


        <!-- ALERT -->
        <c:if test="${not empty sessionScope.success}">
            <div class="alert alert-success alert-dismissible fade show
                 position-fixed top-0 start-50 translate-middle-x mt-3 shadow"
                 role="alert"
                 id="autoCloseAlert"
                 style="z-index:1055; min-width:320px">

                <i class="bi bi-check-circle-fill me-2"></i>
                ${sessionScope.success}

                <button type="button"
                        class="btn-close"
                        data-bs-dismiss="alert"></button>
            </div>

            <!-- XÓA MESSAGE ĐỂ KHÔNG HIỆN LẠI -->
            <c:remove var="success" scope="session"/>
        </c:if>

        <!-- MAIN CONTENT -->
        <main class="container my-4 flex-fill">
            <jsp:include page="/WEB-INF/views/${controller}/${action}.jsp"/>
        </main>

        <!-- FOOTER -->
        <jsp:include page="footer.jsp"/>

        <!--  LOGIN MODAL: PHẢI INCLUDE TRƯỚC -->
        <jsp:include page="/WEB-INF/views/layout/login-modal.jsp"/>

        <!--  BOOTSTRAP JS -->
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>



        <!-- AUTO CLOSE ALERT -->
        <script>
            document.addEventListener("DOMContentLoaded", function () {
                const alert = document.getElementById("autoCloseAlert");
                if (alert) {
                    setTimeout(() => {
                        const bsAlert = new bootstrap.Alert(alert);
                        bsAlert.close();
                    }, 1000); // 1giây
                }
            });
        </script>

        <!--  JS MỞ MODAL -->
        <c:if test="${param.login == 1}">
            <script>
                const el = document.getElementById('loginModal');
                if (el) {
                    const loginModal = new bootstrap.Modal(el);
                    loginModal.show();
                }
            </script>
        </c:if>

    </body>

</html>
