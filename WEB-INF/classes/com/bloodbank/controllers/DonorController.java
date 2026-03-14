package com.bloodbank.controllers;

import com.bloodbank.beans.BloodType;
import com.bloodbank.beans.Donor;
import com.bloodbank.dao.BloodTypeDAO;
import com.bloodbank.dao.DonorDAO;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/donor/*")
public class DonorController extends HttpServlet {
    
    private DonorDAO donorDAO;
    private BloodTypeDAO bloodTypeDAO;
    
    @Override
    public void init() {
        donorDAO = new DonorDAO();
        bloodTypeDAO = new BloodTypeDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo == null || pathInfo.equals("/")) {
            // List all donors
            listDonors(request, response);
        } else if (pathInfo.equals("/add")) {
            // Show add donor form
            showAddForm(request, response);
        } else if (pathInfo.equals("/edit")) {
            // Show edit donor form
            showEditForm(request, response);
        } else if (pathInfo.equals("/delete")) {
            // Delete donor (mark as deceased)
            deleteDonor(request, response);
        } else if (pathInfo.equals("/donate")) {
            // Show donation form
            showDonationForm(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo == null || pathInfo.equals("/")) {
            // List all donors (with filters)
            listDonors(request, response);
        } else if (pathInfo.equals("/add")) {
            // Add new donor
            addDonor(request, response);
        } else if (pathInfo.equals("/edit")) {
            // Update donor
            updateDonor(request, response);
        } else if (pathInfo.equals("/donate")) {
            // Process donation
            processDonation(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
    
    private void listDonors(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String bloodTypeId = request.getParameter("bloodTypeId");
        List<Donor> donors;
        
        if (bloodTypeId != null && !bloodTypeId.isEmpty()) {
            donors = donorDAO.getDonorsByBloodType(Integer.parseInt(bloodTypeId));
        } else {
            donors = donorDAO.getAllDonors();
        }
        
        List<BloodType> bloodTypes = bloodTypeDAO.getAllBloodTypes();
        
        request.setAttribute("donors", donors);
        request.setAttribute("bloodTypes", bloodTypes);
        request.getRequestDispatcher("/donors/list.jsp").forward(request, response);
    }
    
    private void showAddForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<BloodType> bloodTypes = bloodTypeDAO.getAllBloodTypes();
        request.setAttribute("bloodTypes", bloodTypes);
        request.getRequestDispatcher("/donors/add.jsp").forward(request, response);
    }
    
    private void addDonor(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String name = request.getParameter("name");
        int age = Integer.parseInt(request.getParameter("age"));
        int bloodTypeId = Integer.parseInt(request.getParameter("bloodTypeId"));
        String gender = request.getParameter("gender");
        String phoneNumber = request.getParameter("phoneNumber");
        
        Donor donor = new Donor();
        donor.setName(name);
        donor.setAge(age);
        
        BloodType bloodType = bloodTypeDAO.getBloodTypeById(bloodTypeId);
        donor.setBloodType(bloodType);
        
        donor.setGender(gender);
        donor.setPhoneNumber(phoneNumber);
        donor.setStatus("Active");
        
        boolean success = donorDAO.addDonor(donor);
        
        if (success) {
            request.getSession().setAttribute("message", "Donor added successfully!");
        } else {
            request.getSession().setAttribute("error", "Failed to add donor.");
        }
        
        response.sendRedirect(request.getContextPath() + "/donor");
    }
    
    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        Donor donor = donorDAO.getDonorById(id);
        
        if (donor == null) {
            request.getSession().setAttribute("error", "Donor not found.");
            response.sendRedirect(request.getContextPath() + "/donor");
            return;
        }
        
        List<BloodType> bloodTypes = bloodTypeDAO.getAllBloodTypes();
        
        request.setAttribute("donor", donor);
        request.setAttribute("bloodTypes", bloodTypes);
        request.getRequestDispatcher("/donors/edit.jsp").forward(request, response);
    }
    
    private void updateDonor(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        int age = Integer.parseInt(request.getParameter("age"));
        int bloodTypeId = Integer.parseInt(request.getParameter("bloodTypeId"));
        String gender = request.getParameter("gender");
        String phoneNumber = request.getParameter("phoneNumber");
        String status = request.getParameter("status");
        
        Donor donor = new Donor();
        donor.setId(id);
        donor.setName(name);
        donor.setAge(age);
        
        BloodType bloodType = bloodTypeDAO.getBloodTypeById(bloodTypeId);
        donor.setBloodType(bloodType);
        
        donor.setGender(gender);
        donor.setPhoneNumber(phoneNumber);
        donor.setStatus(status);
        
        boolean success = donorDAO.updateDonor(donor);
        
        if (success) {
            request.getSession().setAttribute("message", "Donor updated successfully!");
        } else {
            request.getSession().setAttribute("error", "Failed to update donor.");
        }
        
        response.sendRedirect(request.getContextPath() + "/donor");
    }
    
    private void deleteDonor(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        boolean success = donorDAO.deleteDonor(id);
        
        if (success) {
            request.getSession().setAttribute("message", "Donor marked as deceased.");
        } else {
            request.getSession().setAttribute("error", "Failed to update donor status.");
        }
        
        response.sendRedirect(request.getContextPath() + "/donor");
    }
    
    private void showDonationForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        Donor donor = donorDAO.getDonorById(id);
        
        if (donor == null) {
            request.getSession().setAttribute("error", "Donor not found.");
            response.sendRedirect(request.getContextPath() + "/donor");
            return;
        }
        
        request.setAttribute("donor", donor);
        request.getRequestDispatcher("/donors/donate.jsp").forward(request, response);
    }
    
    private void processDonation(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        
        boolean success = donorDAO.logDonation(id, quantity);
        
        if (success) {
            request.getSession().setAttribute("message", "Blood donation recorded successfully!");
        } else {
            request.getSession().setAttribute("error", "Failed to record blood donation.");
        }
        
        response.sendRedirect(request.getContextPath() + "/donor");
    }
}