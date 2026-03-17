package controller;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(name="LogoutController", urlPatterns={"/LogoutController"})
public class LogoutController extends HttpServlet {
    public void processRequest(HttpServletRequest request, HttpServletResponse response) {
        // how to logout: xoa session
        try {
            HttpSession session = request.getSession(false); // Lấy session hiện tại, nếu không tồn tại thì trả về null
            if (session != null) {
                session.invalidate(); // Hủy session để đăng xuất
                response.sendRedirect("MainController?action=HOME"); // Chuyển hướng về trang home sau khi đăng xuất
            }
        } catch (IOException e) {
            System.out.println("Error in LogoutController: " + e.getMessage());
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
