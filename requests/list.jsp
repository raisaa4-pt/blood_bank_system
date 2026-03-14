<%-- requests/list.jsp --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Blood Requests - Blood Bank Management System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <jsp:include page="../includes/navbar.jsp" />
    
    <div class="container mt-4">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h1>Blood Requests</h1>
            <a href="${pageContext.request.contextPath}/request/add" class="btn btn-primary">Add New Request</a>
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
                Filter Requests
            </div>
            <div class="card-body">
                <form action="${pageContext.request.contextPath}/request" method="post">
                    <div class="form-row">
                        <div class="form-group col-md-3">
                            <label for="bloodTypeId">Blood Type</label>
                            <select class="form-control" id="bloodTypeId" name="bloodTypeId">
                                <option value="">All Types</option>
                                <c:forEach var="type" items="${bloodTypes}">
                                    <option value="${type.id}">${type.bloodType} ${type.rhType}</option>
                                </c:forEach>
                            </select>
                        </div>
                        <div class="form-group col-md-3">
                            <label for="startDate">Start Date</label>
                            <input type="date" class="form-control" id="startDate" name="startDate">
                        </div>
                        <div class="form-group col-md-3">
                            <label for="endDate">End Date</label>
                            <input type="date" class="form-control" id="endDate" name="endDate">
                        </div>
                        <div class="form-group col-md-3">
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
                            <th>Requester</th>
                            <th>Blood Type</th>
                            <th>Quantity</th>
                            <th>Request Date</th>
                            <th>Status</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="request" items="${requests}">
                            <tr>
                                <td>${request.id}</td>
                                <td>${request.requester.name}</td>
                                <td>${request.bloodType.bloodType} ${request.bloodType.rhType}</td>
                                <td>${request.quantity} bags</td>
                                <td><fmt:formatDate value="${request.requestDate}" pattern="yyyy-MM-dd HH:mm" /></td>
                                <td>
                                    <c:choose>
                                        <c:when test="${request.status == 'Pending'}">
                                            <span class="badge badge-warning">Pending</span>
                                        </c:when>
                                        <c:when test="${request.status == 'Approved'}">
                                            <span class="badge badge-info">Approved</span>
                                        </c:when>
                                        <c:when test="${request.status == 'Fulfilled'}">
                                            <span class="badge badge-success">Fulfilled</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge badge-danger">Rejected</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td>
                                    <div class="btn-group" role="group">
                                        <c:if test="${request.status == 'Pending'}">
                                            <a href="${pageContext.request.contextPath}/request/approve?id=${request.id}" class="btn btn-sm btn-outline-info">Approve</a>
                                            <a href="${pageContext.request.contextPath}/request/reject?id=${request.id}" class="btn btn-sm btn-outline-danger">Reject</a>
                                        </c:if>
                                        <c:if test="${request.status == 'Approved'}">
                                            <a href="${pageContext.request.contextPath}/request/fulfill?id=${request.id}" class="btn btn-sm btn-outline-success">Fulfill</a>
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