package com.billing.service;

import com.billing.dao.InvoiceDAO;
import com.billing.dao.ProductDAO;
import com.billing.model.Invoice;
import com.billing.model.InvoiceItem;
import com.billing.model.Product;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BillingService {

    private ProductDAO productDAO = new ProductDAO();
    private InvoiceDAO invoiceDAO = new InvoiceDAO();

    /*
     * Bill ki calculation:
     *   subtotal = har product ka (price x quantity) ka jod
     *   discount = subtotal x discount% / 100
     *   taxable  = subtotal - discount
     *   gst      = taxable x gst% / 100
     *   total    = taxable + gst
     * Price hamesha database se lete hain (browser se nahi), taaki koi price badal na sake.
     */
    public int createInvoice(int customerId, String[] productIds, String[] quantities,
                             double discountPct, double gstPct) throws SQLException {

        if (productIds == null || productIds.length == 0) {
            throw new IllegalArgumentException("Add at least one product.");
        }
        if (discountPct < 0 || discountPct > 100 || gstPct < 0 || gstPct > 100) {
            throw new IllegalArgumentException("Discount and GST must be between 0 and 100.");
        }

        List<InvoiceItem> items = new ArrayList<>();
        double subtotal = 0;

        for (int i = 0; i < productIds.length; i++) {
            if (productIds[i] == null || productIds[i].isEmpty()) {
                continue;
            }
            int productId = Integer.parseInt(productIds[i]);
            int qty = Integer.parseInt(quantities[i]);

            if (qty <= 0) {
                throw new IllegalArgumentException("Quantity must be at least 1.");
            }

            Product p = productDAO.getProductById(productId);
            if (p == null) {
                throw new IllegalArgumentException("Selected product was not found.");
            }
            if (qty > p.getStock()) {
                throw new IllegalArgumentException("Not enough stock for " + p.getName()
                        + " (available: " + p.getStock() + ").");
            }

            InvoiceItem item = new InvoiceItem();
            item.setProductId(p.getId());
            item.setProductName(p.getName());
            item.setQuantity(qty);
            item.setPrice(p.getPrice());
            item.setLineTotal(round(p.getPrice() * qty));
            items.add(item);

            subtotal += item.getLineTotal();
        }

        if (items.isEmpty()) {
            throw new IllegalArgumentException("Add at least one product.");
        }

        subtotal = round(subtotal);
        double discount = round(subtotal * discountPct / 100);
        double taxable = subtotal - discount;
        double gst = round(taxable * gstPct / 100);
        double total = round(taxable + gst);

        Invoice inv = new Invoice();
        inv.setCustomerId(customerId);
        inv.setSubtotal(subtotal);
        inv.setDiscount(discount);
        inv.setGst(gst);
        inv.setTotalAmount(total);
        inv.setItems(items);

        return invoiceDAO.saveInvoice(inv);
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
