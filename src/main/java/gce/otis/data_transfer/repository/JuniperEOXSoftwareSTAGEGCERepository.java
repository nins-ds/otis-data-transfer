package gce.otis.data_transfer.repository;

import gce.otis.data_transfer.model.JuniperEOXSoftwareSTAGEGCE;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JuniperEOXSoftwareSTAGEGCERepository extends JpaRepository<JuniperEOXSoftwareSTAGEGCE, String> {
    @Query("SELECT e FROM JuniperEOXSoftwareSTAGEGCE e WHERE e.modifiedDate > :sevenDaysAgoStr")
    List<JuniperEOXSoftwareSTAGEGCE> findByModifiedDateAfter(@Param("sevenDaysAgoStr") String sevenDaysAgoStr);
}
