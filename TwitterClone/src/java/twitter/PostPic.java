package twitter;

import java.io.IOException;
import java.io.InputStream;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;
import java.sql.Connection;
import java.sql.PreparedStatement;

@MultipartConfig(maxFileSize = 1000000)
public class PostPic extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        InputStream inputStream = null;
        String fileName = "";
        Part filePart = request.getPart("file");
        
        if (filePart != null){
            fileName = extractFileName(filePart);
            inputStream = filePart.getInputStream();
        }
        
        try{
            HttpSession session = request.getSession();
            int userID = (Integer) session.getAttribute("id");
            Connection connection = DatabaseConnection.getConnection();
            
            String preparedSQL = "insert into tweet (user_id, text, image, filename, likes, timestamp) "
                    + "values (?, ?, ?, ?, 0, now())";
            PreparedStatement preparedStatement = connection.prepareStatement(preparedSQL);
            
            preparedStatement.setInt(1, userID);
            preparedStatement.setString(2, null);
            preparedStatement.setBlob(3, inputStream);
            preparedStatement.setString(4, fileName);
            
            preparedStatement.executeUpdate();
            preparedStatement.close();
            connection.close();
            
            response.sendRedirect("MainMenu");
            
        } catch(SQLException ex){
            request.setAttribute("error", ex.toString());
            String url = "/error.jsp";
            getServletContext().getRequestDispatcher(url).forward(request, response);
        } catch (ClassNotFoundException ex) {
            request.setAttribute("error", ex.toString());
            String url = "/error.jsp";
            getServletContext().getRequestDispatcher(url).forward(request, response);
        }
    }
    
    private String extractFileName(Part part){
        String contentDisp = part.getHeader("content-disposition");
        String[] items = contentDisp.split(";");
        for(String s : items){
            if(s.trim().startsWith("filename")){
                return s.substring(s.indexOf("=") + 2, s.length() - 1);
            }
        }
        
        return "";
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
