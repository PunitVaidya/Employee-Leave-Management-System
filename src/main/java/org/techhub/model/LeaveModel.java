package org.techhub.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeaveModel {

    private int id;

    private int userId;
    
    private String name;

    private String leaveType;

    private String fromDate;

    private String toDate;

    private String reason;

    private String status;
    
    private String appliedAt;
    
    private String employeeName;
}