package gce.otis.data_transfer.repository;

import gce.otis.data_transfer.model.CiscoEOXErrorsGCE;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CiscoEOXErrorsGCERepository extends JpaRepository<CiscoEOXErrorsGCE, String> {

    // Assuming the `modifiedDate` field is stored as a String in the database
    @Query("SELECT e FROM CiscoEOXErrorsGCE e WHERE e.modifiedDate > :sevenDaysAgoStr")
    List<CiscoEOXErrorsGCE> findByModifiedDateAfter(@Param("sevenDaysAgoStr") String sevenDaysAgoStr);
}
