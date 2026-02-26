package controllers;

import db.OrderHeaderFacade;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
//
//@WebServlet("/momo/redirect.do")
//public class MomoRedirectController extends HttpServlet {
//
//    @Override
//    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
//            throws IOException {
//
//        try {
//            String momoOrderId = req.getParameter("orderId"); // ORDER_34
//            String amountRaw = req.getParameter("amount");
//
//            int orderId = Integer.parseInt(
//                    momoOrderId.replace("ORDER_", "")
//            );
//
//            double amount = Double.parseDouble(amountRaw);
//
//            // 👉 Với đồ án: redirect = thành công
//            OrderHeaderFacade.markPaid(orderId, amount);
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//       
//        resp.sendRedirect(req.getContextPath() + "/orders");
//    }
//}


//@WebServlet("/momo/redirect.do")
//public class MomoRedirectController extends HttpServlet {
//
//    @Override
//    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
//            throws IOException {
//
//        try {
//            String momoOrderId = req.getParameter("orderId"); // ORDER_34
//            String resultCodeRaw = req.getParameter("resultCode");
//            String amountRaw = req.getParameter("amount");
//
//            int orderId = Integer.parseInt(
//                    momoOrderId.replace("ORDER_", "")
//            );
//
//            // ❗ Nếu không có resultCode → coi là HỦY
//            if (resultCodeRaw == null) {
//                OrderHeaderFacade.markFailed(orderId);
//            } else {
//                int resultCode = Integer.parseInt(resultCodeRaw);
//
//                if (resultCode == 0) {
//                    double amount = Double.parseDouble(amountRaw);
//                    OrderHeaderFacade.markPaid(orderId, amount);
//                } else {
//                    OrderHeaderFacade.markFailed(orderId);
//                }
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        // Luôn quay về trang đơn hàng
//        resp.sendRedirect(req.getContextPath() + "/orders");
//    }
//}

@WebServlet("/momo/redirect.do")
public class MomoRedirectController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession();

        try {
            String momoOrderId = req.getParameter("orderId");
            String resultCodeRaw = req.getParameter("resultCode");
            String amountRaw = req.getParameter("amount");

            int orderId = Integer.parseInt(
                    momoOrderId.replace("ORDER_", "")
            );

            if (resultCodeRaw != null && resultCodeRaw.equals("0")) {
                double amount = Double.parseDouble(amountRaw);
                OrderHeaderFacade.markPaid(orderId, amount);

                session.setAttribute(
                    "orderMessage",
                    "Thanh toán thành công cho đơn #" + orderId
                );

            } else {
                OrderHeaderFacade.markFailed(orderId);

                session.setAttribute(
                    "orderMessage",
                    "Thanh toán thất bại hoặc bị hủy"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute(
                "orderMessage",
                "Có lỗi xảy ra khi xử lý thanh toán"
            );
        }

        resp.sendRedirect(req.getContextPath() + "/orders");
    }
}
