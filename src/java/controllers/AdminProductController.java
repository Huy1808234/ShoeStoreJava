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

@WebServlet("/admin/product/*")
public class AdminProductController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String path = req.getPathInfo(); // /index.do
        String action = (path == null) ? "product/index"
                : "product/" + path.replace("/", "").replace(".do", "");

        try {
            ProductFacade pf = new ProductFacade();

            // ===== INDEX =====
            if ("product/index".equals(action)) {

                int page = 1;
                int pageSize = 8;

                String p = req.getParameter("page");
                if (p != null) page = Integer.parseInt(p);

                int total = pf.count(null, 0, false);
                int totalPages = (int) Math.ceil((double) total / pageSize);

                List<Product> products = pf.search(
                        null, 0, false, null, page, pageSize
                );

                req.setAttribute("products", products);
                req.setAttribute("page", page);
                req.setAttribute("totalPages", totalPages);
                req.setAttribute("queryString", "");

                // 🔥 ACTION STYLE
                req.setAttribute("action", action);
                req.getRequestDispatcher("/WEB-INF/views/layout/admin.jsp")
                   .forward(req, resp);
                return;
            }

            resp.sendError(HttpServletResponse.SC_NOT_FOUND);

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String path = req.getPathInfo();
        String action = path.replace("/", "").replace(".do", "");

        ProductFacade pf = new ProductFacade();

        try {
            if ("update".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                double price = Double.parseDouble(req.getParameter("price"));
                double discount = Double.parseDouble(req.getParameter("discount"));
                pf.updatePriceDiscount(id, price, discount);
            }

            if ("delete".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                pf.delete(id);
            }

            if ("create".equals(action)) {
                Product p = new Product();
                p.setName(req.getParameter("name"));
                p.setPrice(Double.parseDouble(req.getParameter("price")));
                p.setDiscount(Double.parseDouble(req.getParameter("discount")));
                p.setCategoryId(Integer.parseInt(req.getParameter("categoryId")));
                pf.insert(p);
            }

            resp.sendRedirect(req.getContextPath() + "/admin/product/index.do");

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}


