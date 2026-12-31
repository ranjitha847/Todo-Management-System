package com.todo.app.ServiceImpl;

import com.todo.app.Dto.EmailDetails;
import com.todo.app.Service.SmtpMailService;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.File;

@Service
public class SmtpMailServiceImpl  implements SmtpMailService {
    @Autowired
    JavaMailSender javaMailSender;

    @Value("${spring.mail.username}")
    String sender;

//   payload  {
//        "recipient" :"ranjithan847@gmail.com",
//            "msgBody" : " SMTP mail body ",
//            "subject" :"SMTP email with attachment ",
//            "attachment":"C:/Users/Ranjitha/Downloads/img.webp"
//    }

    @Override
    public String sendEmail(EmailDetails emailDetails) {
        try {
            SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
            simpleMailMessage.setFrom(sender);
            simpleMailMessage.setTo(emailDetails.getRecipient());
            simpleMailMessage.setSubject(emailDetails.getSubject());
            simpleMailMessage.setText(emailDetails.getMsgBody());

            javaMailSender.send(simpleMailMessage);
            System.out.println(" email sent");
            return "Mail sent successfully";
        } catch (Exception e) {
            System.out.println(" email not sent");
            return e.getMessage();
        }

    }

    @Override
    public String sendMailWithAttachment(EmailDetails emailDetails) {

        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper mimeMessageHelper;

        try {
            mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);
            mimeMessageHelper.setFrom(sender);
            mimeMessageHelper.setTo(emailDetails.getRecipient());
            mimeMessageHelper.setSubject(emailDetails.getSubject());
            mimeMessageHelper.setText(emailDetails.getMsgBody());

            // Adding the attachment
            FileSystemResource file = new FileSystemResource(new File(emailDetails.getAttachment()));
            mimeMessageHelper.addAttachment(file.getFilename(),file);
            javaMailSender.send(mimeMessage);
            return "Mail sent with attachment successfully";
        } catch (Exception e) {
            System.out.println(" email not sent with attachment");
            return e.getMessage();
        }

    }


    //    @Scheduled(fixedRate = 1000)  // sent email for every second
//    @Scheduled(fixedDelay = 2000) //sent email every 2 min
//    @Scheduled(fixedDelay = 2000, initialDelay = 3000)
//    @Scheduled(cron = "1 * * * * *")
    public String sendScheduledEmail() {
        try {
            SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
            simpleMailMessage.setFrom(sender);
//            simpleMailMessage.setTo(emailDetails.getRecipient());
//            simpleMailMessage.setSubject(emailDetails.getSubject());
//            simpleMailMessage.setText(emailDetails.getMsgBody());


//            for Scheduling email
            simpleMailMessage.setTo("ranjithn847@gmail.com");
            simpleMailMessage.setSubject("Scheduling email from SMTP");
            simpleMailMessage.setText("Scheduling email");

            javaMailSender.send(simpleMailMessage);
            System.out.println(" email sent");
            return "Mail sent successfully";
        } catch (Exception e) {
            System.out.println(" email not sent");
            return e.getMessage();
        }

    }
}
