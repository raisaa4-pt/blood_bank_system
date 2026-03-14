package com.bloodbank.dao;

import com.bloodbank.beans.Requester;
import com.bloodbank.beans.BloodType;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RequesterDAO {
    
    private BloodTypeDAO bloodTypeDAO = new BloodTypeDAO();
    
    public List<Requester> getAllRequesters() {
        List<Requester> requesters = new ArrayList<>();
        String query = "SELECT r.*, bt.blood_type, bt.rh_type FROM requesters r " +
                      "JOIN blood_types bt ON r.blood_type_id = bt.id";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Requester requester = new Requester();
                requester.setId(rs.getInt("id"));
                requester.setName(rs.getString("name"));
                
                BloodType bloodType = new BloodType();
                bloodType.setId(rs.getInt("blood_type_id"));
                bloodType.setBloodType(rs.getString("blood_type"));
                bloodType.setRhType(rs.getString("rh_type"));
                requester.setBloodType(bloodType);
                
                requester.setPhoneNumber(rs.getString("phone_number"));
                requester.setRegistrationDate(rs.getTimestamp("registration_date"));
                
                requesters.add(requester);
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        return requesters;
    }
    
    public Requester getRequesterById(int id) {
        String query = "SELECT r.*, bt.blood_type, bt.rh_type FROM requesters r " +
                      "JOIN blood_types bt ON r.blood_type_id = bt.id " +
                      "WHERE r.id = ?";
        Requester requester = null;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setInt(1, id);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    requester = new Requester();
                    requester.setId(rs.getInt("id"));
                    requester.setName(rs.getString("name"));
                    
                    BloodType bloodType = new BloodType();
                    bloodType.setId(rs.getInt("blood_type_id"));
                    bloodType.setBloodType(rs.getString("blood_type"));
                    bloodType.setRhType(rs.getString("rh_type"));
                    requester.setBloodType(bloodType);
                    
                    requester.setPhoneNumber(rs.getString("phone_number"));
                    requester.setRegistrationDate(rs.getTimestamp("registration_date"));
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        return requester;
    }
    
    public int addRequester(Requester requester) {
        String query = "INSERT INTO requesters (name, blood_type_id, phone_number) " +
                      "VALUES (?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            
            ps.setString(1, requester.getName());
            ps.setInt(2, requester.getBloodType().getId());
            ps.setString(3, requester.getPhoneNumber());
            
            int rowsAffected = ps.executeUpdate();
            
            if (rowsAffected > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        return -1;
    }
    
    public boolean updateRequester(Requester requester) {
        String query = "UPDATE requesters SET name = ?, blood_type_id = ?, phone_number = ? " +
                      "WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setString(1, requester.getName());
            ps.setInt(2, requester.getBloodType().getId());
            ps.setString(3, requester.getPhoneNumber());
            ps.setInt(4, requester.getId());
            
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
}
