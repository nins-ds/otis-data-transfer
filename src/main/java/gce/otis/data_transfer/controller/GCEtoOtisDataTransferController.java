package gce.otis.data_transfer.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import gce.otis.data_transfer.service.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GCEtoOtisDataTransferController {
    private final CiscoEOXErrorsService ciscoEOXErrorsService;
    private final CiscoEOXMigrationDetailsService ciscoEOXMigrationDetailsService;
    private final CiscoEOXRecordsService ciscoEOXRecordsService;
    private final JuniperEOXProductService juniperEOXProductService;
    private final JuniperEOXProductSTAGEService juniperEOXProductSTAGEService;
    private final JuniperEOXSoftwareService juniperEOXSoftwareService;
    private final JuniperEOXSoftwareSTAGEService juniperEOXSoftwareSTAGEService;

    public GCEtoOtisDataTransferController( CiscoEOXErrorsService ciscoEOXErrorsService, CiscoEOXMigrationDetailsService ciscoEOXMigrationDetailsService, CiscoEOXRecordsService ciscoEOXRecordsService, JuniperEOXProductService juniperEOXProductService, JuniperEOXProductSTAGEService juniperEOXProductSTAGEService, JuniperEOXSoftwareService juniperEOXSoftwareService, JuniperEOXSoftwareSTAGEService juniperEOXSoftwareSTAGEService) {
        this.ciscoEOXErrorsService = ciscoEOXErrorsService;
        this.ciscoEOXMigrationDetailsService = ciscoEOXMigrationDetailsService;
        this.ciscoEOXRecordsService = ciscoEOXRecordsService;
        this.juniperEOXProductService = juniperEOXProductService;
        this.juniperEOXProductSTAGEService = juniperEOXProductSTAGEService;
        this.juniperEOXSoftwareService = juniperEOXSoftwareService;
        this.juniperEOXSoftwareSTAGEService = juniperEOXSoftwareSTAGEService;
    }

    @GetMapping("/gce-otis/fetch-data/cisco-eox-errors")
    public ResponseEntity<String> fetchDataCiscoEOXErrors() throws JsonProcessingException {
        try {
            // Fetch data from Google Cloud SQL and send to 2nd application
            ciscoEOXErrorsService.fetchDataAndSend();

            // Return success response to Postman
            return ResponseEntity.ok("Data successfully sent: ");
        } catch (Exception e) {
            // Log and handle any exception
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to send data: " + e.getMessage());
        }
    }

    @GetMapping("/gce-otis/seven-days/cisco-eox-errors")
    public ResponseEntity<String> fetchDataCiscoEOXErrorsFromLast7Days() {
        try {
            // Fetch data from Google Cloud SQL and send to 2nd application
            ciscoEOXErrorsService.fetchUpdatedRecordsFromLast7Days();

            // Return success response to Postman
            return ResponseEntity.ok("Data successfully sent: ");
        } catch (Exception e) {
            // Log and handle any exception
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to send data: " + e.getMessage());
        }
    }


    @GetMapping("/gce-otis/fetch-data/cisco-eox-migration-details")
    public ResponseEntity<String> fetchDataCiscoEOXMigrationDetails() throws JsonProcessingException {
        try {
            // Fetch data from Google Cloud SQL and send to 2nd application
            ciscoEOXMigrationDetailsService.fetchDataAndSend();

            // Return success response to Postman
            return ResponseEntity.ok("Data successfully sent: ");
        } catch (Exception e) {
            // Log and handle any exception
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to send data: " + e.getMessage());
        }
    }

    @GetMapping("/gce-otis/seven-days/cisco-eox-migration-details")
    public ResponseEntity<String> fetchDataCiscoEOXMigrationDetailsFromLast7Days() {
        try {
            // Fetch data from Google Cloud SQL and send to 2nd application
            ciscoEOXMigrationDetailsService.fetchUpdatedRecordsFromLast7Days();

            // Return success response to Postman
            return ResponseEntity.ok("Data successfully sent: ");
        } catch (Exception e) {
            // Log and handle any exception
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to send data: " + e.getMessage());
        }
    }

    @GetMapping("/gce-otis/fetch-data/cisco-eox-records")
    public ResponseEntity<String> fetchDataCiscoEOXRecords() throws JsonProcessingException {
        try {
            // Fetch data from Google Cloud SQL and send to 2nd application
            ciscoEOXRecordsService.fetchDataAndSend();

            // Return success response to Postman
            return ResponseEntity.ok("Data successfully sent: ");
        } catch (Exception e) {
            // Log and handle any exception
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to send data: " + e.getMessage());
        }
    }

    @GetMapping("/gce-otis/seven-days/cisco-eox-records")
    public ResponseEntity<String> fetchDataCiscoEOXRecordsFromLast7Days() {
        try {
            // Fetch data from Google Cloud SQL and send to 2nd application
            ciscoEOXRecordsService.fetchUpdatedRecordsFromLast7Days();

            // Return success response to Postman
            return ResponseEntity.ok("Data successfully sent: ");
        } catch (Exception e) {
            // Log and handle any exception
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to send data: " + e.getMessage());
        }
    }

    @GetMapping("/gce-otis/fetch-data/cisco-eox-records-batch")
    public ResponseEntity<String> fetchDataCiscoEOXRecordsBatch() {
        try {
            // Fetch data from Google Cloud SQL and send to 2nd application
            ciscoEOXRecordsService.fetchDataInBatchesAndSend();

            // Return success response to Postman
            return ResponseEntity.ok("Data successfully sent: ");
        } catch (Exception e) {
            // Log and handle any exception
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to send data: " + e.getMessage());
        }
    }

    @GetMapping("/gce-otis/fetch-data/juniper-eox-product")
    public ResponseEntity<String> fetchDataJuniperEOXProduct() throws JsonProcessingException {
        try {
            // Fetch data from Google Cloud SQL and send to 2nd application
            juniperEOXProductService.fetchDataAndSend();

            // Return success response to Postman
            return ResponseEntity.ok("Data successfully sent: ");
        } catch (Exception e) {
            // Log and handle any exception
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to send data: " + e.getMessage());
        }
    }

    @GetMapping("/gce-otis/seven-days/juniper-eox-product")
    public ResponseEntity<String> fetchDataJuniperEOXProductFromLast7Days() {
        try {
            // Fetch data from Google Cloud SQL and send to 2nd application
            juniperEOXProductService.fetchUpdatedRecordsFromLast7Days();

            // Return success response to Postman
            return ResponseEntity.ok("Data successfully sent: ");
        } catch (Exception e) {
            // Log and handle any exception
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to send data: " + e.getMessage());
        }
    }

    @GetMapping("/gce-otis/fetch-data/juniper-eox-product-stage")
    public ResponseEntity<String> fetchDataJuniperEOXProductSTAGE() throws JsonProcessingException {
        try {
            // Fetch data from Google Cloud SQL and send to 2nd application
           juniperEOXProductSTAGEService.fetchDataAndSend();

            // Return success response to Postman
            return ResponseEntity.ok("Data successfully sent: ");
        } catch (Exception e) {
            // Log and handle any exception
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to send data: " + e.getMessage());
        }
    }

    @GetMapping("/gce-otis/seven-days/juniper-eox-product-stage")
    public ResponseEntity<String> fetchDataJuniperEOXProductSTAGEFromLast7Days() {
        try {
            // Fetch data from Google Cloud SQL and send to 2nd application
            juniperEOXProductSTAGEService.fetchUpdatedRecordsFromLast7Days();

            // Return success response to Postman
            return ResponseEntity.ok("Data successfully sent: ");
        } catch (Exception e) {
            // Log and handle any exception
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to send data: " + e.getMessage());
        }
    }

    @GetMapping("/gce-otis/fetch-data/juniper-eox-software")
    public ResponseEntity<String> fetchDataJuniperEOXSoftware() throws JsonProcessingException {
        try {
            // Fetch data from Google Cloud SQL and send to 2nd application
            juniperEOXSoftwareService.fetchDataAndSend();

            // Return success response to Postman
            return ResponseEntity.ok("Data successfully sent: ");
        } catch (Exception e) {
            // Log and handle any exception
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to send data: " + e.getMessage());
        }
    }

    @GetMapping("/gce-otis/seven-days/juniper-eox-software")
    public ResponseEntity<String> fetchDataJuniperEOXSoftwareFromLast7Days() {
        try {
            // Fetch data from Google Cloud SQL and send to 2nd application
            juniperEOXSoftwareService.fetchUpdatedRecordsFromLast7Days();

            // Return success response to Postman
            return ResponseEntity.ok("Data successfully sent: ");
        } catch (Exception e) {
            // Log and handle any exception
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to send data: " + e.getMessage());
        }
    }

    @GetMapping("/gce-otis/fetch-data/juniper-eox-software-stage")
    public ResponseEntity<String> fetchDataJuniperEOXSoftwareSTAGE() throws JsonProcessingException {
        try {
            // Fetch data from Google Cloud SQL and send to 2nd application
            juniperEOXSoftwareSTAGEService.fetchDataAndSend();

            // Return success response to Postman
            return ResponseEntity.ok("Data successfully sent: ");
        } catch (Exception e) {
            // Log and handle any exception
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to send data: " + e.getMessage());
        }
    }

    @GetMapping("/gce-otis/seven-days/juniper-eox-software-stage")
    public ResponseEntity<String> fetchDataJuniperEOXSoftwareSTAGEFromLast7Days() {
        try {
            // Fetch data from Google Cloud SQL and send to 2nd application
            juniperEOXSoftwareSTAGEService.fetchUpdatedRecordsFromLast7Days();

            // Return success response to Postman
            return ResponseEntity.ok("Data successfully sent: ");
        } catch (Exception e) {
            // Log and handle any exception
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to send data: " + e.getMessage());
        }
    }
}
