package gce.otis.data_transfer.repository;

import gce.otis.data_transfer.model.CiscoEOXMigrationDetailsGCE;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CiscoEOXMigrationDetailsGCERepository extends JpaRepository<CiscoEOXMigrationDetailsGCE, String> {

    @Query("SELECT e FROM CiscoEOXMigrationDetailsGCE e WHERE e.modifiedDate > :sevenDaysAgoStr")
    List<CiscoEOXMigrationDetailsGCE> findByModifiedDateAfter(@Param("sevenDaysAgoStr") String sevenDaysAgoStr);
}
