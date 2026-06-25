import javax.servlet.*;import javax.servlet.http.*;import java.io.*;
public class MovieLoginServlet extends HttpServlet{
protected void doPost(HttpServletRequest req,HttpServletResponse res)throws IOException{
String u=req.getParameter("username");
String p=req.getParameter("password");
if("admin".equals(u)&&"1234".equals(p)){res.sendRedirect("MovieDashboardServlet");}
else{res.getWriter().println("Invalid Login");}}
}