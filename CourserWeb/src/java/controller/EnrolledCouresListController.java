package controller;


import dao.CourseListDAO;
import dao.EnrollmentDAO;
import dao.LoginDAO;
import dto.Course;
import dto.EnrolledCourse;
import dto.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Show all courses that the user has enrolled in, only show courses with status = OPEN
 * Status Open means the course is available for enrollment, while Closed means the course is not available for enrollment.
 * The controller will check if the user is logged in, if the user has enrolled in any courses, and if the enrolled courses are still open.
 * If the user is not logged in, it will redirect to the login page.
 * If the uset enroll the course that it's already enrolled, it will display an error message on the dashboard. - Not yet
 * If the enrolled courses are still open, it will display the list of enrolled courses on the dashboard.
 */
@WebServlet(name="EnrolledCouresListController", urlPatterns={"/EnrolledCouresListController"})
public class EnrolledCouresListController extends HttpServlet {
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        try{
        User user = (User) request.getSession().getAttribute("User");
        if (user != null) {
            EnrollmentDAO enrollmentDAO = new EnrollmentDAO();
            ArrayList<EnrolledCourse> enrolledCourses = enrollmentDAO.getEnrolledCoursesByUserID(user.getUserId());
            if (enrolledCourses == null) {
                String errorMessage = "Failed to retrieve enrolled courses.";
                request.setAttribute("ERROR_MESSAGE", errorMessage);
                request.getRequestDispatcher("error.jsp").forward(request, response);
            } else {
                // 1. LẤY SUCCESS_MESSAGE TỪ SESSION (NẾU CÓ)
                String successMessage = (String) request.getSession().getAttribute("SUCCESS_MESSAGE");
                if (successMessage != null) {
                    request.setAttribute("SUCCESS_MESSAGE", successMessage);
                    request.getSession().removeAttribute("SUCCESS_MESSAGE");
                }
                if (enrolledCourses.isEmpty()) {
                    String errorMessage = "You have not enrolled in any courses.";
                    request.setAttribute("ERROR", errorMessage);
                    request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                } else {

                    request.setAttribute("ENROLLED_COURSES", enrolledCourses);
                    request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                }
            }
        } else{
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }catch(Exception e){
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
