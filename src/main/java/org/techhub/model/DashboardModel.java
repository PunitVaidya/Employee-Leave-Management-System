package org.techhub.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardModel {

    private int totalEmployees;

    private int totalLeaves;

    private int pendingLeaves;

    private int approvedLeaves;

    private int rejectedLeaves;
}