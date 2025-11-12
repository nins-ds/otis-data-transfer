package gce.otis.data_transfer.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "CiscoEOXMigrationDetails")
public class CiscoEOXMigrationDetailsGCE {

    @Id
    @Column(name = "Id")
    private String Id;

    @Column(name = "PIDActiveFlag")
    private String pIdActiveFlag;

    @Column(name = "MigrationInformation")
    private String migrationInformation;

    @Column(name = "MigrationOption")
    private String migrationOption;

    @Column(name = "MigrationProductId")
    private String migrationProductId;

    @Column(name = "MigrationProductName")
    private String migrationProductName;

    @Column(name = "MigrationStrategy")
    private String migrationStrategy;

    @Column(name = "MigrationProductInfoURL")
    private String migrationProductInfoURL;

    @Column(name = "CreatedBy")
    private String createdBy;

    @Column(name = "CreatedDate")
    private String createdDate;

    @Column(name = "ModifiedBy")
    private String modifiedBy;

    @Column(name = "ModifiedDate")
    private String modifiedDate;
}
