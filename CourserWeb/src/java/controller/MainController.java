package controller;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/**
 * Lớp này dùng để điều phối các request dựa trên tham số "action" gửi lên từ client
 * Tùy vào giá trị của "action", request sẽ được chuyển tiếp (forward) đến các servlet hoặc trang JSP tương ứng
 * @author admin
 */
public class MainController extends HttpServlet {

    public void processRequest(HttpServletRequest request, HttpServletResponse response) throws UnsupportedEncodingException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        String url="error.jsp";
        try{
            //lay value cua nut submit
            String ac=request.getParameter("action");
            //neu ac null thi gan mac dinh la HOME
            if(ac==null){
                ac="HOME";
            }
            switch(ac){
                case "HOME":
                    url="CourseListController";
                    break;
                case "login":
                    url="LoginController"; //forward den LoginController de xu ly
                    break;
                case "register":
                    url="RegisterController"; //forward den RegisterController de xu ly
                    break;
                case "logout":
                    url="LogoutController"; //forward den LogoutController de xu ly
                    break;
                case "view":
                    url="ViewCourseDetail"; //forward den ViewCourseDetail de xu ly
                    break;
                case "enroll":
                    url="EnrollController"; //forward den EnrollController de xu ly
                    break;
                case "my-learning":
                    url="EnrolledCouresListController"; //forward den EnrolledCoursesController de xu ly
                    break;
                case "adminDashboard":
                    url="admindashboard.jsp"; //forward den AdminDashboardController de xu ly
                    break;
                case "AdminManageUsers":
                    url="AdminManagementUsersController"; //forward den AdminManageUsersController de xu ly
                    break;
                case "AdminManageCourses":
                    url="AdminManagementCoursesController"; //forward den AdminManageCoursesController de xu ly
                    break;
                case "Add Course":
                    url="AddCourseController"; //forward den AddCourseController de xu ly
                    break;
                case "Add User":
                    url="AddUserController"; //forward den AddUserController de xu ly
                    break;
                case "edit-course":
                    url="EditCourseController"; //forward den EditCourseController de xu ly
                    break;
                case  "edit-user":
                    url="EditUserController";
                    break;
                case "delete-course":
                    url="DeleteCourseController";
                    break;
                case "delete-user":
                    url="DeleteUserController";
                    break;
                case "Update Course":
                    url="UpdateCourseController";
                    break;
                case "Update User":
                    url="UpdateUserController";
                    break;
                case "Update Profile":
                    url="UpdateProfileController";
                    break;
                case "viewprofile":
                    url="ViewProfileController";
                    break;
                case "viewlogin":
                    url="ViewLoginController";
                    break;
                case "viewregister":
                    url="register.jsp";
                    break;
                case "my-registration":
                    url="CourseRegistrationController";
                    break;
                case "cancel":
                    url="CancelRegistrationController";
                    break;
                case "statistic":
                    url="StatisticController";
                    break;
                case "verify":
                    url="VerifyEmailController";
                    break;
                case "order":
                    url="OrderController";
                    break;

            }
        }catch(Exception e){
            e.printStackTrace();
        }
        finally{
            try{
                request.getRequestDispatcher(url).forward(request, response);
                // url là đường dẫn đến servlet hoặc trang JSP mà bạn muốn chuyển tiếp đến sau khi xử lý action
                //vd url là "LoginController" để chuyển tiếp đến servlet LoginController, hoặc "home.jsp" để chuyển tiếp đến trang home.jsp
                // mỗi servlet sẽ có 1 đường dẫn riêng, bạn cần đảm bảo rằng đường dẫn này phải đúng với URL pattern đã được định nghĩa trong servlet đó
            }catch(Exception e){
                e.printStackTrace();
            }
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