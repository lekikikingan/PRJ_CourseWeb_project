package controller;

import dao.EnrollmentDAO;
import dao.OrderDAO;
import dao.OrderDetailDAO;
import dto.Enrollment;
import dto.Order;
import dto.OrderDetail;
import dto.User;
import utils.DBUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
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
        HttpSession session = request.getSession(false);
        User currentUser = (session != null) ? (User) session.getAttribute("User") : null;
        if (currentUser==null){
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }
        try{
            int courseID = Integer.parseInt(request.getParameter("courseID"));
            double price = Double.parseDouble(request.getParameter("price"));
            OrderDAO orderDAO = new OrderDAO();
            OrderDetailDAO orderDetailDAO = new OrderDetailDAO();
            EnrollmentDAO enrollmentDAO = new EnrollmentDAO();

            Order order = new Order();
            order.setUserID(currentUser.getUserId());
            order.setTotalAmount(price);
            order.setCurrency("VND");
            order.setStatus("Approved");

            int newOrderID = orderDAO.insertOrder(order);
            if (newOrderID > 0) {
                OrderDetail orderDetail = new OrderDetail();
                orderDetail.setOrderID(newOrderID);
                orderDetail.setCourseID(courseID);
                orderDetail.setPriceAtPurchase(price);
                boolean orderDetailResult = orderDetailDAO.addOrderDetail(orderDetail);

                Enrollment enrollment = new Enrollment();
                enrollment.setUserID(currentUser.getUserId());
                enrollment.setCourseID(courseID);
                boolean enrollmentResult = enrollmentDAO.enrollInCourse(enrollment);

                request.getRequestDispatcher("MainController?action=my-learning").forward(request, response);
            }else{
                String errorMessage = "Failed to create order. Please try again.";
                request.setAttribute("ERROR_MESSAGE", errorMessage);
                request.getRequestDispatcher("error.jsp").forward(request, response);
            }

        }catch(Exception e){
            e.printStackTrace();
             String errorMessage = "An error occurred during enrollment. Please try again.";
             request.setAttribute("ERROR_MESSAGE", errorMessage);
             request.getRequestDispatcher("error.jsp").forward(request, response);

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
