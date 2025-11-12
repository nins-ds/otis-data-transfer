package gce.otis.data_transfer.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "JuniperEOXSoftwareSTAGE")
public class JuniperEOXSoftwareSTAGEGCE {

    @Id
    @Column(name = "Id")
    private String Id;

    @Column(name = "EoxSoftware")
    private String eoxSoftware;

    @Column(name = "EoxProduct")
    private String eoxProduct;

    @Column(name = "FrsDate")
    private String frsDate;

    @Column(name = "EndofEngineeringDate")
    private String endofEngineeringDate;

    @Column(name = "EndofSupportDate")
    private String endofSupportDate;

    @Column(name = "CreatedBy")
    private String createdBy;

    @Column(name = "CreatedDate")
    private String createdDate;

    @Column(name = "ModifiedBy")
    private String modifiedBy;

    @Column(name = "ModifiedDate")
    private String modifiedDate;
}
