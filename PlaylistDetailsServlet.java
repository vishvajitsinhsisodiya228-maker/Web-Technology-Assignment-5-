import javax.servlet.http.*;import java.io.*;
public class PlaylistDetailsServlet extends HttpServlet{
protected void doGet(HttpServletRequest req,HttpServletResponse res)throws IOException{
res.getWriter().println("Playlist ID: "+req.getParameter("playlistId"));}}