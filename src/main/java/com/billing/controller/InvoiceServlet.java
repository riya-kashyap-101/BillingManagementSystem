package com.billing.controller;

import com.billing.dao.InvoiceDAO;
import com.billing.model.Invoice;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/invoice")
public class InvoiceServlet extends HttpServlet {

    private InvoiceDAO dao = new InvoiceDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Invoice invoice = dao.getInvoiceById(id);

            if (invoice == null) {
                response.sendRedirect(request.getContextPath() + "/dashboard");
                return;
            }

            request.setAttribute("invoice", invoice);
            request.getRequestDispatcher("/WEB-INF/views/invoice.jsp").forward(request, response);

        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/dashboard");
        }
    }
}
