<%-- stock/view.jsp --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Blood Stock - Blood Bank Management System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <jsp:include page="../includes/navbar.jsp" />
    
    <div class="container mt-4">
        <h1 class="mb-4">Blood Stock</h1>
        
        <c:if test="${not empty sessionScope.message}">
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                ${sessionScope.message}
                <button type="button" class="close" data-dismiss="alert" aria-label="Close">
                    <span aria-hidden="true">&times;</span>
                </button>
            </div>
            <c:remove var="message" scope="session" />
        </c:if>
        
        <c:if test="${not empty sessionScope.error}">
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                ${sessionScope.error}
                <button type="button" class="close" data-dismiss="alert" aria-label="Close">
                    <span aria-hidden="true">&times;</span>
                </button>
            </div>
            <c:remove var="error" scope="session" />
        </c:if>
        
        <div class="card mb-4">
            <div class="card-header bg-danger text-white">
                <h3 class="mb-0">Blood Stock Overview</h3>
            </div>
            <div class="card-body">
                <div class="row">
                    <div class="col-md-8">
                        <canvas id="bloodStockChart"></canvas>
                    </div>
                    <div class="col-md-4">
                        <div class="card">
                            <div class="card-body text-center">
                                <h2 class="display-4 text-danger">${totalBloodBags}</h2>
                                <p class="lead">Total Blood Bags in Stock</p>
                            </div>
                        </div>
                        
                        <c:if test="${not empty lowStocks}">
                            <div class="card mt-3">
                                <div class="card-header bg-warning">
                                    <h5 class="mb-0">Low Stock Alert</h5>
                                </div>
                                <div class="card-body">
                                    <ul class="list-group">
                                        <c:forEach var="stock" items="${lowStocks}">
                                            <li class="list-group-item d-flex justify-content-between align-items-center">
                                                ${stock.bloodType.bloodType} ${stock.bloodType.rhType}
                                                <span class="badge badge-warning">${stock.quantity} / ${stock.minQuantity}</span>
                                            </li>
                                        </c:forEach>
                                    </ul>
                                </div>
                            </div>
                        </c:if>
                    </div>
                </div>
            </div>
        </div>
        
        <div class="card">
            <div class="card-header">
                <h3 class="mb-0">Blood Stock Details</h3>
            </div>
            <div class="card-body">
                <table class="table table-striped">
                    <thead>
                        <tr>
                            <th>Blood Type</th>
                            <th>Current Stock</th>
                            <th>Minimum Required</th>
                            <th>Status</th>
                            <th>Last Updated</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="stock" items="${stocks}">
                            <tr class="${stock.isLowStock() ? 'low-stock' : ''}">
                                <td>${stock.bloodType.bloodType} ${stock.bloodType.rhType}</td>
                                <td>${stock.quantity} bags</td>
                                <td>${stock.minQuantity} bags</td>
                                <td>
                                    <c:choose>
                                        <c:when test="${stock.isLowStock()}">
                                            <span class="badge badge-warning">Low Stock</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge badge-success">Sufficient</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td><fmt:formatDate value="${stock.lastUpdated}" pattern="yyyy-MM-dd HH:mm" /></td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/stock/update?id=${stock.bloodType.id}" class="btn btn-sm btn-outline-primary">Update Min Qty</a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
    
    <script src="${pageContext.request.contextPath}/js/jquery.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/bootstrap.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
    
    <script>
        // Blood stock chart
        $(document).ready(function() {
            var ctx = document.getElementById('bloodStockChart').getContext('2d');
            var bloodTypes = [];
            var quantities = [];
            var minQuantities = [];
            var backgroundColors = [];
            
            <c:forEach var="stock" items="${stocks}">
                bloodTypes.push('${stock.bloodType.bloodType} ${stock.bloodType.rhType}');
                quantities.push(${stock.quantity});
                minQuantities.push(${stock.minQuantity});
                
                // Different colors for different blood types
                <c:choose>
                    <c:when test="${stock.bloodType.bloodType == 'A'}">
                        backgroundColors.push('rgba(220, 53, 69, 0.7)');
                    </c:when>
                    <c:when test="${stock.bloodType.bloodType == 'B'}">
                        backgroundColors.push('rgba(0, 123, 255, 0.7)');
                    </c:when>
                    <c:when test="${stock.bloodType.bloodType == 'AB'}">
                        backgroundColors.push('rgba(40, 167, 69, 0.7)');
                    </c:when>
                    <c:otherwise>
                        backgroundColors.push('rgba(255, 193, 7, 0.7)');
                    </c:otherwise>
                </c:choose>
            </c:forEach>
            
            var bloodStockChart = new Chart(ctx, {
                type: 'bar',
                data: {
                    labels: bloodTypes,
                    datasets: [
                        {
                            label: 'Current Stock',
                            data: quantities,
                            backgroundColor: backgroundColors,
                            borderColor: backgroundColors.map(color => color.replace('0.7', '1')),
                            borderWidth: 1
                        },
                        {
                            label: 'Minimum Required',
                            data: minQuantities,
                            type: 'line',
                            fill: false,
                            borderColor: '#6c757d',
                            borderDash: [5, 5],
                            pointBackgroundColor: '#6c757d'
                        }
                    ]
                },
                options: {
                    responsive: true,
                    scales: {
                        y: {
                            beginAtZero: true,
                            title: {
                                display: true,
                                text: 'Number of Blood Bags'
                            }
                        }
                    },
                    plugins: {
                        title: {
                            display: true,
                            text: 'Blood Stock Overview',
                            font: {
                                size: 16
                            }
                        },
                        legend: {
                            position: 'bottom'
                        }
                    }
                }
            });
        });
    </script>
</body>
</html>