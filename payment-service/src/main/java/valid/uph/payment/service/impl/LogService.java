package valid.uph.payment.service.impl;

import io.minio.BucketExistsArgs;
import io.minio.GetObjectArgs;
import io.minio.MakeBucketArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.RemoveObjectArgs;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;

import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.UspPePrequestMessage;
import valid.uph.payment.model.properties.MinioProperties;

@Service
public class LogService {

    private final MinioClient minioClient;
    private final MinioProperties minioProperties;

    private static final ObjectMapper objectMapper = new ObjectMapper()
        .registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule())
        .disable(com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    private static final String PAYMENT_FAIL_BUCKET_NAME = "failed-payment";
    private static final String PAYMENT_FAIL_OBJECT_NAME = "failed-payments.txt";
    private static final Logger logger = LoggerFactory.getLogger(LogService.class);

    public LogService(MinioClient minioClient, MinioProperties minioProperties) {
        this.minioClient = minioClient;
        this.minioProperties = minioProperties;
    }

    public static void logToMinio(MinioClient minioClient, String bucket, String filename,
                                  String logContent, String status) throws Exception {
        try {
            // Get current date in YYYYMMDD format
            String dateFolder = new SimpleDateFormat("yyyyMMdd").format(new Date());

            // Define the folder structure
            String folderPath = "doku/" + dateFolder + "/" + status + "/";

            // Combine folder path and filename
            String objectName = folderPath + filename;
            // Upload the log content to MinIO
            logger.info("===============================================================================");
            logger.info("LogContent in bytes: {}", logContent);
            byte[] contentBytes = logContent.getBytes(StandardCharsets.UTF_8);
            logger.info("Uploading log to MinIO, size: {} bytes", contentBytes.length);
            logger.info("===============================================================================");

            try (ByteArrayInputStream inputStream = new ByteArrayInputStream(contentBytes)) {
                minioClient.putObject(
                    PutObjectArgs.builder()
                        .bucket(bucket)
                        .object(objectName)
                        .stream(inputStream, contentBytes.length, -1)
                        .contentType("text/plain")
                        .build()
                );
            } catch (Exception e) {
                logger.info("Error while loging message: {}", e.getMessage());
            }

        } catch (Exception e) {
            logger.info("❌ Failed to upload log to MinIO: " + e.getMessage());
        }
    }

    public static void appendFailedPayments(MinioClient minioClient, List<UspPePrequestMessage> messages) {
        if (messages == null || messages.isEmpty()) 
            return;

        try {
            boolean bucketExists = minioClient.bucketExists(
                BucketExistsArgs.builder().bucket(PAYMENT_FAIL_BUCKET_NAME).build()
            );
            if (!bucketExists) {
                minioClient.makeBucket(
                    MakeBucketArgs.builder().bucket(PAYMENT_FAIL_BUCKET_NAME).build()
                );
            }

            // Read existing content if exists
            StringBuilder sb = new StringBuilder();
            try {
                InputStream stream = minioClient.getObject(
                    GetObjectArgs.builder()
                        .bucket(PAYMENT_FAIL_BUCKET_NAME)
                        .object(PAYMENT_FAIL_OBJECT_NAME)
                        .build()
                );
                sb.append(new String(stream.readAllBytes(), StandardCharsets.UTF_8));
                stream.close();
            } catch (Exception e) {
                // File might not exist yet — ignore
                logger.info("Exception while appending failed payments: {}", e.getMessage());
            }

            logger.info("Full before append message: {}", sb.toString());

            // Append each message as a new line
            for (UspPePrequestMessage message : messages) {
                logger.info("append message: {}", message);
                sb.append(objectMapper.writeValueAsString(message)).append("\n");
            }

            logger.info("Full after append message: {}", sb.toString());

            byte[] contentBytes = sb.toString().getBytes(StandardCharsets.UTF_8);
            logger.info("Uploading log to MinIO, size: " + contentBytes.length + " bytes");

            
            try (ByteArrayInputStream inputStream = new ByteArrayInputStream(contentBytes)) {
                minioClient.putObject(
                    PutObjectArgs.builder()
                        .bucket(PAYMENT_FAIL_BUCKET_NAME)
                        .object(PAYMENT_FAIL_OBJECT_NAME)
                        .stream(inputStream, contentBytes.length, -1)
                        .contentType("text/plain")
                        .build()
                );

                logger.info("✅ Failed payments (batch) logged to MinIO");
            } catch (Exception e) {
                logger.info("Error while appending message: {}", e.getMessage());
            }
        } catch (Exception e) {
            logger.error("❌ Failed to append batch to MinIO: {}", e.getMessage(), e);
        }
    }

    public static List<UspPePrequestMessage> readAndClearFailedPayments(MinioClient minioClient) {
        List<UspPePrequestMessage> messages = new ArrayList<>();
        try {
            InputStream stream = minioClient.getObject(GetObjectArgs.builder()
                .bucket(PAYMENT_FAIL_BUCKET_NAME)
                .object(PAYMENT_FAIL_OBJECT_NAME)
                .build());

            List<String> lines = new BufferedReader(new InputStreamReader(stream))
                .lines()
                .collect(Collectors.toList());

            for (String line : lines) {
                if (!line.isBlank()) {
                    UspPePrequestMessage msg = objectMapper.readValue(line, UspPePrequestMessage.class);
                    messages.add(msg);
                }
            }

            stream.close();

            // Delete the file after reading
            minioClient.removeObject(RemoveObjectArgs.builder()
                .bucket(PAYMENT_FAIL_BUCKET_NAME)
                .object(PAYMENT_FAIL_OBJECT_NAME)
                .build());

            logger.info("✅ Read and cleared failed payments");

        } catch (Exception e) {
            if(!e.getMessage().contains("The specified key does not exist")) {
                logger.error("❌ Failed to read or clear MinIO file: {}", e.getMessage(), e);
            }else {
                logger.info("Minio Logging Failed beacuse of: {} {}", e.getMessage(), e.getStackTrace());
            }
        }

        return messages;
    }
}
