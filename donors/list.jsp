<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Donors - Blood Bank Management System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <jsp:include page="../includes/navbar.jsp" />
    
    <div class="container mt-4">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h1>Donors List</h1>
            <a href="${pageContext.request.contextPath}/donor/add" class="btn btn-primary">Add New Donor</a>
        </div>
        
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
            <div class="card-header">
                Filter Donors
            </div>
            <div class="card-body">
                <form action="${pageContext.request.contextPath}/donor" method="post">
                    <div class="form-row">
                        <div class="form-group col-md-6">
                            <label for="bloodTypeId">Blood Type</label>
                            <select class="form-control" id="bloodTypeId" name="bloodTypeId">
                                <option value="">All Types</option>
                                <c:forEach var="type" items="${bloodTypes}">
                                    <option value="${type.id}">${type.bloodType} ${type.rhType}</option>
                                </c:forEach>
                            </select>
                        </div>
                        <div class="form-group col-md-2">
                            <label>&nbsp;</label>
                            <button type="submit" class="btn btn-primary btn-block">Filter</button>
                        </div>
                    </div>
                </form>
            </div>
        </div>
        
        <div class="card">
            <div class="card-body">
                <table class="table table-striped">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Age</th>
                            <th>Blood Type</th>
                            <th>Gender</th>
                            <th>Phone</th>
                            <th>Status</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="donor" items="${donors}">
                            <tr>
                                <td>${donor.id}</td>
                                <td>${donor.name}</td>
                                <td>${donor.age}</td>
                                <td>${donor.bloodType.bloodType} ${donor.bloodType.rhType}</td>
                                <td>${donor.gender}</td>
                                <td>${donor.phoneNumber}</td>
                                <td>
                                    <c:choose>
                                        <c:when test="${donor.status == 'Active'}">
                                            <span class="badge badge-success">Active</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge badge-danger">Deceased</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td>
                                    <div class="btn-group" role="group">
                                        <a href="${pageContext.request.contextPath}/donor/edit?id=${donor.id}" class="btn btn-sm btn-outline-primary">Edit</a>
                                        <a href="${pageContext.request.contextPath}/donor/donate?id=${donor.id}" class="btn btn-sm btn-outline-success">Donate</a>
                                        <c:if test="${donor.status == 'Active'}">
                                            <a href="${pageContext.request.contextPath}/donor/delete?id=${donor.id}" class="btn btn-sm btn-outline-danger" onclick="return confirm('Are you sure you want to mark this donor as deceased?')">Delete</a>
                                        </c:if>
                                    </div>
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
</body>
</html>