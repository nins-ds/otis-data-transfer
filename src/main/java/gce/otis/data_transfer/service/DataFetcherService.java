package gce.otis.data_transfer.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import gce.otis.data_transfer.model.CiscoEOXMigrationDetailsGCE;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;


public interface DataFetcherService {

    void fetchDataAndSend() throws JsonProcessingException;

}
