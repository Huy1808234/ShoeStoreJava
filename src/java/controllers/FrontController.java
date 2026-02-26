package controllers;

import db.CategoryFacade;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "FrontController", urlPatterns = {"*.do"})
public class FrontController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        try {
            
            String url = request.getServletPath();

            String controller;
            String action;

            // ================= ADMIN =================
            if (url.startsWith("/admin/")) {

                
                String sub = url.substring("/admin/".length(), url.lastIndexOf(".do"));

                controller = "admin";
                action = sub;

                request.setAttribute("controller", controller);
                request.setAttribute("action", action);

                
                request.getRequestDispatcher("/admin")
                        .forward(request, response);
                return;
            }

            // ================= USER (GIỮ NGUYÊN LOGIC CŨ) =================
            // /product/search.do
            controller = url.substring(1, url.lastIndexOf("/"));
            action = url.substring(url.lastIndexOf("/") + 1, url.lastIndexOf(".do"));

            request.setAttribute("controller", controller);
            request.setAttribute("action", action);

            // LOAD MENU CHUNG CHO USER
            CategoryFacade cf = new CategoryFacade();
            request.setAttribute("categories", cf.getAll());

            request.getRequestDispatcher("/" + controller)
                    .forward(request, response);

        } catch (SQLException e) {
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
