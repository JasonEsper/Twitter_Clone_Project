package twitter;

import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class Profile extends HttpServlet {
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
                if(!Login.ensureUserIsLoggedIn(request)){
                    request.setAttribute("message", "You must login.");
                    response.sendRedirect("Login");
                    return;
                }
                
                HttpSession session = request.getSession();
                int currentUserId = (Integer) session.getAttribute("id");
                String anotherUserId = request.getParameter("userId");
                int profileUserId = (anotherUserId != null) ? Integer.parseInt(anotherUserId) : currentUserId;
                
                User profileUser = UserModel.getUserById(profileUserId);
                
                request.setAttribute("username", profileUser.getUsername());
                request.setAttribute("filename", profileUser.getFilename());
                
                ArrayList<Tweet> tweets = TweetModel.getUserTweets(profileUserId);
                
                request.setAttribute("tweets", tweets);

        String url = "/profile.jsp";
        getServletContext().getRequestDispatcher(url).forward(request, response);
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
