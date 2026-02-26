/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controllers;

import db.Account;
import db.AccountFacade;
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
@WebServlet(name = "AccountController", urlPatterns = {"/account"})
public class AccountController extends HttpServlet {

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
            case "register":
                register(request, response);
                break;
            case "login":
                login(request, response);
                break;
            case "logout":
                logout(request, response);
                break;
        }
    }

    protected void register(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // ===== GET: HIỂN THỊ FORM =====
        if (request.getMethod().equalsIgnoreCase("GET")) {

            request.setAttribute("controller", "account");
            request.setAttribute("action", "register");

            request.getRequestDispatcher(Config.LAYOUT)
                    .forward(request, response);
            return;
        }

        // ===== POST: XỬ LÝ ĐĂNG KÝ =====
        HttpSession session = request.getSession();
        Alert alert;

        try {
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String password = request.getParameter("password");
            String address = request.getParameter("address");

            Account acc = new Account();
            acc.setName(name);
            acc.setEmail(email);
            acc.setPassword(password);
            acc.setAddress(address);

            AccountFacade af = new AccountFacade();
            af.register(acc);

            alert = new Alert(
                    "success",
                    "Register success",
                    "Account created successfully. Please login."
            );

        } catch (Exception e) {
            alert = new Alert("danger", "Register error", e.getMessage());
        }

        session.setAttribute("alert", alert);
        response.sendRedirect(request.getContextPath() + "?alert=1");
    }

    protected void login(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Alert alert;

        try {
            String email = request.getParameter("email");
            String password = request.getParameter("password");

            AccountFacade ac = new AccountFacade();
            Account account = ac.login(email, password);

            if (account == null) {
                //  Login thất bại
                alert = new Alert(
                        "danger",
                        "Login Error",
                        "Please check your email and password."
                );
                session.setAttribute("alert", alert);
                response.sendRedirect(request.getContextPath() + "?login=1");
                return;
            }

            //  Login thành công
            session.setAttribute("account", account);
            alert = new Alert(
                    "success",
                    "Login successfully",
                    "Welcome to our site."
            );
            session.setAttribute("alert", alert);

            //  PHÂN QUYỀN 
            if ("ADMIN".equalsIgnoreCase(account.getRole())) {
                response.sendRedirect(request.getContextPath() + "/admin/dashboard.do");

            } else {
                response.sendRedirect(request.getContextPath() + "/");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            alert = new Alert("danger", "Login Error", ex.getMessage());
            session.setAttribute("alert", alert);
            response.sendRedirect(request.getContextPath() + "?login=1");
        }
    }

    protected void logout(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        session.invalidate();//xóa session
        //chuyển request & response về home page
        request.getRequestDispatcher("/").forward(request, response);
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
