package filters;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;
import db.Account;
@WebFilter("/admin/*")
public class AdminFilter implements Filter {

    public void init(FilterConfig filterConfig) {}

    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        HttpSession session = request.getSession(false);
        Account acc = (session != null)
                ? (Account) session.getAttribute("account")
                : null;

        if (acc == null || !"ADMIN".equalsIgnoreCase(acc.getRole())) {
            // 🔥 PHẢI redirect tới URL *.do
            response.sendRedirect(
                request.getContextPath() + "/home/index.do"
            );
            return;
        }

        chain.doFilter(req, res);
    }

    public void destroy() {}
}
