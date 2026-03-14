<%-- requests/add.jsp --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>New Blood Request - Blood Bank Management System</title>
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
                        <h2>New Blood Request</h2>
                    </div>
                    <div class="card-body">
                        <form action="${pageContext.request.contextPath}/request/add" method="post">
                            <div class="form-group">
                                <label for="name">Requester Name</label>
                                <input type="text" class="form-control" id="name" name="name" required>
                            </div>
                            
                            <div class="form-group">
                                <label for="bloodTypeId">Blood Type</label>
                                <select class="form-control" id="bloodTypeId" name="bloodTypeId" required>
                                    <option value="">Select Blood Type</option>
                                    <c:forEach var="type" items="${bloodTypes}">
                                        <option value="${type.id}">${type.bloodType} ${type.rhType}</option>
                                    </c:forEach>
                                </select>
                            </div>
                            
                            <div class="form-group">
                                <label for="phoneNumber">Phone Number</label>
                                <input type="text" class="form-control" id="phoneNumber" name="phoneNumber" required>
                            </div>
                            
                            <div class="form-group">
                                <label for="quantity">Number of Blood Bags Needed</label>
                                <input type="number" class="form-control" id="quantity" name="quantity" value="1" required min="1">
                            </div>
                            
                            <div class="form-group">
                                <button type="submit" class="btn btn-primary">Submit Request</button>
                                <a href="${pageContext.request.contextPath}/request" class="btn btn-secondary">Cancel</a>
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
