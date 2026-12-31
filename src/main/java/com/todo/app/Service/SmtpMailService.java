package com.todo.app.Service;

import com.todo.app.Dto.EmailDetails;

public interface SmtpMailService {
    String sendEmail(EmailDetails emailDetails);

    String sendMailWithAttachment(EmailDetails emailDetails);
}
