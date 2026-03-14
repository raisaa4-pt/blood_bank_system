<%-- stock/update.jsp --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Update Minimum Quantity - Blood Bank Management System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <jsp:include page="../includes/navbar.jsp" />
    
    <div class="container mt-4">
        <div class="row">
            <div class="col-md-6 offset-md-3">
                <div class="card">
                    <div class="card-header">
                        <h2>Update Minimum Stock Quantity</h2>
                    </div>
                    <div class="card-body">
                        <div class="alert alert-info">
                            <strong>Blood Type:</strong> ${stock.bloodType.bloodType} ${stock.bloodType.rhType}<br>
                            <strong>Current Stock:</strong> ${stock.quantity} bags<br>
                            <strong>Current Minimum Required:</strong> ${stock.minQuantity} bags
                        </div>
                        
                        <form action="${pageContext.request.contextPath}/stock/update" method="post">
                            <input type="hidden" name="id" value="${stock.bloodType.id}">
                            
                            <div class="form-group">
                                <label for="minQuantity">New Minimum Quantity</label>
                                <input type="number" class="form-control" id="minQuantity" name="minQuantity" value="${stock.minQuantity}" required min="1">
                                <small class="form-text text-muted">Set the minimum quantity of blood bags required for this blood type.</small>
                            </div>
                            
                            <div class="form-group">
                                <button type="submit" class="btn btn-primary">Update</button>
                                <a href="${pageContext.request.contextPath}/stock" class="btn btn-secondary">Cancel</a>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <script src="${pageContext.request.contextPath}/js/jquery.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/bootstrap.min.js"></script>
</body>
</html>