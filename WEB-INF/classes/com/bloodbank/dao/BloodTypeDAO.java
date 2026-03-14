// BloodTypeDAO.java
package com.bloodbank.dao;

import com.bloodbank.beans.BloodType;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BloodTypeDAO {
    
    public List<BloodType> getAllBloodTypes() {
        List<BloodType> bloodTypes = new ArrayList<>();
        String query = "SELECT * FROM blood_types";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                BloodType bloodType = new BloodType();
                bloodType.setId(rs.getInt("id"));
                bloodType.setBloodType(rs.getString("blood_type"));
                bloodType.setRhType(rs.getString("rh_type"));
                bloodTypes.add(bloodType);
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        return bloodTypes;
    }
    
    public BloodType getBloodTypeById(int id) {
        String query = "SELECT * FROM blood_types WHERE id = ?";
        BloodType bloodType = null;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    bloodType = new BloodType();
                    bloodType.setId(rs.getInt("id"));
                    bloodType.setBloodType(rs.getString("blood_type"));
                    bloodType.setRhType(rs.getString("rh_type"));
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        return bloodType;
    }
    
    public int getBloodTypeIdByTypeAndRh(String bloodType, String rhType) {
        String query = "SELECT id FROM blood_types WHERE blood_type = ? AND rh_type = ?";
        int id = -1;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setString(1, bloodType);
            ps.setString(2, rhType);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    id = rs.getInt("id");
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        return id;
    }
}