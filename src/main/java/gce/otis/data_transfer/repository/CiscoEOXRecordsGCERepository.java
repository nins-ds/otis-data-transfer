package gce.otis.data_transfer.repository;

import gce.otis.data_transfer.model.CiscoEOXRecordsGCE;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CiscoEOXRecordsGCERepository extends JpaRepository<CiscoEOXRecordsGCE, String> {
    @Query("SELECT e FROM CiscoEOXRecordsGCE e WHERE e.modifiedDate > :sevenDaysAgoStr")
    List<CiscoEOXRecordsGCE> findByModifiedDateAfter(@Param("sevenDaysAgoStr") String sevenDaysAgoStr);

    // New method to fetch data in batches
    @Query(value = "SELECT * FROM CiscoEOXRecords LIMIT :limit OFFSET :offset", nativeQuery = true)
    List<CiscoEOXRecordsGCE> fetchInBatches(@Param("limit") int limit, @Param("offset") int offset);

}
