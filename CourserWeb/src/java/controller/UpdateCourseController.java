/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.CourseListDAO;
import dto.Course;
import dto.Course;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author Windows
 */
@WebServlet(name = "UpdateCourseController", urlPatterns = {"/UpdateCourseController"})
public class UpdateCourseController extends HttpServlet {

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

            String courseID = request.getParameter("courseID");
            String instructorID = request.getParameter("instructorID");
            String categoryID = request.getParameter("categoryID");
            String title = request.getParameter("title");
            String description = request.getParameter("description");
            String priceStr = request.getParameter("price");
            String thumbnailURL = request.getParameter("thumbnailURL");
            String status = request.getParameter("status");

            Course newCourse = new Course();

            newCourse.setCourseID(Integer.valueOf(courseID));
            newCourse.setInstructorID(Integer.valueOf(instructorID));
            newCourse.setCategoryID(Integer.valueOf(categoryID));
            newCourse.setTitle(title);
            newCourse.setDescription(description);
            newCourse.setPrice(Double.parseDouble(priceStr));
            newCourse.setThumbnailUrl(thumbnailURL);
            newCourse.setStatus(status);

            CourseListDAO dao = new CourseListDAO();

            if(dao.updateCourse(newCourse)){
                    request.getSession().setAttribute("SUCCESS_MESSAGE", "Updated successfully!");
                response.sendRedirect("MainController?action=AdminManageCourses");
            }else{
                request.setAttribute("ERROR_MESSAGE", "Failed to update course. Please try again.");
                request.getRequestDispatcher("error.jsp").forward(request, response);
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
