// BloodStockDAO.java
package com.bloodbank.dao;

import com.bloodbank.beans.BloodStock;
import com.bloodbank.beans.BloodType;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BloodStockDAO {
    
    private BloodTypeDAO bloodTypeDAO = new BloodTypeDAO();
    
    public List<BloodStock> getAllBloodStocks() {
        List<BloodStock> stocks = new ArrayList<>();
        String query = "SELECT bs.*, bt.blood_type, bt.rh_type FROM blood_stock bs " +
                      "JOIN blood_types bt ON bs.blood_type_id = bt.id";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                BloodStock stock = new BloodStock();
                stock.setId(rs.getInt("id"));
                
                BloodType bloodType = new BloodType();
                bloodType.setId(rs.getInt("blood_type_id"));
                bloodType.setBloodType(rs.getString("blood_type"));
                bloodType.setRhType(rs.getString("rh_type"));
                stock.setBloodType(bloodType);
                
                stock.setQuantity(rs.getInt("quantity"));
                stock.setMinQuantity(rs.getInt("min_quantity"));
                stock.setLastUpdated(rs.getTimestamp("last_updated"));
                
                stocks.add(stock);
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        return stocks;
    }
    
    public BloodStock getBloodStockByTypeId(int bloodTypeId) {
        String query = "SELECT bs.*, bt.blood_type, bt.rh_type FROM blood_stock bs " +
                      "JOIN blood_types bt ON bs.blood_type_id = bt.id " +
                      "WHERE bs.blood_type_id = ?";
        BloodStock stock = null;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setInt(1, bloodTypeId);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    stock = new BloodStock();
                    stock.setId(rs.getInt("id"));
                    
                    BloodType bloodType = new BloodType();
                    bloodType.setId(rs.getInt("blood_type_id"));
                    bloodType.setBloodType(rs.getString("blood_type"));
                    bloodType.setRhType(rs.getString("rh_type"));
                    stock.setBloodType(bloodType);
                    
                    stock.setQuantity(rs.getInt("quantity"));
                    stock.setMinQuantity(rs.getInt("min_quantity"));
                    stock.setLastUpdated(rs.getTimestamp("last_updated"));
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        return stock;
    }
    
    public boolean increaseStock(int bloodTypeId, int quantity) {
        String query = "UPDATE blood_stock SET quantity = quantity + ? WHERE blood_type_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setInt(1, quantity);
            ps.setInt(2, bloodTypeId);
            
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean decreaseStock(int bloodTypeId, int quantity) {
        // First check if we have enough stock
        BloodStock stock = getBloodStockByTypeId(bloodTypeId);
        
        if (stock == null || stock.getQuantity() < quantity) {
            return false;
        }
        
        String query = "UPDATE blood_stock SET quantity = quantity - ? WHERE blood_type_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setInt(1, quantity);
            ps.setInt(2, bloodTypeId);
            
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean updateMinQuantity(int bloodTypeId, int minQuantity) {
        String query = "UPDATE blood_stock SET min_quantity = ? WHERE blood_type_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setInt(1, minQuantity);
            ps.setInt(2, bloodTypeId);
            
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public List<BloodStock> getLowStockBloodTypes() {
        List<BloodStock> lowStocks = new ArrayList<>();
        String query = "SELECT bs.*, bt.blood_type, bt.rh_type FROM blood_stock bs " +
                      "JOIN blood_types bt ON bs.blood_type_id = bt.id " +
                      "WHERE bs.quantity < bs.min_quantity";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                BloodStock stock = new BloodStock();
                stock.setId(rs.getInt("id"));
                
                BloodType bloodType = new BloodType();
                bloodType.setId(rs.getInt("blood_type_id"));
                bloodType.setBloodType(rs.getString("blood_type"));
                bloodType.setRhType(rs.getString("rh_type"));
                stock.setBloodType(bloodType);
                
                stock.setQuantity(rs.getInt("quantity"));
                stock.setMinQuantity(rs.getInt("min_quantity"));
                stock.setLastUpdated(rs.getTimestamp("last_updated"));
                
                lowStocks.add(stock);
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        return lowStocks;
    }
    
    public int getTotalBloodBags() {
        String query = "SELECT SUM(quantity) FROM blood_stock";
        int total = 0;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            
            if (rs.next()) {
                total = rs.getInt(1);
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        return total;
    }
}