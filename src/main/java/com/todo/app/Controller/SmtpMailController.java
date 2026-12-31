package com.todo.app.Controller;

import com.todo.app.Dto.EmailDetails;
import com.todo.app.Service.SmtpMailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/smtp/email")
public class SmtpMailController {

    @Autowired
    private SmtpMailService smtpMailService;

    @PostMapping("/send-mail")
    public String sendMail(@RequestBody EmailDetails emailDetails){
        String status = smtpMailService.sendEmail(emailDetails);
        return status;
    }

    @PostMapping("/send-mail-with-attachment")
    public String sendMailWithAttachment(@RequestBody EmailDetails emailDetails){
        String status = smtpMailService.sendMailWithAttachment(emailDetails);
        return status;
    }
}