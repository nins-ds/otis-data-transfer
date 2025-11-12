package gce.otis.data_transfer.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "JuniperEOXProductSTAGE")
public class JuniperEOXProductSTAGEGCE {

    @Id
    @Column(name = "Id")
    private String Id;

    @Column(name = "EoxProduct")
    private String eoxProduct;

    @Column(name = "SameDaySupportDiscontinuedDate")
    private String sameDaySupportDiscontinuedDate;

    @Column(name = "NextDaySupportDiscontinuedDate")
    private String nextDaySupportDiscontinuedDate;

    @Column(name = "EndofSupportDate")
    private String endofSupportDate;

    @Column(name = "EndofSwEngineeringDate")
    private String endofSwEngineeringDate;

    @Column(name = "EndofHwEngineeringDate")
    private String endofHwEngineeringDate;

    @Column(name = "EolAnnounceDate")
    private String eolAnnounceDate;

    @Column(name = "LastOrderDate")
    private String lastOrderDate;

    @Column(name = "LastDateToConvertToWarrantyDate")
    private String lastDateToConvertToWarrantyDate;

    @Column(name = "ReplacementPart")
    private String replacementPart;

    @Column(name = "CreatedBy")
    private String createdBy;

    @Column(name = "CreatedDate")
    private String createdDate;

    @Column(name = "ModifiedBy")
    private String modifiedBy;

    @Column(name = "ModifiedDate")
    private String modifiedDate;
}
