package com.EmailAutomation.Service;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendEmailWithAttachment(String[] recipients,
                                        String subject,
                                        String body,
                                        String filePath) throws Exception {

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        helper.setFrom("YOUR EMAIL");
        helper.setTo(recipients);
        helper.setSubject(subject);
        helper.setText(body,true);
        // Load file from your computer
        File file = new File(filePath);

        if (!file.exists()) {
            throw new RuntimeException("File not found at path: " + filePath);
        }

        // Attach the file
        helper.addAttachment(file.getName(), new FileSystemResource(file));

        // Send email
        mailSender.send(message);

        System.out.println("Email sent successfully with attachment: " + file.getName());
    }
}
