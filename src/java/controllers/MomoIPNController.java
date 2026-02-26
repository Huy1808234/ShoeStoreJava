package controllers;

import db.OrderHeaderFacade;
import org.json.JSONObject;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.stream.Collectors;

@WebServlet("/momo/ipn")
public class MomoIPNController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        System.out.println("===== MOMO IPN HIT =====");

        try {
            // ===== READ BODY =====
            String body = req.getReader()
                    .lines()
                    .collect(Collectors.joining());

            System.out.println("RAW BODY = " + body);

            JSONObject json = new JSONObject(body);

            // ===== PARSE DATA FROM MOMO =====
            int resultCode = json.getInt("resultCode");
            String momoOrderId = json.getString("orderId");
            double amount = json.getDouble("amount");

            System.out.println("resultCode = " + resultCode);
            System.out.println("orderId (MoMo) = " + momoOrderId);
            System.out.println("amount = " + amount);

            // ===== PARSE REAL ORDER ID =====
            int orderId = Integer.parseInt(
                    momoOrderId.replace("ORDER_", "")
            );

            System.out.println("orderId (DB) = " + orderId);

            // ===== HANDLE PAYMENT RESULT =====
            if (resultCode == 0) {
                System.out.println(">>> PAYMENT SUCCESS");
                OrderHeaderFacade.markPaid(orderId, amount);
            } else {
                System.out.println(">>> PAYMENT FAILED");
                OrderHeaderFacade.markFailed(orderId);
            }

            resp.setStatus(HttpServletResponse.SC_OK);
            System.out.println("IPN RESPONSE: 200 OK");

        } catch (Exception e) {
            System.out.println("!!! IPN ERROR !!!");
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
}
