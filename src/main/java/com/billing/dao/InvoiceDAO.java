package com.billing.dao;

import com.billing.model.Invoice;
import com.billing.model.InvoiceItem;
import com.billing.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class InvoiceDAO {

    /*
     * Invoice save karna = 3 kaam ek saath:
     *   1) invoices table mein bill ki main row
     *   2) invoice_items table mein har product ki row
     *   3) products table mein stock kam karna
     * Teeno ek TRANSACTION mein hain. Koi bhi kaam fail hua to rollback (kuch bhi save nahi hota).
     */
    public int saveInvoice(Invoice inv) throws SQLException {
        Connection con = null;
        try {
            con = DBUtil.getConnection();
            con.setAutoCommit(false);          // transaction shuru

            int invoiceId;
            String sqlInvoice = "INSERT INTO invoices (customer_id, subtotal, discount, gst, total_amount) "
                    + "VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(sqlInvoice, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, inv.getCustomerId());
                ps.setDouble(2, inv.getSubtotal());
                ps.setDouble(3, inv.getDiscount());
                ps.setDouble(4, inv.getGst());
                ps.setDouble(5, inv.getTotalAmount());
                ps.executeUpdate();

                try (ResultSet keys = ps.getGeneratedKeys()) {
                    keys.next();
                    invoiceId = keys.getInt("id");
                }
            }

            String sqlItem = "INSERT INTO invoice_items (invoice_id, product_id, quantity, price, line_total) "
                    + "VALUES (?, ?, ?, ?, ?)";
            String sqlStock = "UPDATE products SET stock = stock - ? WHERE id = ? AND stock >= ?";

            try (PreparedStatement psItem = con.prepareStatement(sqlItem);
                 PreparedStatement psStock = con.prepareStatement(sqlStock)) {

                for (InvoiceItem it : inv.getItems()) {
                    psItem.setInt(1, invoiceId);
                    psItem.setInt(2, it.getProductId());
                    psItem.setInt(3, it.getQuantity());
                    psItem.setDouble(4, it.getPrice());
                    psItem.setDouble(5, it.getLineTotal());
                    psItem.executeUpdate();

                    psStock.setInt(1, it.getQuantity());
                    psStock.setInt(2, it.getProductId());
                    psStock.setInt(3, it.getQuantity());
                    int updated = psStock.executeUpdate();
                    if (updated == 0) {
                        throw new SQLException("Not enough stock for " + it.getProductName());
                    }
                }
            }

            con.commit();                      // sab sahi raha, ab permanent save
            return invoiceId;

        } catch (SQLException e) {
            if (con != null) {
                try {
                    con.rollback();            // kuch galat hua, sab undo
                } catch (SQLException ignore) {
                }
            }
            throw e;
        } finally {
            if (con != null) {
                try {
                    con.setAutoCommit(true);
                    con.close();
                } catch (SQLException ignore) {
                }
            }
        }
    }

    // Ek invoice (customer aur items ke saath), print page ke liye
    public Invoice getInvoiceById(int id) {
        String sql = "SELECT i.*, c.name AS customer_name, c.phone AS customer_phone, c.address AS customer_address "
                + "FROM invoices i JOIN customers c ON i.customer_id = c.id WHERE i.id = ?";
        String sqlItems = "SELECT ii.*, p.name AS product_name "
                + "FROM invoice_items ii JOIN products p ON ii.product_id = p.id "
                + "WHERE ii.invoice_id = ? ORDER BY ii.id";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) {
                return null;
            }

            Invoice inv = new Invoice();
            inv.setId(rs.getInt("id"));
            inv.setCustomerId(rs.getInt("customer_id"));
            inv.setCustomerName(rs.getString("customer_name"));
            inv.setCustomerPhone(rs.getString("customer_phone"));
            inv.setCustomerAddress(rs.getString("customer_address"));
            inv.setInvoiceDate(rs.getTimestamp("invoice_date"));
            inv.setSubtotal(rs.getDouble("subtotal"));
            inv.setDiscount(rs.getDouble("discount"));
            inv.setGst(rs.getDouble("gst"));
            inv.setTotalAmount(rs.getDouble("total_amount"));

            try (PreparedStatement psItems = con.prepareStatement(sqlItems)) {
                psItems.setInt(1, id);
                ResultSet rsItems = psItems.executeQuery();
                List<InvoiceItem> items = new ArrayList<>();
                while (rsItems.next()) {
                    InvoiceItem it = new InvoiceItem();
                    it.setId(rsItems.getInt("id"));
                    it.setInvoiceId(rsItems.getInt("invoice_id"));
                    it.setProductId(rsItems.getInt("product_id"));
                    it.setProductName(rsItems.getString("product_name"));
                    it.setQuantity(rsItems.getInt("quantity"));
                    it.setPrice(rsItems.getDouble("price"));
                    it.setLineTotal(rsItems.getDouble("line_total"));
                    items.add(it);
                }
                inv.setItems(items);
            }
            return inv;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Dashboard ke liye last 5 invoices
    public List<Invoice> getRecentInvoices() {
        List<Invoice> list = new ArrayList<>();
        String sql = "SELECT i.id, i.invoice_date, i.total_amount, c.name AS customer_name "
                + "FROM invoices i JOIN customers c ON i.customer_id = c.id "
                + "ORDER BY i.id DESC LIMIT 5";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Invoice inv = new Invoice();
                inv.setId(rs.getInt("id"));
                inv.setInvoiceDate(rs.getTimestamp("invoice_date"));
                inv.setTotalAmount(rs.getDouble("total_amount"));
                inv.setCustomerName(rs.getString("customer_name"));
                list.add(inv);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
