package gce.otis.data_transfer.repository;

import gce.otis.data_transfer.model.JuniperEOXSoftwareGCE;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JuniperEOXSoftwareGCERepository extends JpaRepository<JuniperEOXSoftwareGCE, String> {
    @Query("SELECT e FROM JuniperEOXSoftwareGCE e WHERE e.modifiedDate > :sevenDaysAgoStr")
    List<JuniperEOXSoftwareGCE> findByModifiedDateAfter(@Param("sevenDaysAgoStr") String sevenDaysAgoStr);
}
