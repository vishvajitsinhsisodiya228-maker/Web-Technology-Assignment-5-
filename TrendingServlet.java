import javax.servlet.http.*;import java.io.*;
public class TrendingServlet extends HttpServlet{
protected void doGet(HttpServletRequest req,HttpServletResponse res)throws IOException{
res.getWriter().println("Trending Page");}}