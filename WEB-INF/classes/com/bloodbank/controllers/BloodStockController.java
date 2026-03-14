// BloodStockController.java
package com.bloodbank.controllers;

import com.bloodbank.beans.BloodStock;
import com.bloodbank.beans.BloodType;
import com.bloodbank.dao.BloodStockDAO;
import com.bloodbank.dao.BloodTypeDAO;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/stock/*")
public class BloodStockController extends HttpServlet {
    
    private BloodStockDAO bloodStockDAO;
    private BloodTypeDAO bloodTypeDAO;
    
    @Override
    public void init() {
        bloodStockDAO = new BloodStockDAO();
        bloodTypeDAO = new BloodTypeDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo == null || pathInfo.equals("/") || pathInfo.equals("/view")) {
            // View all blood stock
            viewBloodStock(request, response);
        } else if (pathInfo.equals("/update")) {
            // Show update form for minimum quantity
            showUpdateForm(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo != null && pathInfo.equals("/update")) {
            // Update minimum quantity
            updateMinQuantity(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
    
    private void viewBloodStock(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<BloodStock> stocks = bloodStockDAO.getAllBloodStocks();
        int totalBloodBags = bloodStockDAO.getTotalBloodBags();
        List<BloodStock> lowStocks = bloodStockDAO.getLowStockBloodTypes();
        
        request.setAttribute("stocks", stocks);
        request.setAttribute("totalBloodBags", totalBloodBags);
        request.setAttribute("lowStocks", lowStocks);
        request.getRequestDispatcher("/stock/view.jsp").forward(request, response);
    }
    
    private void showUpdateForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        BloodStock stock = bloodStockDAO.getBloodStockByTypeId(id);
        
        if (stock == null) {
            request.getSession().setAttribute("error", "Blood stock not found.");
            response.sendRedirect(request.getContextPath() + "/stock");
            return;
        }
        
        request.setAttribute("stock", stock);
        request.getRequestDispatcher("/stock/update.jsp").forward(request, response);
    }
    
    private void updateMinQuantity(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        int minQuantity = Integer.parseInt(request.getParameter("minQuantity"));
        
        boolean success = bloodStockDAO.updateMinQuantity(id, minQuantity);
        
        if (success) {
            request.getSession().setAttribute("message", "Minimum quantity updated successfully!");
        } else {
            request.getSession().setAttribute("error", "Failed to update minimum quantity.");
        }
        
        response.sendRedirect(request.getContextPath() + "/stock");
    }
}