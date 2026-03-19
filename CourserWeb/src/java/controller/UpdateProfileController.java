package controller;

import dao.CourseListDAO;
import dao.UserManagerDAO;
import dto.Course;
import dto.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;

@WebServlet(name = "UpdateProfileController", urlPatterns = {"/UpdateProfileController"})
public class UpdateProfileController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            if(request.getSession().getAttribute("User") == null){
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }else{
                User currentUser = (User) request.getSession().getAttribute("User");

                int userId = currentUser.getUserId();
                String firstName = request.getParameter("firstname");
                String lastName = request.getParameter("lastname");
                String email = request.getParameter("email");
                String password = request.getParameter("password");
                String phone = request.getParameter("phone");
                String avatarUrl = request.getParameter("avatarUrl");
                LocalDate dateOfBirth = LocalDate.parse(request.getParameter("date"));

                UserManagerDAO dao = new UserManagerDAO();
                User updatedUser = new User();
                updatedUser.setUserId(userId);
                updatedUser.setFirstName(firstName);
                updatedUser.setLastName(lastName);
                updatedUser.setEmail(email);
                updatedUser.setPasswordHash(password);
                updatedUser.setPhoneNumber(phone);
                updatedUser.setAvatarUrl(avatarUrl);
                updatedUser.setDateOfBirth(dateOfBirth);

                if(dao.updateProfile(updatedUser)){
                    request.getSession().setAttribute("User", updatedUser);
                    request.getSession().setAttribute("SUCCESS_MESSAGE", "Profile updated successfully!");
                    response.sendRedirect("MainController?action=my-learning");
                }else {
                    request.setAttribute("ERROR_MESSAGE", "Failed to update profile.");
                    request.getRequestDispatcher("change-profile.jsp").forward(request, response);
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
