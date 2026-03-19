package controller;

import dao.AdminDashboardStatisticDAO;
import dto.CourseStastistic;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;

@WebServlet(name="StatisticController", urlPatterns={"/StatisticController"})
public class StatisticController extends HttpServlet {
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
            AdminDashboardStatisticDAO statisticDAO = new AdminDashboardStatisticDAO();
            int totalCourses = statisticDAO.getTotalCourses();
            int totalUsers = statisticDAO.getTotalUsers();
            ArrayList<CourseStastistic> list = statisticDAO.getTotalUsersPerCourse();
            if(list == null || totalCourses == -1 || totalUsers == -1) {
                request.setAttribute("ERROR", "Failed to retrieve statistics. Please try again.");
                request.getRequestDispatcher("dashboard-statistic.jsp").forward(request, response);
            }else{
                request.setAttribute("TOTAL_COURSES", totalCourses);
                request.setAttribute("TOTAL_USERS", totalUsers);
                request.setAttribute("USERS_PER_COURSE", list);
                request.getRequestDispatcher("dashboard-statistic.jsp").forward(request, response);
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
