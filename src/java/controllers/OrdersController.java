package controllers;

import db.OrderHeader;
import db.OrderHeaderFacade;
import db.OrderDetailFacade;
import db.Account;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet(name = "OrdersController", urlPatterns = {"/orders"})
public class OrdersController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = (String) request.getAttribute("action");

        if (action == null || action.equals("index")) {
            index(request, response);
        }
    }

    protected void index(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Account acc = (Account) session.getAttribute("account");

        if (acc == null) {
            response.sendRedirect(request.getContextPath() + "/");
            return;
        }

        try {
            OrderHeaderFacade ohf = new OrderHeaderFacade();
            OrderDetailFacade odf = new OrderDetailFacade();

            List<OrderHeader> orders =
                    ohf.getOrdersByCustomer(acc.getId());

            
            for (OrderHeader o : orders) {
                o.setDetails(
                    odf.getByOrderId(o.getId())
                );
            }

            request.setAttribute("controller", "orders");
            request.setAttribute("action", "index");
            request.setAttribute("orders", orders);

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
