import javax.servlet.http.*;import java.io.*;
public class MovieDashboardServlet extends HttpServlet{
protected void doGet(HttpServletRequest req,HttpServletResponse res)throws IOException{
res.getWriter().println("Welcome to Movie Dashboard");}}