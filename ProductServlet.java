import javax.servlet.http.*;import java.io.*;
public class ProductServlet extends HttpServlet{
protected void doGet(HttpServletRequest req,HttpServletResponse res)throws IOException{
String id=req.getParameter("productId");
if(id==null||id.trim().isEmpty()){res.setStatus(404);res.getWriter().println("Product not found");}
else{res.setStatus(200);res.getWriter().println("Product details for "+id);}}}