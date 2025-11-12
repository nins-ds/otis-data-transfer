package gce.otis.data_transfer.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import gce.otis.data_transfer.model.CiscoEOXMigrationDetailsGCE;
import gce.otis.data_transfer.repository.CiscoEOXMigrationDetailsGCERepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@Slf4j
public class CiscoEOXMigrationDetailsService implements DataFetcherService {

    @Value("${cisco.eox.migration.url}")
    private String dataInserterUrl;

    private final CiscoEOXMigrationDetailsGCERepository ciscoEOXMigrationDetailsGCERepository;

    private final DataTransferUtil dataTransferUtil;

    public CiscoEOXMigrationDetailsService(CiscoEOXMigrationDetailsGCERepository ciscoEOXMigrationDetailsGCERepository, DataTransferUtil dataTransferUtil) {
        this.ciscoEOXMigrationDetailsGCERepository = ciscoEOXMigrationDetailsGCERepository;
        this.dataTransferUtil = dataTransferUtil;
    }

    @Override
    public void fetchDataAndSend() throws JsonProcessingException {

        log.info("fetching data from the database...");
        // Log the start time
        Instant start = Instant.now();
        log.info("Data fetching started at: {}", start);

        List<CiscoEOXMigrationDetailsGCE> data = ciscoEOXMigrationDetailsGCERepository.findAll();
        log.info("fetch successful for {} record(s)", data.size());

        // Log the end time and calculate the duration
        Instant end = Instant.now();
        long duration = java.time.Duration.between(start, end).toMillis();
        log.info("Data fetching completed at: {}. Time taken: {} ms", end, duration);

        // Convert to JSON
        String jsonData = dataTransferUtil.convertToJson(data);
        log.info("converting successful");
        // Send JSON to Application 2
        log.info("sending JSON to data-inserting api");
        dataTransferUtil.sendJsonToApplication2(jsonData, dataInserterUrl);
    }

    // Fetch records updated in the last 7 days
    public void fetchUpdatedRecordsFromLast7Days() throws JsonProcessingException {
        // Get the date 7 days ago as a String in the format of your modifiedDate
        LocalDateTime sevenDaysAgo = LocalDateTime.now().minusDays(7);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"); // Adjust format as needed
        String sevenDaysAgoStr = sevenDaysAgo.format(formatter);

        log.info("fetching data from the database...");
        // Log the start time
        Instant start = Instant.now();
        log.info("Data fetching started at: {}", start);

        // Fetch records using the string comparison
        List<CiscoEOXMigrationDetailsGCE> data = ciscoEOXMigrationDetailsGCERepository.findByModifiedDateAfter(sevenDaysAgoStr);

        log.info("fetch successful for {} record(s)", data.size());

        // Log the end time and calculate the duration
        Instant end = Instant.now();
        long duration = java.time.Duration.between(start, end).toMillis();
        log.info("Data fetching completed at: {}. Time taken: {} ms", end, duration);

        // Convert to JSON
        String jsonData = dataTransferUtil.convertToJson(data);
        log.info("converting successful");
        // Send JSON to Application 2
        log.info("sending JSON to data-inserting api");
        dataTransferUtil.sendJsonToApplication2(jsonData, dataInserterUrl);
    }
}
