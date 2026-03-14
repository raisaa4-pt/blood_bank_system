<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Blood Donation - Blood Bank Management System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <jsp:include page="../includes/navbar.jsp" />
    
    <div class="container mt-4">
        <div class="row">
            <div class="col-md-8 offset-md-2">
                <div class="card">
                    <div class="card-header">
                        <h2>Record Blood Donation</h2>
                    </div>
                    <div class="card-body">
                        <div class="alert alert-info">
                            <strong>Donor:</strong> ${donor.name}<br>
                            <strong>Blood Type:</strong> ${donor.bloodType.bloodType} ${donor.bloodType.rhType}
                        </div>
                        
                        <form action="${pageContext.request.contextPath}/donor/donate" method="post">
                            <input type="hidden" name="id" value="${donor.id}">
                            
                            <div class="form-group">
                                <label for="quantity">Number of Blood Bags</label>
                                <input type="number" class="form-control" id="quantity" name="quantity" value="1" required min="1" max="3">
                                <small class="form-text text-muted">Standard blood donation is 1 bag (450ml).</small>
                            </div>
                            
                            <div class="form-group">
                                <button type="submit" class="btn btn-primary">Record Donation</button>
                                <a href="${pageContext.request.contextPath}/donor" class="btn btn-secondary">Cancel</a>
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
