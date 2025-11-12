package gce.otis.data_transfer.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "CiscoEOXRecords")
public class CiscoEOXRecordsGCE {

    @Id
    @Column(name = "Id")
    private String Id;

    @Column(name = "EOLProductID")
    private String eOLProductID;

    @Column(name = "ProductIDDescription")
    private String productIDDescription;

    @Column(name = "ProductBulletinNumber")
    private String productBulletinNumber;

    @Column(name = "LinkToProductBulletinURL")
    private String linkToProductBulletinURL;

    @Column(name = "EOXExternalAnnouncementDate")
    private String eOXExternalAnnouncementDate;

    @Column(name = "EndOfSaleDate")
    private String endOfSaleDate;

    @Column(name = "EndOfSWMaintenanceReleases")
    private String endOfSWMaintenanceReleases;

    @Column(name = "EndOfSecurityVulSupportDate")
    private String endOfSecurityVulSupportDate;

    @Column(name = "EndOfRoutineFailureAnalysisDate")
    private String endOfRoutineFailureAnalysisDate;

    @Column(name = "EndOfServiceContractRenewal")
    private String endOfServiceContractRenewal;

    @Column(name = "LastDateOfSupport")
    private String lastDateOfSupport;

    @Column(name = "EndOfSvcAttachDate")
    private String endOfSvcAttachDate;

    @Column(name = "UpdatedTimeStamp")
    private String updatedTimeStamp;

    @Column(name = "EOXError")
    private String eOXError;

    @Column(name = "EOXMigrationDetails")
    private String eOXMigrationDetails;

    @Column(name = "EOXInputType")
    private String eOXInputType;

    @Column(name = "EOXInputValue")
    private String eOXInputValue;

    @Column(name = "CreatedBy")
    private String createdBy;

    @Column(name = "CreatedDate")
    private String createdDate;

    @Column(name = "ModifiedBy")
    private String modifiedBy;

    @Column(name = "ModifiedDate")
    private String modifiedDate;
}
