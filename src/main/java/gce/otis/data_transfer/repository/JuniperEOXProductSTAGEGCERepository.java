package gce.otis.data_transfer.repository;

import gce.otis.data_transfer.model.JuniperEOXProductSTAGEGCE;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JuniperEOXProductSTAGEGCERepository extends JpaRepository<JuniperEOXProductSTAGEGCE, String> {
    @Query("SELECT e FROM JuniperEOXProductSTAGEGCE e WHERE e.modifiedDate > :sevenDaysAgoStr")
    List<JuniperEOXProductSTAGEGCE> findByModifiedDateAfter(@Param("sevenDaysAgoStr") String sevenDaysAgoStr);
}
