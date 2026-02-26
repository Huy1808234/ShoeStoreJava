package controllers;

import db.*;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/admin")
public class AdminController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = (String) req.getAttribute("action");
        if (action == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        try {
            switch (action) {

                // ===== DASHBOARD =====
                case "dashboard":
                    dashboard(req, resp);
                    break;

                // ===== REVENUE =====
                case "revenue":
                    revenue(req, resp);
                    break;

                // ===== PRODUCT =====
                case "product/index":
                    productIndex(req, resp);
                    break;

                default:
                    resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = (String) req.getAttribute("action");
        if (action == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        try {
            switch (action) {

                case "product/create":
                    productCreate(req, resp);
                    break;

                case "product/update":
                    productUpdate(req, resp);
                    break;

                case "product/delete":
                    productDelete(req, resp);
                    break;

                default:
                    resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    // ================= DASHBOARD =================
    private void dashboard(HttpServletRequest req, HttpServletResponse resp)
            throws Exception {

        ProductFacade pf = new ProductFacade();
        OrderHeaderFacade ohf = new OrderHeaderFacade();

        req.setAttribute("totalProducts", pf.countAll());
        req.setAttribute("totalOrders", ohf.countAll());
        req.setAttribute("totalRevenue", ohf.getTotalRevenue());
        req.setAttribute("latestOrders", ohf.getLatest(5));

        forward(req, resp, "dashboard");
    }

    // ================= REVENUE =================
    private void revenue(HttpServletRequest req, HttpServletResponse resp)
            throws Exception {

        OrderHeaderFacade ohf = new OrderHeaderFacade();

        req.setAttribute("revenueByDay", ohf.revenueByDay());
        req.setAttribute("revenueByMonth", ohf.revenueByMonth());
        req.setAttribute("revenueByYear", ohf.revenueByYear());

        forward(req, resp, "revenue");
    }

    // ================= PRODUCT INDEX =================
    private void productIndex(HttpServletRequest req, HttpServletResponse resp)
            throws Exception {

        ProductFacade pf = new ProductFacade();
        CategoryFacade cf = new CategoryFacade();

        req.setAttribute("products", pf.getAll());
        req.setAttribute("categories", cf.getAll());

        forward(req, resp, "product/index");
    }

    // ================= PRODUCT CREATE =================
    private void productCreate(HttpServletRequest req, HttpServletResponse resp)
            throws Exception {

        ProductFacade pf = new ProductFacade();

        Product p = new Product();
        p.setName(req.getParameter("name"));
        p.setPrice(Double.parseDouble(req.getParameter("price")));
        p.setDiscount(Double.parseDouble(req.getParameter("discount")));
        p.setCategoryId(Integer.parseInt(req.getParameter("categoryId")));

        pf.insert(p);

        resp.sendRedirect(req.getContextPath() + "/admin/product/index.do");
    }

    // ================= PRODUCT UPDATE =================
    private void productUpdate(HttpServletRequest req, HttpServletResponse resp)
            throws Exception {

        ProductFacade pf = new ProductFacade();

        int id = Integer.parseInt(req.getParameter("id"));
        double price = Double.parseDouble(req.getParameter("price"));
        double discount = Double.parseDouble(req.getParameter("discount"));

        pf.updatePriceDiscount(id, price, discount);

        resp.sendRedirect(req.getContextPath() + "/admin/product/index.do");
    }

    // ================= PRODUCT DELETE =================
    private void productDelete(HttpServletRequest req, HttpServletResponse resp)
            throws Exception {

        ProductFacade pf = new ProductFacade();
        int id = Integer.parseInt(req.getParameter("id"));
        pf.delete(id);

        resp.sendRedirect(req.getContextPath() + "/admin/product/index.do");
    }

    // ================= VIEW ROUTER =================
    private void forward(HttpServletRequest req, HttpServletResponse resp, String view)
            throws ServletException, IOException {

        req.setAttribute("view", view);
        req.getRequestDispatcher("/WEB-INF/views/layout/admin.jsp")
           .forward(req, resp);
    }
}
