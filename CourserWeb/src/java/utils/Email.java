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


    public void sendMail(String from, String to) {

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
            msg.setSubject("Test email from Java");

            msg.setText("This is a test email sent from Java program using JavaMail API.", "UTF-8");
            // thời gian gửi
            msg.setSentDate(new java.util.Date());
            // Gửi mail
            Transport.send(msg);
        }catch(Exception e) {
            e.printStackTrace();
        }

    }
}

