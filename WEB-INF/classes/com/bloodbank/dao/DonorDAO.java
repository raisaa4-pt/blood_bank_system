// DonorDAO.java
package com.bloodbank.dao;

import com.bloodbank.beans.Donor;
import com.bloodbank.beans.BloodType;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DonorDAO {
    
    private BloodTypeDAO bloodTypeDAO = new BloodTypeDAO();
    
    public List<Donor> getAllDonors() {
        List<Donor> donors = new ArrayList<>();
        String query = "SELECT d.*, bt.blood_type, bt.rh_type FROM donors d " +
                      "JOIN blood_types bt ON d.blood_type_id = bt.id";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Donor donor = new Donor();
                donor.setId(rs.getInt("id"));
                donor.setName(rs.getString("name"));
                donor.setAge(rs.getInt("age"));
                
                BloodType bloodType = new BloodType();
                bloodType.setId(rs.getInt("blood_type_id"));
                bloodType.setBloodType(rs.getString("blood_type"));
                bloodType.setRhType(rs.getString("rh_type"));
                donor.setBloodType(bloodType);
                
                donor.setGender(rs.getString("gender"));
                donor.setPhoneNumber(rs.getString("phone_number"));
                donor.setRegistrationDate(rs.getTimestamp("registration_date"));
                donor.setStatus(rs.getString("status"));
                
                donors.add(donor);
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        return donors;
    }
    
    public List<Donor> getDonorsByBloodType(int bloodTypeId) {
        List<Donor> donors = new ArrayList<>();
        String query = "SELECT d.*, bt.blood_type, bt.rh_type FROM donors d " +
                      "JOIN blood_types bt ON d.blood_type_id = bt.id " +
                      "WHERE d.blood_type_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setInt(1, bloodTypeId);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Donor donor = new Donor();
                    donor.setId(rs.getInt("id"));
                    donor.setName(rs.getString("name"));
                    donor.setAge(rs.getInt("age"));
                    
                    BloodType bloodType = new BloodType();
                    bloodType.setId(rs.getInt("blood_type_id"));
                    bloodType.setBloodType(rs.getString("blood_type"));
                    bloodType.setRhType(rs.getString("rh_type"));
                    donor.setBloodType(bloodType);
                    
                    donor.setGender(rs.getString("gender"));
                    donor.setPhoneNumber(rs.getString("phone_number"));
                    donor.setRegistrationDate(rs.getTimestamp("registration_date"));
                    donor.setStatus(rs.getString("status"));
                    
                    donors.add(donor);
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        return donors;
    }
    
    public Donor getDonorById(int id) {
        String query = "SELECT d.*, bt.blood_type, bt.rh_type FROM donors d " +
                      "JOIN blood_types bt ON d.blood_type_id = bt.id " +
                      "WHERE d.id = ?";
        Donor donor = null;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setInt(1, id);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    donor = new Donor();
                    donor.setId(rs.getInt("id"));
                    donor.setName(rs.getString("name"));
                    donor.setAge(rs.getInt("age"));
                    
                    BloodType bloodType = new BloodType();
                    bloodType.setId(rs.getInt("blood_type_id"));
                    bloodType.setBloodType(rs.getString("blood_type"));
                    bloodType.setRhType(rs.getString("rh_type"));
                    donor.setBloodType(bloodType);
                    
                    donor.setGender(rs.getString("gender"));
                    donor.setPhoneNumber(rs.getString("phone_number"));
                    donor.setRegistrationDate(rs.getTimestamp("registration_date"));
                    donor.setStatus(rs.getString("status"));
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        return donor;
    }
    
    public boolean addDonor(Donor donor) {
        String query = "INSERT INTO donors (name, age, blood_type_id, gender, phone_number, status) " +
                      "VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setString(1, donor.getName());
            ps.setInt(2, donor.getAge());
            ps.setInt(3, donor.getBloodType().getId());
            ps.setString(4, donor.getGender());
            ps.setString(5, donor.getPhoneNumber());
            ps.setString(6, donor.getStatus());
            
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean updateDonor(Donor donor) {
        String query = "UPDATE donors SET name = ?, age = ?, blood_type_id = ?, " +
                      "gender = ?, phone_number = ?, status = ? WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setString(1, donor.getName());
            ps.setInt(2, donor.getAge());
            ps.setInt(3, donor.getBloodType().getId());
            ps.setString(4, donor.getGender());
            ps.setString(5, donor.getPhoneNumber());
            ps.setString(6, donor.getStatus());
            ps.setInt(7, donor.getId());
            
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean deleteDonor(int id) {
        String query = "UPDATE donors SET status = 'Deceased' WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setInt(1, id);
            
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean logDonation(int donorId, int quantity) {
        String query = "INSERT INTO donations (donor_id, quantity) VALUES (?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setInt(1, donorId);
            ps.setInt(2, quantity);
            
            int rowsAffected = ps.executeUpdate();
            
            if (rowsAffected > 0) {
                // Update blood stock
                Donor donor = getDonorById(donorId);
                if (donor != null) {
                    BloodStockDAO bloodStockDAO = new BloodStockDAO();
                    return bloodStockDAO.increaseStock(donor.getBloodType().getId(), quantity);
                }
            }
            
            return false;
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public int countDonorsByBloodType(int bloodTypeId) {
        String query = "SELECT COUNT(*) FROM donors WHERE blood_type_id = ? AND status = 'Active'";
        int count = 0;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setInt(1, bloodTypeId);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    count = rs.getInt(1);
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        return count;
    }
    
    public int countTotalDonors() {
        String query = "SELECT COUNT(*) FROM donors WHERE status = 'Active'";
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
