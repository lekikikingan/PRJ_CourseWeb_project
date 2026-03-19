package controller;

import dao.CourseListDAO;
import dao.EnrollmentDAO;
import dao.OrderDAO;
import dto.Course;
import dto.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet(name="CancelRegistrationController", urlPatterns={"/CancelRegistrationController"})
public class CancelRegistrationController extends HttpServlet {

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
        try{
            request.setCharacterEncoding("UTF-8");
            response.setContentType("text/html;charset=UTF-8");
            int courseID = Integer.parseInt(request.getParameter("courseID"));
            int orderID = Integer.parseInt(request.getParameter("orderID"));
            HttpSession session = request.getSession();
            User currentUser = (User) session.getAttribute("User");
            if (currentUser == null) {
                request.setAttribute("ERROR_MESSAGE", "You must be logged in to cancel a course registration.");
                request.getRequestDispatcher("login.jsp").forward(request, response);
                return;
            }
            int userID = currentUser.getUserId();
            EnrollmentDAO eDAO = new EnrollmentDAO();
            OrderDAO oDAO = new OrderDAO();
            int process = eDAO.getProgressPercent(userID, courseID);
            if(process==0){
                boolean isCancelled = oDAO.updateOrderStatus(orderID, "Cancelled");
                if(isCancelled) {
                    eDAO.deleteEnrollment(userID, courseID);
                    response.sendRedirect("MainController?action=my-learning");
                }else{
                    String errorMessage = "Failed to cancel course registration. Please try again.";
                    request.setAttribute("ERROR_MESSAGE", errorMessage);
                    request.getRequestDispatcher("error.jsp").forward(request, response);
                }
            }else if (process > 0){
                    String errorMessage = "Cannot cancel registration. You have already made progress in this course.";
                    request.setAttribute("ERROR", errorMessage);
                    request.getRequestDispatcher("course-registration.jsp").forward(request, response);
            }else{
                String errorMessage = "Failed to cancel course registration. Please try again.";
                request.setAttribute("ERROR_MESSAGE", errorMessage);
                request.getRequestDispatcher("error.jsp").forward(request, response);
            }
        }catch(Exception e){
            String errorMessage = "Failed to cancel course registration.";
            request.setAttribute("ERROR_MESSAGE", errorMessage);
            request.getRequestDispatcher("error.jsp").forward(request, response);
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
