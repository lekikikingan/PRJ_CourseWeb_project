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
@WebServlet(name = "AddCourseController", urlPatterns = {"/AddCourseController"})
public class AddCourseController extends HttpServlet {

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
        request.setCharacterEncoding("UTF-8"); // Đảm bảo rằng dữ liệu được mã hóa đúng cách, tránh lỗi khi chữ có dấu
        response.setContentType("text/html;charset=UTF-8"); // Đảm bảo rằng dữ liệu được mã hóa đúng cách, tránh lỗi khi chữ có dấu

        try {

            String instructorID = request.getParameter("instructorID");
            String categoryID = request.getParameter("categoryID");
            String title = request.getParameter("title");
            String description = request.getParameter("description");
            String priceStr = request.getParameter("price");
            String thumbnailURL = request.getParameter("thumbnailURL");


            Course course = new Course();
            course.setInstructorID(Integer.valueOf(instructorID));
            course.setCategoryID(Integer.valueOf(categoryID));
            course.setTitle(title);
            course.setDescription(description);
            course.setPrice(Double.parseDouble(priceStr));
            course.setThumbnailUrl(thumbnailURL);
            course.setStatus("OPEN");

            CourseListDAO dao = new CourseListDAO();
            if(!dao.addCourse(course)){
                request.setAttribute("MESSAGE", "Failed to add course. Please try again.");
                request.getRequestDispatcher("addcourse.jsp").forward(request, response);
            }else{
                response.sendRedirect("MainController?action=AdminManageCourses");
            }

        } catch (Exception e) {
            request.setAttribute("MESSAGE", "Failed to add course. Please try again.");
            request.getRequestDispatcher("addcourse.jsp").forward(request, response);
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
