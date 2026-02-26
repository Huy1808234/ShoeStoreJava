/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controllers;

import cart.Cart;
import db.Account;
import db.OrderHeader;
import db.OrderHeaderFacade;
import db.Product;
import db.ProductFacade;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import utils.Alert;

/**
 *
 * @author PHT
 */
@WebServlet(name = "CartController", urlPatterns = {"/cart"})
public class CartController extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String controller = (String) request.getAttribute("controller");
        String action = (String) request.getAttribute("action");
        switch (action) {
            case "index":
                index(request, response);
                break;
            case "add":
                add(request, response);
                break;
            case "remove":
                remove(request, response);
                break;
            case "empty":
                empty(request, response);
                break;
            case "update":
                update(request, response);
                break;
            case "checkOut":
                checkOut(request, response);
                return;
        }
    }

    protected void index(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //chuyển request & response cho LAYOUT
        request.getRequestDispatcher(Config.LAYOUT).forward(request, response);
    }

    protected void add(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            //lấy session object
            HttpSession session = request.getSession();
            //lấy cart từ session
            Cart cart = (Cart) session.getAttribute("cart");
            //nếu trong session chưa có cart thì tạo mới
            if (cart == null) {
                cart = new Cart();
                session.setAttribute("cart", cart);
            }
            //lấy thông tin từ client
            int id = Integer.parseInt(request.getParameter("id"));
            // lấy quantity từ client
            int qty = 1;
            String qtyRaw = request.getParameter("qty");
            if (qtyRaw != null) {
                qty = Integer.parseInt(qtyRaw);
                if (qty < 1) {
                    qty = 1;
                }
            }

// thêm vào cart đúng số lượng
            cart.add(id, qty);

        } catch (SQLException ex) {
            //Lưu thông báo lỗi vào request để truyền thông báo lỗi cho view toy.jsp
            request.setAttribute("message", ex.getMessage());
            //In chi tiết lỗi
            ex.printStackTrace();
        }
        //vẫn ở lại trang /home/index.do
        //request.getRequestDispatcher("/home/index.do").forward(request, response);
        request.getRequestDispatcher("/").forward(request, response);
    }

    protected void remove(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //lấy session object
        HttpSession session = request.getSession();
        //lấy cart từ session
        Cart cart = (Cart) session.getAttribute("cart");
        //lấy id của item
        int id = Integer.parseInt(request.getParameter("id"));
        //remove item
        cart.remove(id);
        //vẫn ở lại trang giỏ hàng /cart/index.do
        request.getRequestDispatcher("/cart/index.do").forward(request, response);
    }

    protected void empty(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //lấy session object
        HttpSession session = request.getSession();
        //lấy cart từ session
        Cart cart = (Cart) session.getAttribute("cart");
        //xóa sạch cart
        cart.empty();
        //vẫn ở lại trang giỏ hàng /cart/index.do
        request.getRequestDispatcher("/cart/index.do").forward(request, response);
    }

    protected void update(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //lấy thông tin từ client
        int id = Integer.parseInt(request.getParameter("id"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        //lấy session object
        HttpSession session = request.getSession();
        //lấy cart từ session
        Cart cart = (Cart) session.getAttribute("cart");
        //update cart
        cart.update(id, quantity);
        //vẫn ở lại trang giỏ hàng /cart/index.do
        request.getRequestDispatcher("/cart/index.do").forward(request, response);
    }
//protected void checkOut(HttpServletRequest request, HttpServletResponse response)
//        throws ServletException, IOException {
//
//    HttpSession session = request.getSession();
//    Account account = (Account) session.getAttribute("account");
//
//    if (account == null) {
//        response.sendRedirect(request.getContextPath() + "/cart/index.do?login=1");
//        return;
//    }
//
//    try {
//        Cart cart = (Cart) session.getAttribute("cart");
//        cart.checkout(account.getId());
//        cart.empty();
//
//        session.setAttribute(
//            "alert",
//            new Alert("success", "Checkout success", "Thank you for your order!")
//        );
//
//        response.sendRedirect(request.getContextPath() + "?alert=1");
//
//    } catch (Exception e) {
//        e.printStackTrace();
//        session.setAttribute(
//            "alert",
//            new Alert("danger", "Checkout failed", e.getMessage())
//        );
//        response.sendRedirect(request.getContextPath() + "/cart/index.do?alert=1");
//    }
//}

    protected void checkOut(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Account account = (Account) session.getAttribute("account");

        if (account == null) {
            response.sendRedirect(request.getContextPath() + "/cart/index.do?login=1");
            return;
        }

        try {
            Cart cart = (Cart) session.getAttribute("cart");

            //  TẠO ORDER (PENDING)
            OrderHeader order = cart.checkout(account.getId());

            // gỬI ORDER SANG VIEW CHECKOUT
            request.setAttribute("order", order);

            // FORWARD SANG checkOut.jsp
            request.setAttribute("controller", "cart");
            request.setAttribute("action", "checkOut");

            request.getRequestDispatcher(Config.LAYOUT)
                    .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute(
                    "alert",
                    new Alert("danger", "Checkout failed", e.getMessage())
            );
            response.sendRedirect(request.getContextPath() + "/cart/index.do?alert=1");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
