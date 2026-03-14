package com.bloodbank.dao;

import com.bloodbank.beans.BloodRequest;
import com.bloodbank.beans.Requester;
import com.bloodbank.beans.BloodType;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BloodRequestDAO {
    
    private RequesterDAO requesterDAO = new RequesterDAO();
    private BloodTypeDAO bloodTypeDAO = new BloodTypeDAO();
    private BloodStockDAO bloodStockDAO = new BloodStockDAO();
    
    public List<BloodRequest> getAllBloodRequests() {
        List<BloodRequest> requests = new ArrayList<>();
        String query = "SELECT br.*, bt.blood_type, bt.rh_type FROM blood_requests br " +
                      "JOIN blood_types bt ON br.blood_type_id = bt.id " +
                      "ORDER BY br.request_date DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                BloodRequest request = new BloodRequest();
                request.setId(rs.getInt("id"));
                
                Requester requester = requesterDAO.getRequesterById(rs.getInt("requester_id"));
                request.setRequester(requester);
                
                BloodType bloodType = new BloodType();
                bloodType.setId(rs.getInt("blood_type_id"));
                bloodType.setBloodType(rs.getString("blood_type"));
                bloodType.setRhType(rs.getString("rh_type"));
                request.setBloodType(bloodType);
                
                request.setQuantity(rs.getInt("quantity"));
                request.setRequestDate(rs.getTimestamp("request_date"));
                request.setStatus(rs.getString("status"));
                
                requests.add(request);
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        return requests;
    }
    
    public List<BloodRequest> getBloodRequestsByBloodType(int bloodTypeId) {
        List<BloodRequest> requests = new ArrayList<>();
        String query = "SELECT br.*, bt.blood_type, bt.rh_type FROM blood_requests br " +
                      "JOIN blood_types bt ON br.blood_type_id = bt.id " +
                      "WHERE br.blood_type_id = ? " +
                      "ORDER BY br.request_date DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setInt(1, bloodTypeId);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    BloodRequest request = new BloodRequest();
                    request.setId(rs.getInt("id"));
                    
                    Requester requester = requesterDAO.getRequesterById(rs.getInt("requester_id"));
                    request.setRequester(requester);
                    
                    BloodType bloodType = new BloodType();
                    bloodType.setId(rs.getInt("blood_type_id"));
                    bloodType.setBloodType(rs.getString("blood_type"));
                    bloodType.setRhType(rs.getString("rh_type"));
                    request.setBloodType(bloodType);
                    
                    request.setQuantity(rs.getInt("quantity"));
                    request.setRequestDate(rs.getTimestamp("request_date"));
                    request.setStatus(rs.getString("status"));
                    
                    requests.add(request);
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        return requests;
    }
    
    public List<BloodRequest> getBloodRequestsByDate(Date startDate, Date endDate) {
        List<BloodRequest> requests = new ArrayList<>();
        String query = "SELECT br.*, bt.blood_type, bt.rh_type FROM blood_requests br " +
                      "JOIN blood_types bt ON br.blood_type_id = bt.id " +
                      "WHERE br.request_date BETWEEN ? AND ? " +
                      "ORDER BY br.request_date DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setDate(1, startDate);
            ps.setDate(2, endDate);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    BloodRequest request = new BloodRequest();
                    request.setId(rs.getInt("id"));
                    
                    Requester requester = requesterDAO.getRequesterById(rs.getInt("requester_id"));
                    request.setRequester(requester);
                    
                    BloodType bloodType = new BloodType();
                    bloodType.setId(rs.getInt("blood_type_id"));
                    bloodType.setBloodType(rs.getString("blood_type"));
                    bloodType.setRhType(rs.getString("rh_type"));
                    request.setBloodType(bloodType);
                    
                    request.setQuantity(rs.getInt("quantity"));
                    request.setRequestDate(rs.getTimestamp("request_date"));
                    request.setStatus(rs.getString("status"));
                    
                    requests.add(request);
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        return requests;
    }
    
    public BloodRequest getBloodRequestById(int id) {
        String query = "SELECT br.*, bt.blood_type, bt.rh_type FROM blood_requests br " +
                      "JOIN blood_types bt ON br.blood_type_id = bt.id " +
                      "WHERE br.id = ?";
        BloodRequest request = null;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setInt(1, id);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    request = new BloodRequest();
                    request.setId(rs.getInt("id"));
                    
                    Requester requester = requesterDAO.getRequesterById(rs.getInt("requester_id"));
                    request.setRequester(requester);
                    
                    BloodType bloodType = new BloodType();
                    bloodType.setId(rs.getInt("blood_type_id"));
                    bloodType.setBloodType(rs.getString("blood_type"));
                    bloodType.setRhType(rs.getString("rh_type"));
                    request.setBloodType(bloodType);
                    
                    request.setQuantity(rs.getInt("quantity"));
                    request.setRequestDate(rs.getTimestamp("request_date"));
                    request.setStatus(rs.getString("status"));
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        return request;
    }
    
    public boolean addBloodRequest(BloodRequest request) {
        String query = "INSERT INTO blood_requests (requester_id, blood_type_id, quantity, status) " +
                      "VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setInt(1, request.getRequester().getId());
            ps.setInt(2, request.getBloodType().getId());
            ps.setInt(3, request.getQuantity());
            ps.setString(4, request.getStatus());
            
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean updateBloodRequestStatus(int id, String status) {
        String query = "UPDATE blood_requests SET status = ? WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setString(1, status);
            ps.setInt(2, id);
            
            int rowsAffected = ps.executeUpdate();
            
            // If the status is "Fulfilled", reduce the blood stock
            if (rowsAffected > 0 && "Fulfilled".equals(status)) {
                BloodRequest request = getBloodRequestById(id);
                if (request != null) {
                    bloodStockDAO.decreaseStock(request.getBloodType().getId(), request.getQuantity());
                }
            }
            
            return rowsAffected > 0;
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public int countTotalRequests() {
        String query = "SELECT COUNT(*) FROM blood_requests";
        int count = 0;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            
            if (rs.next()) {
                count = rs.getInt(1);
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        return count;
    }
    
    public int countPendingRequests() {
        String query = "SELECT COUNT(*) FROM blood_requests WHERE status = 'Pending'";
        int count = 0;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            
            if (rs.next()) {
                count = rs.getInt(1);
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        return count;
    }
    
    public int countFulfilledRequests() {
        String query = "SELECT COUNT(*) FROM blood_requests WHERE status = 'Fulfilled'";
        int count = 0;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            
            if (rs.next()) {
                count = rs.getInt(1);
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        return count;
    }
}