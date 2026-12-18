package com.billing.controller;

import com.billing.dao.CustomerDAO;
import com.billing.dao.ProductDAO;
import com.billing.service.BillingService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/billing")

public class BillingServlet extends HttpServlet {

    private CustomerDAO customerDAO = new CustomerDAO();
    private ProductDAO productDAO = new ProductDAO();
    private BillingService billingService = new BillingService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        showForm(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int customerId = Integer.parseInt(request.getParameter("customerId"));
            double discountPct = toNumber(request.getParameter("discount"));
            double gstPct = toNumber(request.getParameter("gst"));
            String[] productIds = request.getParameterValues("productId");
            String[] quantities = request.getParameterValues("quantity");

            int invoiceId = billingService.createInvoice(customerId, productIds, quantities, discountPct, gstPct);

            response.sendRedirect(request.getContextPath() + "/invoice?id=" + invoiceId);

        } catch (NumberFormatException e) {
            request.setAttribute("error", "Please select a customer and enter valid numbers.");
            showForm(request, response);
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            showForm(request, response);
        }
    }

    private void showForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("customers", customerDAO.getAllCustomers());
        request.setAttribute("products", productDAO.getAllProducts());
        request.getRequestDispatcher("/WEB-INF/views/billing.jsp").forward(request, response);
    }

    private double toNumber(String value) {
        if (value == null || value.isEmpty()) {
            return 0;
        }
        return Double.parseDouble(value);
    }
}
