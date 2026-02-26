<%@page contentType="text/html; charset=UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<div class="container-fluid">

    <h3 class="fw-bold mb-4">
        <i class="bi bi-graph-up"></i> Revenue Statistics
    </h3>

    <!-- SELECT RANGE -->
    <div class="row mb-3">
        <div class="col-md-3">
            <select id="rangeSelect" class="form-select">
                <option value="day">Revenue by Day</option>
                <option value="month">Revenue by Month</option>
                <option value="year">Revenue by Year</option>
            </select>
        </div>
    </div>

    <!-- CHART -->
    <div class="card shadow-sm">
        <div class="card-body">
            <canvas id="revenueChart" height="100"></canvas>
        </div>
    </div>
</div>

<!-- ================= DATA FROM SERVER ================= -->
<script>
    const revenueData = {
        day: {
            labels: [
                <c:forEach var="r" items="${revenueByDay}" varStatus="i">
                    "${r[0]}"<c:if test="${!i.last}">,</c:if>
                </c:forEach>
            ],
            data: [
                <c:forEach var="r" items="${revenueByDay}" varStatus="i">
                    ${r[1]}<c:if test="${!i.last}">,</c:if>
                </c:forEach>
            ]
        },
        month: {
            labels: [
                <c:forEach var="r" items="${revenueByMonth}" varStatus="i">
                    "${r[0]}"<c:if test="${!i.last}">,</c:if>
                </c:forEach>
            ],
            data: [
                <c:forEach var="r" items="${revenueByMonth}" varStatus="i">
                    ${r[1]}<c:if test="${!i.last}">,</c:if>
                </c:forEach>
            ]
        },
        year: {
            labels: [
                <c:forEach var="r" items="${revenueByYear}" varStatus="i">
                    "${r[0]}"<c:if test="${!i.last}">,</c:if>
                </c:forEach>
            ],
            data: [
                <c:forEach var="r" items="${revenueByYear}" varStatus="i">
                    ${r[1]}<c:if test="${!i.last}">,</c:if>
                </c:forEach>
            ]
        }
    };
</script>

<!-- ================= CHART ================= -->
<script src="https://cdn.jsdelivr.net/npm/chart.js"></script>

<script>
    const ctx = document.getElementById('revenueChart');

    let revenueChart = new Chart(ctx, {
        type: 'line',
        data: {
            labels: revenueData.day.labels,
            datasets: [{
                label: 'Revenue',
                data: revenueData.day.data,
                borderColor: '#0d6efd',
                backgroundColor: 'rgba(13,110,253,0.15)',
                tension: 0.4,
                fill: true
            }]
        },
        options: {
            responsive: true,
            plugins: {
                legend: { display: true }
            },
            scales: {
                y: { beginAtZero: true }
            }
        }
    });

    document.getElementById('rangeSelect').addEventListener('change', function () {
        const type = this.value;

        revenueChart.data.labels = revenueData[type].labels;
        revenueChart.data.datasets[0].data = revenueData[type].data;

        // đổi màu theo loại
        revenueChart.data.datasets[0].borderColor =
            type === 'day' ? '#0d6efd' :
            type === 'month' ? '#198754' :
            '#ffc107';

        revenueChart.data.datasets[0].backgroundColor =
            type === 'day' ? 'rgba(13,110,253,0.15)' :
            type === 'month' ? 'rgba(25,135,84,0.15)' :
            'rgba(255,193,7,0.2)';

        revenueChart.update();
    });
</script>
