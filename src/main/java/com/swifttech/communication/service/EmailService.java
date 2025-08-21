package com.swifttech.communication.service;

/*
 * @Created At 03/03/2024
 * @Author suroj.awal
 */

import com.swifttech.communication.payload.request.CommunicationRequest;
import com.swifttech.communication.record.EmailRecord;
import com.swifttech.core.exception.RemitException;
import groovy.text.SimpleTemplateEngine;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
@RequiredArgsConstructor
public class EmailService {

    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);

    @Value("${spring.mail.username}")
    private String emailFrom;

    private final JavaMailSender emailSender;
    private static final SimpleTemplateEngine engine = new SimpleTemplateEngine();

    public void sendEmail(CommunicationRequest request, EmailRecord emailRecord) throws RemitException {
        MimeMessage mimeMessage = emailSender.createMimeMessage();
        try {
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");
            helper.setFrom("GME Remittance<" + emailFrom + ">");
            helper.setTo(request.getEmail());
            helper.setSubject(emailRecord.subject());
            String htmlContent = engine.createTemplate(emailRecord.body()).make(request.getData()).toString();
            helper.setText(htmlContent, true);
            emailSender.send(mimeMessage);
            logger.info("Message sent successfully to {}", request.getEmail());
        } catch (MessagingException | ClassNotFoundException | IOException e) {
            // Handle the MessagingException
            throw new RemitException(e);
        }
    }
}
