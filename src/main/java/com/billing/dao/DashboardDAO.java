package com.billing.dao;

import com.billing.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class DashboardDAO {

    public Map<String, Object> getStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("products", getNumber("SELECT COUNT(*) FROM products"));
        stats.put("customers", getNumber("SELECT COUNT(*) FROM customers"));
        stats.put("invoices", getNumber("SELECT COUNT(*) FROM invoices"));
        stats.put("sales", getNumber("SELECT COALESCE(SUM(total_amount), 0) FROM invoices"));
        return stats;
    }

    private double getNumber(String sql) {
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}