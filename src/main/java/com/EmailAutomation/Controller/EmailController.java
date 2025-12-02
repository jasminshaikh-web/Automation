package com.EmailAutomation.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import com.EmailAutomation.Service.EmailService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/email")
public class EmailController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/send")
    public String sendEmail() {
        try {
            String[] recipients = {
                    "example@gmail.com"
            };
           String body = "<p>Hello,</p>"
                    + "<p>I am an experienced <b>Java Developer</b> with 4.1 years of hands-on experience in building scalable applications using <b>Java, Spring Boot, and JUnit</b>.<br>"
                    + "I have worked extensively on <b>Microservices architecture, RESTful APIs</b>, and have contributed to projects across <b>different domains</b>, delivering high-quality solutions.</p>"
                    + "<p><b>Some highlights of my expertise:</b></p>"
                    + "<ul>"
                    + "<li><b>Java & Spring Boot:</b> 4 years of professional experience developing robust applications</li>"
                    + "<li><b>Microservices & REST APIs:</b> Designed and implemented modular, scalable services</li>"
                    + "<li><b>Unit Testing:</b> Strong experience with JUnit to ensure code reliability</li>"
                    + "<li><b>Cross-Domain Experience:</b> Worked in multiple domains, adapting quickly to new technologies and business requirements</li>"
                    + "</ul>"
                    + "<p>I am actively looking for opportunities where I can leverage my skills and contribute to impactful projects. You can view my work and professional profile here:</p>"
                    + "<ul>"
                    + "<li><b>GitHub:</b> <a href='https://github.com/jasminshaikh-web/Issue-Tracker'>https://github.com/jasminshaikh-web/Issue-Tracker</a></li>"
                    + "<li><b>LinkedIn:</b> <a href='https://www.linkedin.com/in/jasmin-shaikh-25226913a/'>https://www.linkedin.com/in/jasmin-shaikh-25226913a/</a></li>"
                    + "</ul>"
                    + "<p>I would be glad to connect and discuss how I can add value to your team. Please feel free to reach out at your convenience.</p>"
                    + "<p>Thank you for your time and consideration.</p>"
                    + "<p>Best regards,<br>Jasmin Shaikh<br></p>";


            emailService.sendEmailWithAttachment(
                    recipients,
                    "Experienced Java Developer – 4+ Years – Open for Opportunities",
                    body,
                    "E:/Jasmin/Jasmin_Shaikh_Resume.pdf"     // <--- Your file path
            );

            return "Email sent!";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

}

