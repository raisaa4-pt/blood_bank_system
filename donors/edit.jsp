<%-- donors/edit.jsp --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Donor - Blood Bank Management System</title>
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
                        <h2>Edit Donor</h2>
                    </div>
                    <div class="card-body">
                        <form action="${pageContext.request.contextPath}/donor/edit" method="post">
                            <input type="hidden" name="id" value="${donor.id}">
                            
                            <div class="form-group">
                                <label for="name">Full Name</label>
                                <input type="text" class="form-control" id="name" name="name" value="${donor.name}" required>
                            </div>
                            
                            <div class="form-row">
                                <div class="form-group col-md-6">
                                    <label for="age">Age</label>
                                    <input type="number" class="form-control" id="age" name="age" value="${donor.age}" required min="18" max="65">
                                </div>
                                <div class="form-group col-md-6">
                                    <label for="gender">Gender</label>
                                    <select class="form-control" id="gender" name="gender" required>
                                        <option value="Male" ${donor.gender == 'Male' ? 'selected' : ''}>Male</option>
                                        <option value="Female" ${donor.gender == 'Female' ? 'selected' : ''}>Female</option>
                                        <option value="Other" ${donor.gender == 'Other' ? 'selected' : ''}>Other</option>
                                    </select>
                                </div>
                            </div>
                            
                            <div class="form-group">
                                <label for="bloodTypeId">Blood Type</label>
                                <select class="form-control" id="bloodTypeId" name="bloodTypeId" required>
                                    <c:forEach var="type" items="${bloodTypes}">
                                        <option value="${type.id}" ${donor.bloodType.id == type.id ? 'selected' : ''}>${type.bloodType} ${type.rhType}</option>
                                    </c:forEach>
                                </select>
                            </div>
                            
                            <div class="form-group">
                                <label for="phoneNumber">Phone Number</label>
                                <input type="text" class="form-control" id="phoneNumber" name="phoneNumber" value="${donor.phoneNumber}" required>
                            </div>
                            
                            <div class="form-group">
                                <label for="status">Status</label>
                                <select class="form-control" id="status" name="status" required>
                                    <option value="Active" ${donor.status == 'Active' ? 'selected' : ''}>Active</option>
                                    <option value="Deceased" ${donor.status == 'Deceased' ? 'selected' : ''}>Deceased</option>
                                </select>
                            </div>
                            
                            <div class="form-group">
                                <button type="submit" class="btn btn-primary">Update Donor</button>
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