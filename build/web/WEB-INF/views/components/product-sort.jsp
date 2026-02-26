<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<form method="get"
      action="<c:url value='/${controller}/${action}.do'/>"
      class="d-flex justify-content-end mb-3">

    <!-- GIỮ keyword -->
    <c:if test="${not empty param.keyword}">
        <input type="hidden" name="keyword" value="${param.keyword}">
    </c:if>

    <!-- GIỮ category -->
    <c:if test="${not empty param.categoryId}">
        <input type="hidden" name="categoryId" value="${param.categoryId}">
    </c:if>

    <!-- RESET PAGE -->
    <input type="hidden" name="page" value="1">

    <!-- SORT -->
    <select name="order"
            class="form-select form-select-sm w-auto"
            onchange="this.form.submit()">

        <option value="">Sort by</option>
        <option value="asc"  ${param.order == 'asc' ? 'selected' : ''}>
            Price ↑
        </option>
        <option value="desc" ${param.order == 'desc' ? 'selected' : ''}>
            Price ↓
        </option>
    </select>
</form>
