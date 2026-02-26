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

@WebServlet(name = "HomeController", urlPatterns = {"/home"})
public class HomeController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = (String) request.getAttribute("action");

        // /home.do → index
        if (action == null || action.equals("home")) {
            action = "index";
        }

        switch (action) {
            case "index":
                index(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    protected void index(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    try {
        int page = 1;
        String p = request.getParameter("page");
        if (p != null) page = Integer.parseInt(p);

        // ✅ LẤY SORT
        String order = request.getParameter("order");

        int pageSize = 8;
        ProductFacade pf = new ProductFacade();

        int total = pf.count(null, 0, false);
        int totalPages = (int) Math.ceil((double) total / pageSize);

        //  TRUYỀN ORDER XUỐNG DAO
        List<Product> list = pf.search(
                null,
                0,
                false,
                order,   
                page,
                pageSize
        );

        // ✅ GIỮ ORDER KHI PHÂN TRANG
        String qs = "";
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


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}
