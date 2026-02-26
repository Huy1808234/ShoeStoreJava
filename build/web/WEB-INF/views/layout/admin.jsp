<!DOCTYPE html>
<html>
<head>
    <title>Admin | ShoeStore</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.1/font/bootstrap-icons.min.css" rel="stylesheet">
</head>
<body>

<jsp:include page="/WEB-INF/views/admin/header.jsp"/>

<div class="container-fluid">
    <div class="row">
        <div class="col-2 p-0">
            <jsp:include page="/WEB-INF/views/admin/sidebar.jsp"/>
        </div>
        <div class="col-10 p-4">
            <jsp:include page="/WEB-INF/views/admin/${action}.jsp"/>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
    