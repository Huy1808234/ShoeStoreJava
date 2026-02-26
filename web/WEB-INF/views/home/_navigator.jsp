<%-- 
    Document   : _navigator
    Created on : Nov 26, 2025, 8:48:05 AM
    Author     : PHT
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<div class="row">
    <div class="col-sm-12">
        <div class="float-end">
            Page ${page}/${totalPages}
        </div>
    </div>
</div>
<div class="row">
    <div class="col-sm-12">
        <div class="float-end">            
            <a href="<c:url value="/?op=first" />" class="btn btn-sm btn-outline-primary ${page==1?"disabled":""}" title="First">|&lt;</a>
            <a href="<c:url value="/?op=previous" />" class="btn btn-sm btn-outline-primary ${page==1?"disabled":""}" title="Previous">&lt;</a>
            <a href="<c:url value="/?op=next" />" class="btn btn-sm btn-outline-primary ${page==totalPages?"disabled":""}" title="Next">&gt;</a>
            <a href="<c:url value="/?op=last" />" class="btn btn-sm btn-outline-primary ${page==totalPages?"disabled":""}" title="Last">&gt;|</a>
        </div>
    </div>
</div>