package controller;


import dao.CheckoutServiceDAO;
import dao.OrderDAO;
import dao.OrderDetailDAO;
import dto.OrderDetail;
import dto.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet (name = "OrderController", urlPatterns = {"/OrderController"})
public class OrderController extends HttpServlet {

     protected void processRequest(HttpServletRequest request, HttpServletResponse response)
             throws ServletException, IOException {
         request.setCharacterEncoding("UTF-8");
         response.setContentType("text/html;charset=UTF-8");

         try {
             String price = request.getParameter("price");
             String courseID = request.getParameter("courseID");
             int courseIDInt = Integer.parseInt(courseID);
             if(price==null){
                 request.getRequestDispatcher("ViewCourseDetail").forward(request,response);
                 return;
             }
             Double priceDouble = Double.parseDouble(price);
             HttpSession session = request.getSession();
             User user = (User) session.getAttribute("User");
                if(user==null){
                    request.getRequestDispatcher("login.jsp").forward(request,response);
                    return;
                }else{
                    CheckoutServiceDAO checkoutServiceDAO = new CheckoutServiceDAO();
                    int orderID = checkoutServiceDAO.processCheckout(user.getUserId(), courseIDInt, priceDouble);
                    if(orderID > 0){
                        request.getRequestDispatcher("ajaxServlet").forward(request,response);
                    }else {
                        String errorMessage = "Failed to process order. Please try again.";
                        request.setAttribute("ERROR_MESSAGE", errorMessage);
                        request.getRequestDispatcher("error.jsp").forward(request, response);
                    }
                }


         } catch (Exception e) {
             e.printStackTrace();
         }
     }

     @Override
     protected void doGet(HttpServletRequest request, HttpServletResponse response)
             throws ServletException, IOException {
         processRequest(request, response);
     }

     @Override
     protected void doPost(HttpServletRequest request, HttpServletResponse response)
             throws ServletException, IOException {
         processRequest(request, response);
     }
}
