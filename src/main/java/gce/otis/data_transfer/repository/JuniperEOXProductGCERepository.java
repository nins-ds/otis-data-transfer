package gce.otis.data_transfer.repository;

import gce.otis.data_transfer.model.JuniperEOXProductGCE;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JuniperEOXProductGCERepository extends JpaRepository<JuniperEOXProductGCE, String> {
    @Query("SELECT e FROM JuniperEOXProductGCE e WHERE e.modifiedDate > :sevenDaysAgoStr")
    List<JuniperEOXProductGCE> findByModifiedDateAfter(@Param("sevenDaysAgoStr") String sevenDaysAgoStr);
}
