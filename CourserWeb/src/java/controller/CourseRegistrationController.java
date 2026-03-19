package controller;

import dao.CourseRegistrationDAO;
import dto.CourseRegistration;
import dto.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "CourseRegistrationController", urlPatterns = {"/CourseRegistrationController"})
public class CourseRegistrationController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession(false);
        User currentUser = (session != null) ? (User) session.getAttribute("User") : null;

        if (currentUser == null) {
            request.setAttribute("ERROR_MESSAGE", "You must be logged in to view your course registrations.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        CourseRegistrationDAO courseRegistrationDAO = new CourseRegistrationDAO();
        List<CourseRegistration> registrations =
                courseRegistrationDAO.getCourseRegistrationsByUserID(currentUser.getUserId());

        if (registrations == null) {
            request.setAttribute("ERROR_MESSAGE", "Failed to retrieve course registration list. Please try again.");
            request.getRequestDispatcher("error.jsp").forward(request, response);
        } else if (registrations.isEmpty()) {
            request.setAttribute("ERROR", "You have no course registrations.");
            request.getRequestDispatcher("course-registration.jsp").forward(request, response);
        } else {
            request.setAttribute("COURSE_REGISTRATION_LIST", registrations);
            request.getRequestDispatcher("course-registration.jsp").forward(request, response);
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">

    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request  servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request  servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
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
        return "Course registration listing for current user";
    }// </editor-fold>
}
