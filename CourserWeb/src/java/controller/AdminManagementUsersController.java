package controller;

import dao.UserManagerDAO;
import dto.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "AdminManagementUsersController", urlPatterns = {"/AdminManagementUsersController"})
public class AdminManagementUsersController extends HttpServlet {
    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        try {

           UserManagerDAO dao = new UserManagerDAO();

            List<User> list = dao.getAllUser();

            if(list==null){
                request.setAttribute("ERROR_MASSAGE", "Failed to retrieve user list. Please try again.");
                request.getRequestDispatcher("error.jsp").forward(request, response);
            }else{
                if(list.isEmpty()){
                    request.setAttribute("ERROR", "No users available.");
                    request.getRequestDispatcher("users-management.jsp").forward(request, response);
                }else{
                    String successMessage = (String) request.getSession().getAttribute("SUCCESS_MESSAGE");
                    if (successMessage != null) {
                        request.setAttribute("SUCCESS_MESSAGE", successMessage);
                        request.getSession().removeAttribute("SUCCESS_MESSAGE");
                    }
                    request.setAttribute("USER_LIST", list);
                    request.getRequestDispatcher("users-management.jsp").forward(request, response);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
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
