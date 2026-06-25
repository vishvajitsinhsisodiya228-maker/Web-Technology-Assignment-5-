import javax.servlet.*;import javax.servlet.http.*;import java.io.*;
public class PlaylistServlet extends HttpServlet{
protected void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
RequestDispatcher rd=req.getRequestDispatcher("PlaylistDetailsServlet");
rd.forward(req,res);}}