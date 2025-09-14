package twitter;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import static twitter.Twitter.getSHA;
import static twitter.Twitter.toHexString;

public class Login extends HttpServlet {
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
            String action = request.getParameter("action");
            
            if (action == null){
                String url = "/login.jsp";
                getServletContext().getRequestDispatcher(url).forward(request, response);
            } 
            
            else if (action.equalsIgnoreCase("login")){
                String username = request.getParameter("username");
                String password = request.getParameter("password");
                if (username == null || password == null){
                    String error = "Username or password missing.";
                    request.setAttribute("error", error);
                    String url = "/error.jsp";
                    getServletContext().getRequestDispatcher(url).forward(request, response);
                }
                try{
                    String hashedPassword = toHexString(getSHA(password));
                    User user = new User(0, username, hashedPassword);

                    if(UserModel.login(user)){
                        HttpSession session = request.getSession();
                        User newUser = UserModel.getUser(username);
                        session.setAttribute("id", newUser.getId());
                        session.setAttribute("username", newUser.getUsername());
                        response.sendRedirect("MainMenu");
                    } else {
                        String ex = "Invalid username or password.";
                        System.out.println(ex);
                    }

                } catch (Exception ex) {
                        System.out.println(ex);
                }
            } 
            
            else if(action.equalsIgnoreCase("register")){
                    String username = request.getParameter("username");
                    String password = request.getParameter("password");
                    if (username == null || password == null){
                        String error = "Missing username or password.";
                        request.setAttribute("error", error);
                        String url = "/error.jsp";
                        getServletContext().getRequestDispatcher(url).forward(request, response);
                    }
                    try{
                        String hashedPassword = toHexString(getSHA(password));
                        User user = new User(0, username, hashedPassword);
                        UserModel.addUser(user);
                        HttpSession session = request.getSession();
                        session.setAttribute("username", username);
                        response.sendRedirect("MainMenu");
                    
                    } catch (Exception ex) {
                        System.out.println(ex);
                    } 
            }
    }
    
    public static boolean ensureUserIsLoggedIn(HttpServletRequest request){
        HttpSession session = request.getSession();
        String sessionUsername = (String)session.getAttribute("username");
        
        return sessionUsername != null;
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