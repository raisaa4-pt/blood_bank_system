package com.bloodbank.controllers;

import com.bloodbank.beans.BloodRequest;
import com.bloodbank.beans.BloodStock;
import com.bloodbank.dao.BloodRequestDAO;
import com.bloodbank.dao.BloodStockDAO;
import com.bloodbank.dao.DonorDAO;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/dashboard")
public class DashboardController extends HttpServlet {
    
    private DonorDAO donorDAO;
    private BloodStockDAO bloodStockDAO;
    private BloodRequestDAO bloodRequestDAO;
    
    @Override
    public void init() {
        donorDAO = new DonorDAO();
        bloodStockDAO = new BloodStockDAO();
        bloodRequestDAO = new BloodRequestDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Check if user is logged in
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("isLoggedIn") == null) {
            response.sendRedirect(request.getContextPath() + "/");
            return;
        }
        
        // Get dashboard data
        int totalDonors = donorDAO.countTotalDonors();
        int totalBloodBags = bloodStockDAO.getTotalBloodBags();
        int pendingRequests = bloodRequestDAO.countPendingRequests();
        int fulfilledRequests = bloodRequestDAO.countFulfilledRequests();
        
        List<BloodStock> stocks = bloodStockDAO.getAllBloodStocks();
        List<BloodRequest> recentRequests = bloodRequestDAO.getAllBloodRequests();
        
        // Set attributes
        request.setAttribute("totalDonors", totalDonors);
        request.setAttribute("totalBloodBags", totalBloodBags);
        request.setAttribute("pendingRequests", pendingRequests);
        request.setAttribute("fulfilledRequests", fulfilledRequests);
        request.setAttribute("stocks", stocks);
        request.setAttribute("recentRequests", recentRequests);
        
        // Forward to dashboard page
        request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
    }
}