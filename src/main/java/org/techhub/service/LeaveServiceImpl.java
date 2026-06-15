package org.techhub.service;

import java.util.ArrayList;

import org.techhub.model.DashboardModel;
import org.techhub.model.EmployeeDashboardModel;
import org.techhub.model.LeaveModel;
import org.techhub.repository.LeaveRepository;
import org.techhub.repository.LeaveRepositoryImpl;

public class LeaveServiceImpl implements LeaveService {

    LeaveRepository repository =
    new LeaveRepositoryImpl();

    @Override
    public DashboardModel getDashboardData() {

        return repository.getDashboardData();
    }

    	    @Override
    	    public boolean applyLeave(
    	            LeaveModel model) {

    	        // validation

    	        if(model.getLeaveType() == null ||
    	           model.getLeaveType().isEmpty()) {

    	            return false;
    	        }

    	        if(model.getReason() == null ||
    	           model.getReason().isEmpty()) {

    	            return false;
    	        }

    	        return repository.applyLeave(model);
    	    }

    	    @Override
    	    public ArrayList<LeaveModel> approvedLeaves() {

    	        return repository.approvedLeaves();
    	    }

    	    @Override
    	    public boolean approveLeave(int id) {

    	        if(id <= 0) {

    	            return false;
    	        }

    	        return repository.approveLeave(id);
    	    } 
    	    
    	    @Override
    	    public boolean deleteLeave(int id) {

    	        if(id <= 0) {

    	            return false;
    	        }

    	        return repository.deleteLeave(id);
    	    }
    	    
    	    @Override
    	    public DashboardModel
    	    getEmployeeDashboardData(int userId) {

    	        if(userId <= 0) {

    	            return null;
    	        }

    	        return repository
    	        .getEmployeeDashboardData(userId);
    	    }
    	    @Override
    	    public ArrayList<LeaveModel>
    	    myApprovedLeaves(int userId) {

    	        if(userId <= 0) {

    	            return null;
    	        }

    	        return repository
    	        .myApprovedLeaves(userId);
    	    }
    	    @Override
    	    public ArrayList<LeaveModel>
    	    myLeaves(int userId) {

    	        if(userId <= 0) {

    	            return null;
    	        }

    	        return repository.myLeaves(userId);
    	    }
    	    @Override
    	    public ArrayList<LeaveModel>
    	    myPendingLeaves(int userId) {

    	        if(userId <= 0) {

    	            return null;
    	        }

    	        return repository
    	        .myPendingLeaves(userId);
    	    }
    	    @Override
    	    public ArrayList<LeaveModel>
    	    myRejectedLeaves(int userId) {

    	        if(userId <= 0) {

    	            return null;
    	        }

    	        return repository
    	        .myRejectedLeaves(userId);
    	    }
    	    @Override
    	    public ArrayList<LeaveModel>
    	    pendingLeaves() {

    	        return repository.pendingLeaves();
    	    }
    	    @Override
    	    public ArrayList<LeaveModel>
    	    rejectedLeaves() {

    	        return repository.rejectedLeaves();
    	    }
    	    @Override
    	    public boolean rejectLeave(int id) {

    	        if(id <= 0) {

    	            return false;
    	        }

    	        return repository.rejectLeave(id);
    	    }
    	    @Override
    	    public ArrayList<LeaveModel>
    	    viewLeaves() {

    	        return repository.viewLeaves();
    	    }
    	    @Override
    	    public LeaveModel
    	    getLeaveById(int id) {

    	        if(id <= 0) {

    	            return null;
    	        }

    	        return repository
    	        .getLeaveById(id);
    	    }

    	    @Override
    	    public boolean
    	    updateLeave(LeaveModel model) {

    	        if(model == null) {

    	            return false;
    	        }

    	        return repository
    	        .updateLeave(model);
    	    }
    	    @Override
    	    public ArrayList<LeaveModel>
    	    searchLeaveByType(String leaveType) {

    	        if(leaveType == null ||
    	           leaveType.isEmpty()) {

    	            return null;
    	        }

    	        return repository
    	        .searchLeaveByType(leaveType);
    	    }
    	    
    	    
}