package com.comunus.sales.model;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TargetDetails {

    private Integer id;
    private String firstName;
    private String lastName;
    private String role;
    private String financialYear;
    private Integer empId;
    private BigDecimal target;
    private Integer zone;
    private Integer managerId;
    private Integer zoneId;
    private String zoneName;
    private String createdDate;
    private String modifyDate;
    private String status;
    

}
