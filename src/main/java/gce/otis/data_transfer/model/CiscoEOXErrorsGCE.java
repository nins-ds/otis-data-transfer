package gce.otis.data_transfer.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "CiscoEOXErrors")
public class CiscoEOXErrorsGCE {

    @Id
    @Column(name = "Id")
    private String Id;

    @Column(name = "ErrorID")
    private String errorID;

    @Column(name = "ErrorDescription")
    private String errorDescription;

    @Column(name = "ErrorDataType")
    private String errorDataType;

    @Column(name = "ErrorDataValue")
    private String errorDataValue;

    @Column(name = "CreatedBy")
    private String createdBy;

    @Column(name = "CreatedDate")
    private String createdDate;

    @Column(name = "ModifiedBy")
    private String modifiedBy;

    @Column(name = "ModifiedDate")
    private String modifiedDate;

}
