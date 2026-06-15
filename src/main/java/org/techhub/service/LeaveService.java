package org.techhub.service;
import java.sql.ResultSet;
import java.util.ArrayList;

import org.techhub.model.DashboardModel;
import org.techhub.model.EmployeeDashboardModel;
import org.techhub.model.LeaveModel;

public interface LeaveService {

	public DashboardModel getDashboardData();
	public boolean applyLeave(LeaveModel model);
	public ArrayList<LeaveModel> approvedLeaves();
	public boolean approveLeave(int id);
	public boolean deleteLeave(int id);
	public ArrayList<LeaveModel> myApprovedLeaves(int userId);
	public ArrayList<LeaveModel>myLeaves(int userId);
	public ArrayList<LeaveModel> myPendingLeaves(int userId);
	public ArrayList<LeaveModel> myRejectedLeaves(int userId);
	public ArrayList<LeaveModel> pendingLeaves();
	public ArrayList<LeaveModel> rejectedLeaves();
	public boolean rejectLeave(int id);
	public ArrayList<LeaveModel> viewLeaves();
	public DashboardModel getEmployeeDashboardData(int userId);
	public LeaveModel getLeaveById(int id);
	public boolean updateLeave(LeaveModel model);
	public ArrayList<LeaveModel> searchLeaveByType(String leaveType);
	
}