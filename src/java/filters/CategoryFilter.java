package filters;

import db.CategoryFacade;
import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;

@WebFilter(urlPatterns = {
    "/", 
    "/product/*",
    "/admin/*"
})
public class CategoryFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // không cần làm gì
    }

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;

        try {
            CategoryFacade cf = new CategoryFacade();
            req.setAttribute("categories", cf.getAll());
        } catch (Exception e) {
            throw new ServletException(e);
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // không cần làm gì
    }
}
