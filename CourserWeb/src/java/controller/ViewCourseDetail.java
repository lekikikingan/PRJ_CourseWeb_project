package controller;



import dao.CourseListDAO;
import dao.LoginDAO;
import dto.Course;
import dto.User;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * This class handles the request to view the details of a specific course.
 * It retrieves the course ID from the request parameters,
 * fetches the course details from the database using the CourseListDAO, and forwards the information to a JSP page for display.
 * If the course is not found, it forwards an error message to an error page.
 */
@WebServlet(name="ViewCourseDetail", urlPatterns={"/ViewCourseDetail"})
public class ViewCourseDetail extends HttpServlet {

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
            CourseListDAO courseDAO = new CourseListDAO();
            Course course = courseDAO.getCourseByID(Integer.parseInt(courseID));

            if (course == null) {
                String errorMessage = "Course not found.";
                request.setAttribute("ERROR_MESSAGE", errorMessage);
                request.getRequestDispatcher("error.jsp").forward(request, response);
            } else {
                String errorMessage = (String) request.getSession().getAttribute("ERROR");
                if (errorMessage != null) {
                    request.setAttribute("ERROR", errorMessage);
                    request.getSession().removeAttribute("ERROR");
                }
                request.setAttribute("COURSE_DETAIL", course);
                request.getRequestDispatcher("courseDetail.jsp").forward(request, response);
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
