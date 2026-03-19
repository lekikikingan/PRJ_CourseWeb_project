package controller;

import dto.User;
import utils.DBUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * This class is responsible for handling course enrollment requests. It will process the enrollment logic, such as validating user input, checking course availability, and updating the database accordingly. The controller will also manage the response to the client, providing feedback on the success or failure of the enrollment process.
 * To enroll, we need 2 parameters: courseID and userID.
 * The controller will check if the user is logged in, if the course exists,
 * and if the user is eligible to enroll in the course. If all checks pass, the controller will add an enrollment record to the database and return a success message.
 * If any check fails, it will return an appropriate error message.
 */
@WebServlet(name="EnrollController", urlPatterns={"/EnrollController"})
public class EnrollController extends HttpServlet {
    public void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User u = (User) request.getSession().getAttribute("User");
        String sql = "INSERT INTO Enrollments (userID, courseID) VALUES (?, ?)";
        if (u!=null){
            try(Connection cn = DBUtils.getConnection();
                PreparedStatement ps = cn.prepareStatement(sql)){
                int courseID = Integer.parseInt(request.getParameter("courseID"));
                int userID = u.getUserId();
                ps.setInt(1, userID);
                ps.setInt(2, courseID);
                int result = ps.executeUpdate();
                if (result > 0) {
                    request.getRequestDispatcher("MainController?action=my-learning").forward(request, response);
                } else {
                    request.setAttribute("ERROR", "Enroll failed");
                    request.getRequestDispatcher("courseDetail.jsp").forward(request, response);
                }
            }catch(SQLException | ClassNotFoundException e){
                request.getSession().setAttribute("ERROR", "You've already enrolled in this course or an error occurred during enrollment.");
                request.getRequestDispatcher("MainController?action=view").forward(request, response);
                System.out.println("Error in EnrollController: " + e.getMessage());
            }

        }else{
            response.sendRedirect("login.jsp");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request,response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request,response);
    }

    /**
     * Returns a short description of the servlet.
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>
}
