package controllers;

public class Config {

    public static final String LAYOUT = "/WEB-INF/views/layout/main.jsp";
    public static final int PAGESIZE = 6;

    // ===== MOMO SANDBOX =====
    public static final String MOMO_PARTNER_CODE = "MOMO";
    public static final String MOMO_ACCESS_KEY   = "F8BBA842ECF85";
    public static final String MOMO_SECRET_KEY   = "K951B6PE1waDMi640xX08PD3vg6EkVlz";

    public static final String MOMO_ENDPOINT =
        "https://test-payment.momo.vn/v2/gateway/api/create";

    // ⚠️ nhớ đúng context path ShoeStore
    public static final String MOMO_IPN_URL =
        "https://c057aa5794fa.ngrok-free.app -> http://localhost:8084";

    public static final String MOMO_REDIRECT_URL =
        "http://localhost:8084/ShoeStore/momo/redirect.do";
}
