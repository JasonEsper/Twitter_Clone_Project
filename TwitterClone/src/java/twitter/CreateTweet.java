package twitter;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class CreateTweet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
            response.setContentType("text/html;charset=UTF-8");
            String action = request.getParameter("action");
            String text = request.getParameter("text");
        
            if (action.equalsIgnoreCase("createTweet")) {            
       
//                if (text == null || "".equals(text)) {
//                    String error = "Please enter text first!";
//                    request.setAttribute("error", error);
//                    String url = "/error.jsp";
//                    getServletContext().getRequestDispatcher(url).forward(request, response);
//                }

                try {              
                    HttpSession session = request.getSession();
                    String username = (String) session.getAttribute("username");
                    Integer user_id = (Integer) session.getAttribute("id");

                    Tweet tweet = new Tweet(0, text, user_id);

                    TweetModel.addTweet(tweet);

                    response.sendRedirect("mainMenu");

                } catch (Exception ex){
                    System.out.println(ex);
                }
            } 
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
