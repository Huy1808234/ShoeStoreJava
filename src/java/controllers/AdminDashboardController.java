/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controllers;

import db.OrderHeaderFacade;
import db.ProductFacade;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author Admin
 */@WebServlet("/admin/dashboard.do")
public class AdminDashboardController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            ProductFacade pf = new ProductFacade();
            OrderHeaderFacade ohf = new OrderHeaderFacade();

            req.setAttribute("totalProducts", pf.countAll());
            req.setAttribute("totalOrders", ohf.countAll());
            req.setAttribute("revenue", ohf.getTotalRevenue());
            req.setAttribute("latestOrders", ohf.getLatest(5));

            // 🔥 QUAN TRỌNG
            req.setAttribute("action", "dashboard");

            // 🔥 FORWARD VỀ LAYOUT ADMIN
            req.getRequestDispatcher("/WEB-INF/views/layout/admin.jsp")
               .forward(req, resp);

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
