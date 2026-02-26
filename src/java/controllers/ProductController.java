package controllers;

import db.Product;
import db.ProductFacade;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ProductController", urlPatterns = {"/product"})
public class ProductController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = (String) request.getAttribute("action");

        if (action == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        switch (action) {
            case "sale":
                sale(request, response);
                
                break;

            case "search":
                search(request, response);
                break;

            case "detail":
                detail(request, response);
                break;

            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    // ================= SALE =================
    protected void sale(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int page = 1;
            String p = request.getParameter("page");
            if (p != null) {
                page = Integer.parseInt(p);
            }

            int pageSize = 8;

            ProductFacade pf = new ProductFacade();

            int total = pf.count(null, 0, true);
            int totalPages = (int) Math.ceil((double) total / pageSize);

            List<Product> list = pf.search(null, 0, true, null, page, pageSize);

            request.setAttribute("list", list);
            request.setAttribute("page", page);
            request.setAttribute("totalPages", totalPages);
            request.setAttribute("queryString", "");

            request.setAttribute("controller", "home");
            request.setAttribute("action", "index");

            request.getRequestDispatcher(Config.LAYOUT)
                    .forward(request, response);

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
protected void search(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    try {
        String keyword = request.getParameter("keyword");

        // ===== categoryId =====
        int categoryId = 0;
        String cid = request.getParameter("categoryId");
        if (cid != null && !cid.isEmpty()) {
            categoryId = Integer.parseInt(cid);
        }

        // ===== order (SORT) =====
        String order = request.getParameter("order"); 

        // ===== page =====
        int page = 1;
        String p = request.getParameter("page");
        if (p != null) {
            page = Integer.parseInt(p);
        }

        int pageSize = 8;

        ProductFacade pf = new ProductFacade();

        int total = pf.count(keyword, categoryId, false);
        int totalPages = (int) Math.ceil((double) total / pageSize);

        // ?TRUYỀN ORDER XUỐNG DAO
        List<Product> list = pf.search(
                keyword,
                categoryId,
                false,
                order,   
                page,
                pageSize
        );

        // ===== GIỮ PARAM KHI PHÂN TRANG =====
        String qs = "";
        if (keyword != null && !keyword.isEmpty()) {
            qs += "&keyword=" + keyword;
        }
        if (categoryId > 0) {
            qs += "&categoryId=" + categoryId;
        }
        if (order != null && !order.isEmpty()) {
            qs += "&order=" + order;
        }

        request.setAttribute("list", list);
        request.setAttribute("page", page);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("queryString", qs);

        request.setAttribute("controller", "home");
        request.setAttribute("action", "index");

        request.getRequestDispatcher(Config.LAYOUT)
                .forward(request, response);

    } catch (Exception e) {
        throw new ServletException(e);
    }
}



    // ================= DETAIL =================
    protected void detail(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            ProductFacade pf = new ProductFacade();
            Product product = pf.getProduct(id);

            request.setAttribute("product", product);

            request.setAttribute("controller", "product");
            request.setAttribute("action", "detail");

            // không dùng pagination
            request.setAttribute("totalPages", 0);

            request.getRequestDispatcher(Config.LAYOUT)
                    .forward(request, response);

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}
