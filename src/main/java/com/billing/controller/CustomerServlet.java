package com.billing.controller;

import com.billing.dao.CustomerDAO;
import com.billing.model.Customer;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/customers")
public class CustomerServlet extends HttpServlet {

    private CustomerDAO dao = new CustomerDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        if (action.equals("new")) {
            request.getRequestDispatcher("/WEB-INF/views/customer-form.jsp").forward(request, response);

        } else if (action.equals("edit")) {
            int id = Integer.parseInt(request.getParameter("id"));
            request.setAttribute("customer", dao.getCustomerById(id));
            request.getRequestDispatcher("/WEB-INF/views/customer-form.jsp").forward(request, response);

        } else if (action.equals("delete")) {
            int id = Integer.parseInt(request.getParameter("id"));
            boolean deleted = dao.deleteCustomer(id);
            if (deleted) {
                response.sendRedirect(request.getContextPath() + "/customers");
            } else {
                response.sendRedirect(request.getContextPath() + "/customers?error=inuse");
            }

        } else {
            request.setAttribute("customers", dao.getAllCustomers());
            request.getRequestDispatcher("/WEB-INF/views/customer-list.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idStr = request.getParameter("id");

        Customer c = new Customer();
        c.setName(request.getParameter("name"));
        c.setPhone(request.getParameter("phone"));
        c.setEmail(request.getParameter("email"));
        c.setAddress(request.getParameter("address"));
        if (idStr != null && !idStr.isEmpty()) {
            c.setId(Integer.parseInt(idStr));
        }

        // Server side phone validation
        String phone = c.getPhone();
        if (phone == null || !phone.matches("[6-9][0-9]{9}")) {
            request.setAttribute("error", "Phone number must be 10 digits and start with 6, 7, 8 or 9.");
            request.setAttribute("customer", c);
            request.getRequestDispatcher("/WEB-INF/views/customer-form.jsp").forward(request, response);
            return;
        }

        if (c.getId() == 0) {
            dao.addCustomer(c);
        } else {
            dao.updateCustomer(c);
        }

        response.sendRedirect(request.getContextPath() + "/customers");
    }
}
