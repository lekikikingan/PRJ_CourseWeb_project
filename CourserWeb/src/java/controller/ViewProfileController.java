package controller;

import dao.UserManagerDAO;
import dto.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(name = "ViewProfileController", urlPatterns = {"/ViewProfileController"})
public class ViewProfileController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {


        HttpSession session = request.getSession(false);
        // session = null when chưa login, session != null khi đã login rồi
        User u = (session != null) ? (User) session.getAttribute("User") : null;

        if (u!= null) {
            // 2. Chạy xuống DB lấy nguyên 1 cục Object User chứa dữ liệu MỚI NHẤT
            UserManagerDAO dao = new UserManagerDAO();
            User currentUser = dao.getUserByID(u.getUserId());

            // 3. Đóng gói cái Object đó, dán cho nó cái nhãn tên là "USER_INFO"
            request.setAttribute("USER_INFO", currentUser);

            // 4. "Đá" request kèm cục dữ liệu này sang trang JSP để hiển thị
            request.getRequestDispatcher("change-profile.jsp").forward(request, response);
        } else {
            // Nếu chưa login thì đuổi về trang đăng nhập
            response.sendRedirect("login.jsp");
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




