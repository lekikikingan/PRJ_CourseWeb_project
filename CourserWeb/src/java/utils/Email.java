package utils;



import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Properties;


/**
 *
 * @author admin
 */
public class Email {
    //Pass: trnk kjdb kfez upxk
    //Email: nganlkss170814@fpt.edu.vn
    //lekikingan@gmail.com


    public void sendMail(String from, String to, String token) {

        final String pass = "trnkkjdbkfezupxk";

        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587"); //TSL 587
        props.put("mail.smtp.auth", "true");

        props.put("mail.smtp.starttls.enable", "true");

        // create Authenticator
        Authenticator auth = new Authenticator() {
            @Override
            protected javax.mail.PasswordAuthentication getPasswordAuthentication() {
                return new javax.mail.PasswordAuthentication(from, pass);
            }
        };

        //phiên làm việc
        Session session = Session.getInstance(props, auth);


        MimeMessage msg = new MimeMessage(session);
        try{
            msg.addHeader("Content-type", "text/HTML; charset=UTF-8");
            // người gửi
            msg.setFrom(from);
            // người nhận
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to, false));
            // 1. Tạo đường link chứa cái token của user
// Lưu ý: Đổi "TenProject" thành đúng tên thư mục project của bạn
            String verifyLink = "http://localhost:8082/CourserWeb_war_exploded/MainController?action=verify&token=" + token;

// 2. Viết HTML. Nhìn cái thẻ <a> bên dưới nhé, mình dùng inline-CSS để biến nó thành cái nút
            String htmlContent = "<div style='font-family: Arial, sans-serif; padding: 20px;'>"
                    + "<h2>Chào mừng bạn!</h2>"
                    + "<p>Vui lòng nhấn vào nút bên dưới để xác nhận địa chỉ email của bạn:</p>"
                    + "<br>"
                    + "<a href='" + verifyLink + "' "
                    + "style='background-color: #28a745; color: white; padding: 12px 20px; "
                    + "text-decoration: none; border-radius: 5px; font-weight: bold; display: inline-block;'>"
                    + "Xác Nhận Email</a>"
                    + "<br><br>"
                    + "<p>Hoặc copy đường link này dán vào trình duyệt: <br>" + verifyLink + "</p>"
                    + "</div>";

// 3. Báo cho thư viện JavaMail biết đây là thư HTML, không phải thư Text bình thường
            msg.setContent(htmlContent, "text/html; charset=UTF-8");
            Transport.send(msg);
        }catch(Exception e) {
            e.printStackTrace();
        }

    }
}

