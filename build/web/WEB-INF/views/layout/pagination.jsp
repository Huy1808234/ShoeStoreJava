<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:if test="${totalPages >= 1}">
    <nav class="mt-4">
        <ul class="pagination justify-content-center">

            <!-- PREV -->
            <li class="page-item ${page == 1 ? 'disabled' : ''}">
                <a class="page-link"
                   href="?page=${page - 1}${queryString}">
                    &laquo;
                </a>
            </li>

            <!-- PAGE NUMBERS -->
            <c:forEach begin="1" end="${totalPages}" var="i">
                <li class="page-item ${i == page ? 'active' : ''}">
                    <a class="page-link"
                       href="?page=${i}${queryString}">
                        ${i}
                    </a>
                </li>
            </c:forEach>

            <!-- NEXT -->
            <li class="page-item ${page == totalPages ? 'disabled' : ''}">
                <a class="page-link"
                   href="?page=${page + 1}${queryString}">
                    &raquo;
                </a>
            </li>

        </ul>
    </nav>
</c:if>
