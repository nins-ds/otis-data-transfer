package gce.otis.data_transfer.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import gce.otis.data_transfer.model.CiscoEOXRecordsGCE;
import gce.otis.data_transfer.repository.CiscoEOXRecordsGCERepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@Slf4j
public class CiscoEOXRecordsService implements DataFetcherService {

    @Value("${cisco.eox.records.url}")
    private String dataInserterUrl;

    private final CiscoEOXRecordsGCERepository ciscoEOXRecordsGCERepository;

    private final DataTransferUtil dataTransferUtil;

    public CiscoEOXRecordsService(CiscoEOXRecordsGCERepository ciscoEOXRecordsGCERepository, DataTransferUtil dataTransferUtil) {
        this.ciscoEOXRecordsGCERepository = ciscoEOXRecordsGCERepository;
        this.dataTransferUtil = dataTransferUtil;
    }

    @Override
    public void fetchDataAndSend() throws JsonProcessingException {

        log.info("fetching data from the database...");
        // Log the start time
        Instant start = Instant.now();
        log.info("Data fetching started at: {}", start);

        List<CiscoEOXRecordsGCE> data = ciscoEOXRecordsGCERepository.findAll();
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
        List<CiscoEOXRecordsGCE> data = ciscoEOXRecordsGCERepository.findByModifiedDateAfter(sevenDaysAgoStr);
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


    // method for batch processing
    public void fetchDataInBatchesAndSend() throws JsonProcessingException {
        int batchSize = 1000;  // Adjust based on memory limits
        int offset = 0;
        int batchNumber = 1;
        int records = 0;
        List<CiscoEOXRecordsGCE> batch;

        do {
            // Fetch a batch of data
            batch = ciscoEOXRecordsGCERepository.fetchInBatches(batchSize, offset);
            offset += batchSize;

            // Convert and send each batch
            String jsonData = dataTransferUtil.convertToJson(batch);
            dataTransferUtil.sendJsonToApplication2(jsonData, dataInserterUrl);

            log.info("successfully send batch: {}", batchNumber);
            batchNumber++;
            records += batch.size();

        } while (!batch.isEmpty());

        log.info("successfully fetch and save: {} record(s)", records);
    }

}
