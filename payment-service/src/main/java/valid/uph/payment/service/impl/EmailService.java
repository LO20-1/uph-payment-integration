package valid.uph.payment.service.impl;

import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Properties;
import java.util.regex.Pattern;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import valid.uph.payment.model.dto.PsMsgCatDefineDto;
import valid.uph.payment.model.dto.PsSfWpEmailDto;
import valid.uph.payment.model.properties.MailProperties;
import valid.uph.payment.model.properties.OpcServiceProperties;

@Service
@RequiredArgsConstructor
public class EmailService {

    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);
    private final OpcServiceProperties opcServiceProperties;
    private final MailProperties mailProperties;
    private final RestTemplate restTemplate;
    private final Environment env;

    public void sendEmailSuccess(String institution, String acadCareer, String emailType,
                                 String orderNumber, String payChannelName, String name,
                                 String studentId, String acadProgDescr, BigDecimal totalAmount,
                                 List<String> feeDescr, List<BigDecimal> feeAmount,
                                 BigDecimal extraAdmFee, String emailAddr) {

        List<PsSfWpEmailDto> psSfWpEmailDtoList =
            findEmailProps(institution, acadCareer, emailType);

        if (psSfWpEmailDtoList.isEmpty()) {
            return;
        }

        PsSfWpEmailDto source = psSfWpEmailDtoList.get(0);
        Long msgNbr = source.getMessageNbr();
        Long msgSetNbr = source.getMessageSetNbr();
        String emailSender = source.getEmailAddr();
        String subject = source.getWlSubject();
        String emailCC = source.getEmailCc();
        String emailBCC = source.getEmailBcc();
        String password = source.getPassword();
        String smtpHost = source.getSmtpHostname();
        int smtpPort = source.getSmtpPort();
        String encryptMode = source.getEncryptMode();
        
        if(!String.join(",", env.getActiveProfiles()).equals("Production")) {
            emailSender = "noreply@enamdua.id";
            emailCC = "";
            emailBCC = "fariz@val.id"; 
            emailAddr = "jethro@val.id";
        } 

        List<PsMsgCatDefineDto> psMsgCatDefineDtoList = findEmailDescr(msgSetNbr, msgNbr);

        String emailBody = "";

        if (!psMsgCatDefineDtoList.isEmpty()) {
            emailBody = psMsgCatDefineDtoList.get(0).getDescrLong();
        }

        String emailDate = LocalDateTime.now()
            .format(DateTimeFormatter.ofPattern("dd-MMMM-yyyy HH:mm:ss", Locale.ENGLISH));
        String totalFormatted = String.format("Rp. %,.2f", totalAmount);

        StringBuilder trxDetails = new StringBuilder();
        for (int i = 0; i < feeDescr.size(); i++) {
            trxDetails.append(feeDescr.get(i)).append(" sebesar Rp. ")
                .append(String.format("%,.2f", feeAmount.get(i))).append("<br/>");
        }
        if (extraAdmFee.compareTo(BigDecimal.ZERO) > 0) {
            trxDetails.append("Administration Fee sebesar Rp. ")
                .append(String.format("%,.2f", extraAdmFee)).append("<br/>");
        }

        emailBody = emailBody.replace("%a", emailDate).replace("%b", orderNumber)
            .replace("%c", payChannelName).replace("%d", name).replace("%e", studentId)
            .replace("%f", acadProgDescr).replace("%g", "SUKSES").replace("%h", totalFormatted)
            .replace("%i", trxDetails.toString());

        sendEmail(emailSender, password, smtpHost, smtpPort, encryptMode, subject, emailBody,
            emailAddr, name, emailCC, emailBCC);
    }

    public void sendEmailFail(String institution, String acadCareer, String emailType,
                              String orderNumber, String payChannelName, String name,
                              String studentId, String acadProgDescr, BigDecimal totalAmount,
                              List<String> feeDescr, List<BigDecimal> feeAmount,
                              BigDecimal extraAdmFee, String emailAddr) {

        List<PsSfWpEmailDto> psSfWpEmailDtoList =
            findEmailProps(institution, acadCareer, emailType);

        if (psSfWpEmailDtoList.isEmpty()) {
            return;
        }
        PsSfWpEmailDto source = psSfWpEmailDtoList.get(0);
        Long msgNbr = source.getMessageNbr();
        Long msgSetNbr = source.getMessageSetNbr();
        String emailSender = source.getEmailAddr();
        String subject = source.getWlSubject();
        String emailCC = source.getEmailCc();
        String emailBCC = source.getEmailBcc();
        String password = source.getPassword();
        String smtpHost = source.getSmtpHostname();
        int smtpPort = source.getSmtpPort();
        String encryptMode = source.getEncryptMode();
        
        if(!String.join(",", env.getActiveProfiles()).equals("Production")) {
            emailSender = "noreply@enamdua.id";
            emailCC = "";
            emailBCC = "fariz@val.id"; 
            emailAddr = "jethro@val.id";
        } 

        List<PsMsgCatDefineDto> psMsgCatDefineDtoList = findEmailDescr(msgSetNbr, msgNbr);


        String emailBody = "";

        if (psMsgCatDefineDtoList.isEmpty()) {
            return;
        }
        emailBody = psMsgCatDefineDtoList.get(0).getDescrLong();
        String emailDate = LocalDateTime.now()
            .format(DateTimeFormatter.ofPattern("dd-MMMM-yyyy HH:mm:ss", Locale.ENGLISH));
        String totalFormatted = String.format("Rp. %,.2f", totalAmount);

        StringBuilder trxDetails = new StringBuilder();
        for (int i = 0; i < feeDescr.size(); i++) {
            trxDetails.append(feeDescr.get(i)).append(" sebesar Rp. ")
                .append(String.format("%,.2f", feeAmount.get(i))).append("<br/>");
        }
        if (extraAdmFee.compareTo(BigDecimal.ZERO) > 0) {
            trxDetails.append("Administration Fee sebesar Rp. ")
                .append(String.format("%,.2f", extraAdmFee)).append("<br/>");
        }

        emailBody = emailBody.replace("%a", emailDate).replace("%b", orderNumber)
            .replace("%c", payChannelName).replace("%d", name).replace("%e", studentId)
            .replace("%f", acadProgDescr).replace("%g", "GAGAL").replace("%h", totalFormatted)
            .replace("%i", trxDetails.toString());

        sendEmail(emailSender, password, smtpHost, smtpPort, encryptMode, subject, emailBody,
            emailAddr, name, emailCC, emailBCC);
    }

    //use param fro smtp
    private void sendEmail(String username, String password, String host, int port,
                           String encryption, String subject, String body, String to, String name,
                           String cc, String bcc) {

        JavaMailSenderImpl sender = new JavaMailSenderImpl();
        
        sender.setHost(host);
        sender.setPort(port);
        sender.setUsername(username);
        sender.setPassword(password);

        if(!String.join(",", env.getActiveProfiles()).equals("Production")) {
            sender.setHost(mailProperties.getHost());
            sender.setPort(mailProperties.getPort());
            sender.setUsername(mailProperties.getUsername());
            sender.setPassword(mailProperties.getPassword());
        } 

        Properties props = sender.getJavaMailProperties();
        props.put("mail.smtp.auth", "true");

        if ("tls".equalsIgnoreCase(encryption)) {
            props.put("mail.smtp.starttls.enable", "true");
        } else if ("ssl".equalsIgnoreCase(encryption)) {
            props.put("mail.smtp.socketFactory.port", port);
            props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
            props.put("mail.smtp.ssl.enable", "true");
            props.put("mail.smtp.ssl.checkserveridentity", "true");
        }

        // Optional but can help
        props.put("mail.debug", "true");

        MimeMessage message = sender.createMimeMessage();

        try {
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            helper.setFrom(new InternetAddress(username, "FINANCE (do not reply) UPH"));
            helper.setTo(new InternetAddress(to, name));
            helper.setSubject(subject);
            helper.setText(body, true);

            message.addHeader("X-SES-CONFIGURATION-SET", "noreply-enamdua-send-cfg");
            if (cc != null) {
                for (String c : cc.split(",")) {
                    if (isValidEmail(c)) {
                        helper.addCc(c.trim());
                    }
                }
            }

            if (bcc != null) {
                for (String b : bcc.split(",")) {
                    if (isValidEmail(b)) {
                        helper.addBcc(b.trim());
                    }
                }
            }

            sender.send(message);
        } catch (Exception e) {
            throw new RuntimeException("Failed to send email: " + e.getMessage(), e);
        }
    }

    private boolean isValidEmail(String email) {
        return EmailValidator.isValid(email);
    }

    public List<PsMsgCatDefineDto> findEmailDescr(Long setNbr, Long msgNbr) {
        List<PsMsgCatDefineDto> psMsgCatDefineDtoList = new ArrayList<>();

        String OPCS_BASE_URL = opcServiceProperties.getOpcsUrl();

        String url =
            String.format("%s/opcs/sysadm/msgdefine/email-descr?setNbr=%s&msgNbr=%s", OPCS_BASE_URL,
                setNbr, msgNbr);
        logger.info(String.format("Requesting email descr with URL: %s", url));

        try {
            ResponseEntity<List<PsMsgCatDefineDto>> responseEntity =
                restTemplate.exchange(url, HttpMethod.GET, null,
                    new ParameterizedTypeReference<>() {
                    });

            if (responseEntity.getBody() != null) {
                psMsgCatDefineDtoList = responseEntity.getBody();
            }

        } catch (Exception ex) {
            logger.info(
                String.format("Error occurred while fetching email descr : %s", ex.getMessage()));
        }

        return psMsgCatDefineDtoList;
    }

    public List<PsSfWpEmailDto> findEmailProps(String institution, String acadCareer, String type) {
        List<PsSfWpEmailDto> psSfWpEmailDtoList = new ArrayList<>();

        String OPCS_BASE_URL = opcServiceProperties.getOpcsUrl();

        String url =
            String.format("%s/opcs/sysadm/wpemail/find-inst?institution=%s&acadCareer=%s&type=%s",
                OPCS_BASE_URL, institution, acadCareer, type);
        logger.info(String.format("Requesting wp email with URL: %s", url));

        try {
            ResponseEntity<List<PsSfWpEmailDto>> responseEntity =
                restTemplate.exchange(url, HttpMethod.GET, null,
                    new ParameterizedTypeReference<>() {
                    });

            if (responseEntity.getBody() != null && !responseEntity.getBody().isEmpty()) {
                psSfWpEmailDtoList = responseEntity.getBody();
            }else{
                logger.info("wp email was not found - cancel sending email");
            }

        } catch (Exception ex) {
            logger.info(
                String.format("Error occurred while fetching wp email: %s", ex.getMessage()));
        }

        return psSfWpEmailDtoList;
    }

    public class EmailValidator {
        private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,6}$", Pattern.CASE_INSENSITIVE);

        public static boolean isValid(String email) {
            return email != null && EMAIL_PATTERN.matcher(email).matches();
        }
    }
}

