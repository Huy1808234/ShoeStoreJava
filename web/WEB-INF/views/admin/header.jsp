<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<nav class="navbar navbar-dark bg-dark px-4 shadow-sm">
    <span class="navbar-brand fw-bold text-warning">
        Admin Panel
    </span>

    <div class="d-flex align-items-center gap-3">
        <span class="text-light small">
            Hello, ${sessionScope.account.name}
        </span>

        <a class="nav-link"
                           href="<c:url value='/account/logout.do'/>">
                            Logout
                        </a>
    </div>
</nav>
