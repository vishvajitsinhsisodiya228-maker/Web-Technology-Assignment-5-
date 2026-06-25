import javax.servlet.http.*;import java.io.*;
public class InstaRedirectServlet extends HttpServlet{
protected void doGet(HttpServletRequest req,HttpServletResponse res)throws IOException{
System.out.println("Redirecting to TrendingServlet");
res.setStatus(302);
res.sendRedirect("TrendingServlet");}}