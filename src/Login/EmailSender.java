package Login;

import java.util.Properties;
import java.util.Random;
import javax.mail.*;
import javax.mail.internet.*;

public class EmailSender {
    // Email configuration
    private static final String FROM_EMAIL = "lamqaqs103@gmail.com"; // Replace with your email
    private static final String PASSWORD = "gokc bamy kbyi svxz"; // Replace with your app password
    
    /**
     * Generate a random verification code
     * @return A 6-digit verification code
     */
    public static String generateVerificationCode() {
        Random random = new Random();
        int code = 100000 + random.nextInt(900000); // 6-digit code
        return String.valueOf(code);
    }
    
    /**
     * Send verification code to the specified email
     * @param toEmail Recipient email address
     * @param verificationCode The verification code to send
     * @return true if email was sent successfully, false otherwise
     */
    public static boolean sendVerificationEmail(String toEmail, String verificationCode) {
        // Set mail properties
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        
        // Create session with authenticator
        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(FROM_EMAIL, PASSWORD);
            }
        });
        
        try {
            // Create message
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(FROM_EMAIL));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            message.setSubject("Mã xác nhận đăng ký");
            
            // Create email content
            String emailContent = "Xin chào,\n\n"
                + "Cảm ơn bạn đã đăng ký tài khoản. Mã xác nhận của bạn là:\n\n"
                + verificationCode + "\n\n"
                + "Vui lòng nhập mã này để hoàn tất quá trình đăng ký.\n\n"
                + "Trân trọng,\nTravel Guide";
            
            message.setText(emailContent);
            
            // Send message
            Transport.send(message);
            return true;
        } catch (MessagingException e) {
            e.printStackTrace();
            return false;
        }
    }
}
