package com.billing.controller;

import com.billing.dao.ProductDAO;
import com.billing.model.Product;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    private ProductDAO dao = new ProductDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        if (action.equals("new")) {
            request.getRequestDispatcher("/WEB-INF/views/product-form.jsp").forward(request, response);

        } else if (action.equals("edit")) {
            int id = Integer.parseInt(request.getParameter("id"));
            request.setAttribute("product", dao.getProductById(id));
            request.getRequestDispatcher("/WEB-INF/views/product-form.jsp").forward(request, response);

        } else if (action.equals("delete")) {
            int id = Integer.parseInt(request.getParameter("id"));
            boolean deleted = dao.deleteProduct(id);
            if (deleted) {
                response.sendRedirect(request.getContextPath() + "/products");
            } else {
                response.sendRedirect(request.getContextPath() + "/products?error=inuse");
            }

        } else {
            request.setAttribute("products", dao.getAllProducts());
            request.getRequestDispatcher("/WEB-INF/views/product-list.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idStr = request.getParameter("id");

        Product p = new Product();
        p.setName(request.getParameter("name"));
        p.setPrice(Double.parseDouble(request.getParameter("price")));
        p.setStock(Integer.parseInt(request.getParameter("stock")));

        if (idStr == null || idStr.isEmpty()) {
            dao.addProduct(p);
        } else {
            p.setId(Integer.parseInt(idStr));
            dao.updateProduct(p);
        }

        response.sendRedirect(request.getContextPath() + "/products");
    }


}
