package valid.uph.payment.service.impl;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class HttpCallService {

    private static final Logger logger = LoggerFactory.getLogger(HttpCallService.class);
    private final RestTemplate restTemplate;

    public <T> T invokeOpcsService(String baseUrl, String path, HttpMethod method, Object request,
                                   ParameterizedTypeReference<T> typeReference) {

        HttpEntity<?> entity = null;

        if (request != null) {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("x-api-key", "e78f531c-b0d6-4d03-b74d-236834d4b7c0");
            entity = new HttpEntity<>(request, headers);
        }

        String url = String.format("%s%s", baseUrl, path);
        logger.info("Requesting data from OPCS with URL: {}", url);

        try {
            ResponseEntity<T> responseEntity =
                restTemplate.exchange(url, method, entity, typeReference);

            return responseEntity.getBody();

        } catch (Exception ex) {
            logger.warn("Error occurred while fetching data from OPCS: {}", ex.getMessage());
        }

        return null;
    }
}
