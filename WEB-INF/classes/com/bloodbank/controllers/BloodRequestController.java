// BloodRequestController.java
package com.bloodbank.controllers;

import com.bloodbank.beans.BloodRequest;
import com.bloodbank.beans.BloodType;
import com.bloodbank.beans.Requester;
import com.bloodbank.dao.BloodRequestDAO;
import com.bloodbank.dao.BloodTypeDAO;
import com.bloodbank.dao.RequesterDAO;
import java.io.IOException;
import java.sql.Date;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/request/*")
public class BloodRequestController extends HttpServlet {
    
    private BloodRequestDAO bloodRequestDAO;
    private RequesterDAO requesterDAO;
    private BloodTypeDAO bloodTypeDAO;
    
    @Override
    public void init() {
        bloodRequestDAO = new BloodRequestDAO();
        requesterDAO = new RequesterDAO();
        bloodTypeDAO = new BloodTypeDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo == null || pathInfo.equals("/")) {
            // List all blood requests
            listBloodRequests(request, response);
        } else if (pathInfo.equals("/add")) {
            // Show add request form
            showAddForm(request, response);
        } else if (pathInfo.equals("/approve")) {
            // Approve blood request
            approveRequest(request, response);
        } else if (pathInfo.equals("/reject")) {
            // Reject blood request
            rejectRequest(request, response);
        } else if (pathInfo.equals("/fulfill")) {
            // Fulfill blood request
            fulfillRequest(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo == null || pathInfo.equals("/")) {
            // List all blood requests (with filters)
            listBloodRequests(request, response);
        } else if (pathInfo.equals("/add")) {
            // Add new blood request
            addBloodRequest(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
    
    private void listBloodRequests(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String bloodTypeId = request.getParameter("bloodTypeId");
        String startDateStr = request.getParameter("startDate");
        String endDateStr = request.getParameter("endDate");
        
        List<BloodRequest> requests;
        
        if (request.getMethod().equals("POST") && startDateStr != null && !startDateStr.isEmpty() 
                && endDateStr != null && !endDateStr.isEmpty()) {
            
            Date startDate = Date.valueOf(startDateStr);
            Date endDate = Date.valueOf(endDateStr);
            requests = bloodRequestDAO.getBloodRequestsByDate(startDate, endDate);
            
        } else if (bloodTypeId != null && !bloodTypeId.isEmpty()) {
            requests = bloodRequestDAO.getBloodRequestsByBloodType(Integer.parseInt(bloodTypeId));
        } else {
            requests = bloodRequestDAO.getAllBloodRequests();
        }
        
        List<BloodType> bloodTypes = bloodTypeDAO.getAllBloodTypes();
        
        request.setAttribute("requests", requests);
        request.setAttribute("bloodTypes", bloodTypes);
        request.getRequestDispatcher("/requests/list.jsp").forward(request, response);
    }
    
    private void showAddForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<BloodType> bloodTypes = bloodTypeDAO.getAllBloodTypes();
        request.setAttribute("bloodTypes", bloodTypes);
        request.getRequestDispatcher("/requests/add.jsp").forward(request, response);
    }
    
    private void addBloodRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String name = request.getParameter("name");
        int bloodTypeId = Integer.parseInt(request.getParameter("bloodTypeId"));
        String phoneNumber = request.getParameter("phoneNumber");
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        
        // First add or get the requester
        Requester requester = new Requester();
        requester.setName(name);
        
        BloodType bloodType = bloodTypeDAO.getBloodTypeById(bloodTypeId);
        requester.setBloodType(bloodType);
        
        requester.setPhoneNumber(phoneNumber);
        
        int requesterId = requesterDAO.addRequester(requester);
        
        if (requesterId > 0) {
            requester.setId(requesterId);
            
            // Now create the blood request
            BloodRequest bloodRequest = new BloodRequest();
            bloodRequest.setRequester(requester);
            bloodRequest.setBloodType(bloodType);
            bloodRequest.setQuantity(quantity);
            bloodRequest.setStatus("Pending");
            
            boolean success = bloodRequestDAO.addBloodRequest(bloodRequest);
            
            if (success) {
                request.getSession().setAttribute("message", "Blood request added successfully!");
            } else {
                request.getSession().setAttribute("error", "Failed to add blood request.");
            }
        } else {
            request.getSession().setAttribute("error", "Failed to register requester.");
        }
        
        response.sendRedirect(request.getContextPath() + "/request");
    }
    
    private void approveRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        boolean success = bloodRequestDAO.updateBloodRequestStatus(id, "Approved");
        
        if (success) {
            request.getSession().setAttribute("message", "Blood request approved successfully!");
        } else {
            request.getSession().setAttribute("error", "Failed to approve blood request.");
        }
        
        response.sendRedirect(request.getContextPath() + "/request");
    }
    
    private void rejectRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        boolean success = bloodRequestDAO.updateBloodRequestStatus(id, "Rejected");
        
        if (success) {
            request.getSession().setAttribute("message", "Blood request rejected.");
        } else {
            request.getSession().setAttribute("error", "Failed to reject blood request.");
        }
        
        response.sendRedirect(request.getContextPath() + "/request");
    }
    
    private void fulfillRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        boolean success = bloodRequestDAO.updateBloodRequestStatus(id, "Fulfilled");
        
        if (success) {
            request.getSession().setAttribute("message", "Blood request fulfilled successfully!");
        } else {
            request.getSession().setAttribute("error", "Failed to fulfill blood request. Please check blood stock availability.");
        }
        
        response.sendRedirect(request.getContextPath() + "/request");
    }
}