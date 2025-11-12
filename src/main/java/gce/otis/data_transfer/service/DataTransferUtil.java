package gce.otis.data_transfer.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@Slf4j
public class DataTransferUtil {


    private final ObjectMapper objectMapper;

    private final RestTemplate restTemplate;

    public DataTransferUtil(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
        this.objectMapper = new ObjectMapper();
    }

    public <T> String convertToJson(T data) throws JsonProcessingException {
        // Convert data to JSON using ObjectMapper
        return objectMapper.writeValueAsString(data);
    }


    public void sendJsonToApplication2(String jsonData, String dataInserterUrl) {

        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");
        HttpEntity<String> request = new HttpEntity<>(jsonData, headers);
        restTemplate.exchange(dataInserterUrl, HttpMethod.POST, request, String.class);

    }
}
