package controllers;

import utils.Hasher;
import org.json.JSONObject;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

@WebServlet("/momo/create.do")
public class MomoCreateController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // ===== 1. PARSE ORDER ID =====
        // Nhận: ORDER_34
        String rawOrderId = req.getParameter("orderId");
        int orderIdDB = Integer.parseInt(
                rawOrderId.replace("ORDER_", "")
        );

        // MoMo orderId PHẢI là string
        String momoOrderId = "ORDER_" + orderIdDB;

        // ===== 2. AMOUNT =====
        long amount = (long) Double.parseDouble(
                req.getParameter("amount")
        );

        String requestId = momoOrderId;
        String orderInfo = "Thanh toán đơn hàng #" + orderIdDB;
        String requestType = "captureWallet";
        String extraData = "";

        // ===== 3. SIGNATURE =====
        String rawSignature
                = "accessKey=" + Config.MOMO_ACCESS_KEY
                + "&amount=" + amount
                + "&extraData=" + extraData
                + "&ipnUrl=" + Config.MOMO_IPN_URL
                + "&orderId=" + momoOrderId
                + "&orderInfo=" + orderInfo
                + "&partnerCode=" + Config.MOMO_PARTNER_CODE
                + "&redirectUrl=" + Config.MOMO_REDIRECT_URL
                + "&requestId=" + requestId
                + "&requestType=" + requestType;

        String signature = Hasher.hmacSHA256(
                rawSignature,
                Config.MOMO_SECRET_KEY
        );

        // ===== 4. BODY =====
        JSONObject body = new JSONObject();
        body.put("partnerCode", Config.MOMO_PARTNER_CODE);
        body.put("accessKey", Config.MOMO_ACCESS_KEY);
        body.put("requestId", requestId);
        body.put("amount", String.valueOf(amount));
        body.put("orderId", momoOrderId);
        body.put("orderInfo", orderInfo);
        body.put("redirectUrl", Config.MOMO_REDIRECT_URL);
        body.put("ipnUrl", Config.MOMO_IPN_URL);
        body.put("extraData", extraData);
        body.put("requestType", requestType);
        body.put("signature", signature);
        body.put("lang", "vi");

        // ===== 5. CALL MOMO =====
        URL url = new URL(Config.MOMO_ENDPOINT);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("POST");
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);

        try (OutputStream os = con.getOutputStream()) {
            os.write(body.toString().getBytes("UTF-8"));
        }

        BufferedReader br = new BufferedReader(
                new InputStreamReader(con.getInputStream())
        );
        StringBuilder response = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            response.append(line);
        }

        System.out.println("MoMo response: " + response);

        JSONObject momoRes = new JSONObject(response.toString());

        if (momoRes.has("payUrl")) {
            resp.sendRedirect(momoRes.getString("payUrl"));
        } else {
            throw new ServletException("MoMo error: " + momoRes);
        }
    }
}
