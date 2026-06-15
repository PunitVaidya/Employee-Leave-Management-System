package org.techhub.repository;

import java.sql.*;
import java.util.ArrayList;

import org.techhub.model.DashboardModel;
import org.techhub.model.EmployeeDashboardModel;
import org.techhub.model.LeaveModel;

public class LeaveRepositoryImpl extends DBConfig implements LeaveRepository {

	@Override
	public DashboardModel getDashboardData() {

	    DashboardModel dashboard =
	    new DashboardModel();

	    try {

	        PreparedStatement ps1 =
	        con.prepareStatement(
	        "select count(*) from users where role='employee'");

	        ResultSet rs1 =
	        ps1.executeQuery();

	        if(rs1.next()) {

	            dashboard.setTotalEmployees(
	            rs1.getInt(1));
	        }

	        PreparedStatement ps2 =
	        con.prepareStatement(
	        "select count(*) from leaves where status='Pending'");

	        ResultSet rs2 =
	        ps2.executeQuery();

	        if(rs2.next()) {

	            dashboard.setPendingLeaves(
	            rs2.getInt(1));
	        }

	        PreparedStatement ps3 =
	        con.prepareStatement(
	        "select count(*) from leaves where status='Approved'");

	        ResultSet rs3 =
	        ps3.executeQuery();

	        if(rs3.next()) {

	            dashboard.setApprovedLeaves(
	            rs3.getInt(1));
	        }

	        PreparedStatement ps4 =
	        con.prepareStatement(
	        "select count(*) from leaves where status='Rejected'");

	        ResultSet rs4 =
	        ps4.executeQuery();

	        if(rs4.next()) {

	            dashboard.setRejectedLeaves(
	            rs4.getInt(1));
	        }

	    } catch(Exception ex) {

	        ex.printStackTrace();
	    }

	    return dashboard;
	}

	@Override
    public boolean applyLeave(
            LeaveModel model) {

        try {

            PreparedStatement ps =
            con.prepareStatement(
            "insert into leaves(user_id,leave_type,from_date,to_date,reason,status) values(?,?,?,?,?,?)");

            ps.setInt(
            1,
            model.getUserId());

            ps.setString(
            2,
            model.getLeaveType());

            ps.setString(
            3,
            model.getFromDate());

            ps.setString(
            4,
            model.getToDate());

            ps.setString(
            5,
            model.getReason());

            ps.setString(
            6,
            "Pending");

            int value =
            ps.executeUpdate();

            return value > 0;

        } catch(Exception ex) {

            ex.printStackTrace();
        }

        return false;
    }

	@Override
	public ArrayList<LeaveModel> approvedLeaves() {

	    ArrayList<LeaveModel> list =
	    new ArrayList<LeaveModel>();

	    try {

	        PreparedStatement ps =
	        con.prepareStatement(
	        "select l.*, u.name\r\n"
	        + "from leaves l\r\n"
	        + "join users u\r\n"
	        + "on l.user_id = u.id\r\n"
	        + "where l.status='Approved'");

	        ResultSet rs =
	        ps.executeQuery();

	        while(rs.next()) {

	            LeaveModel model =
	            new LeaveModel();

	            model.setId(
	            rs.getInt("id"));

	            model.setUserId(
	            rs.getInt("user_id"));
	            
	            model.setName(
	            rs.getString("name"));

	            model.setLeaveType(
	            rs.getString("leave_type"));

	            model.setFromDate(
	            rs.getString("from_date"));

	            model.setToDate(
	            rs.getString("to_date"));

	            model.setReason(
	            rs.getString("reason"));

	            model.setStatus(
	            rs.getString("status"));

	            list.add(model);
	        }

	    } catch(Exception ex) {

	        ex.printStackTrace();
	    }

	    return list;
	}

	@Override
	public boolean approveLeave(int id) {

	    try {

	        PreparedStatement ps =
	        con.prepareStatement(
	        "update leaves set status='Approved' where id=?");

	        ps.setInt(1, id);

	        int value =
	        ps.executeUpdate();

	        return value > 0;

	    } catch(Exception ex) {

	        ex.printStackTrace();
	    }

	    return false;
	}
	
	@Override
	public boolean deleteLeave(int id) {

	    try {

	        PreparedStatement ps =
	        con.prepareStatement(
	        "delete from leaves where id=?");

	        ps.setInt(1, id);

	        int value =
	        ps.executeUpdate();

	        return value > 0;

	    } catch(Exception ex) {

	        ex.printStackTrace();
	    }

	    return false;
	}
	@Override
	public DashboardModel
	getEmployeeDashboardData(int userId) {

	    DashboardModel model =
	    new DashboardModel();

	    try {

	        // total leaves

	        PreparedStatement ps1 =
	        con.prepareStatement(
	        "select count(*) from leaves where user_id=?");

	        ps1.setInt(1, userId);

	        ResultSet rs1 =
	        ps1.executeQuery();

	        if(rs1.next()) {

	            model.setTotalLeaves(
	            rs1.getInt(1));
	        }

	        // pending leaves

	        PreparedStatement ps2 =
	        con.prepareStatement(
	        "select count(*) from leaves where user_id=? and status='Pending'");

	        ps2.setInt(1, userId);

	        ResultSet rs2 =
	        ps2.executeQuery();

	        if(rs2.next()) {

	            model.setPendingLeaves(
	            rs2.getInt(1));
	        }

	        // approved leaves

	        PreparedStatement ps3 =
	        con.prepareStatement(
	        "select count(*) from leaves where user_id=? and status='Approved'");

	        ps3.setInt(1, userId);

	        ResultSet rs3 =
	        ps3.executeQuery();

	        if(rs3.next()) {

	            model.setApprovedLeaves(
	            rs3.getInt(1));
	        }

	        // rejected leaves

	        PreparedStatement ps4 =
	        con.prepareStatement(
	        "select count(*) from leaves where user_id=? and status='Rejected'");

	        ps4.setInt(1, userId);

	        ResultSet rs4 =
	        ps4.executeQuery();

	        if(rs4.next()) {

	            model.setRejectedLeaves(
	            rs4.getInt(1));
	        }

	    } catch(Exception ex) {

	        ex.printStackTrace();
	    }

	    return model;
	}
	@Override
	public ArrayList<LeaveModel>
	myApprovedLeaves(int userId) {

	    ArrayList<LeaveModel> list =
	    new ArrayList<LeaveModel>();

	    try {

	        PreparedStatement ps =
	        con.prepareStatement(
	        "select * from leaves where user_id=? and status='Approved'");

	        ps.setInt(1, userId);

	        ResultSet rs =
	        ps.executeQuery();

	        while(rs.next()) {

	            LeaveModel model =
	            new LeaveModel();

	            model.setId(
	            rs.getInt("id"));

	            model.setUserId(
	            rs.getInt("user_id"));

	            model.setLeaveType(
	            rs.getString("leave_type"));

	            model.setFromDate(
	            rs.getString("from_date"));

	            model.setToDate(
	            rs.getString("to_date"));

	            model.setReason(
	            rs.getString("reason"));

	            model.setStatus(
	            rs.getString("status"));

	            list.add(model);
	        }

	    } catch(Exception ex) {

	        ex.printStackTrace();
	    }

	    return list;
	}
	@Override
	public ArrayList<LeaveModel>
	myLeaves(int userId) {

	    ArrayList<LeaveModel> list =
	    new ArrayList<>();

	    try {

	        PreparedStatement ps =
	        con.prepareStatement(

	        "select * from leaves where user_id=?"

	        );

	        ps.setInt(1, userId);

	        ResultSet rs =
	        ps.executeQuery();

	        while(rs.next()) {

	            LeaveModel model =
	            new LeaveModel();

	            model.setId(
	            rs.getInt("id"));

	            model.setUserId(
	            rs.getInt("user_id"));

	            model.setLeaveType(
	            rs.getString("leave_type"));

	            model.setFromDate(
	            rs.getString("from_date"));

	            model.setToDate(
	            rs.getString("to_date"));

	            model.setReason(
	            rs.getString("reason"));

	            model.setStatus(
	            rs.getString("status"));

	            model.setAppliedAt(
	            rs.getString("applied_at"));

	            list.add(model);
	        }

	    } catch(Exception e) {

	        e.printStackTrace();
	    }

	    return list;
	}
	@Override
	public ArrayList<LeaveModel>
	myPendingLeaves(int userId) {

	    ArrayList<LeaveModel> list =
	    new ArrayList<LeaveModel>();

	    try {

	        PreparedStatement ps =
	        con.prepareStatement(
	        "select * from leaves where user_id=? and status='Pending'");

	        ps.setInt(1, userId);

	        ResultSet rs =
	        ps.executeQuery();

	        while(rs.next()) {

	            LeaveModel model =
	            new LeaveModel();

	            model.setId(
	            rs.getInt("id"));

	            model.setUserId(
	            rs.getInt("user_id"));

	            model.setLeaveType(
	            rs.getString("leave_type"));

	            model.setFromDate(
	            rs.getString("from_date"));

	            model.setToDate(
	            rs.getString("to_date"));

	            model.setReason(
	            rs.getString("reason"));

	            model.setStatus(
	            rs.getString("status"));

	            list.add(model);
	        }

	    } catch(Exception ex) {

	        ex.printStackTrace();
	    }

	    return list;
	}
	@Override
	public ArrayList<LeaveModel>
	myRejectedLeaves(int userId) {

	    ArrayList<LeaveModel> list =
	    new ArrayList<LeaveModel>();

	    try {

	        PreparedStatement ps =
	        con.prepareStatement(
	        "select * from leaves where user_id=? and status='Rejected'");

	        ps.setInt(1, userId);

	        ResultSet rs =
	        ps.executeQuery();

	        while(rs.next()) {

	            LeaveModel model =
	            new LeaveModel();

	            model.setId(
	            rs.getInt("id"));

	            model.setUserId(
	            rs.getInt("user_id"));

	            model.setLeaveType(
	            rs.getString("leave_type"));

	            model.setFromDate(
	            rs.getString("from_date"));

	            model.setToDate(
	            rs.getString("to_date"));

	            model.setReason(
	            rs.getString("reason"));

	            model.setStatus(
	            rs.getString("status"));

	            list.add(model);
	        }

	    } catch(Exception ex) {

	        ex.printStackTrace();
	    }

	    return list;
	}
	@Override
	public ArrayList<LeaveModel>
	pendingLeaves() {

	    ArrayList<LeaveModel> list =
	    new ArrayList<LeaveModel>();

	    try {

	        PreparedStatement ps =
	        con.prepareStatement(
	        "select l.*, u.name\r\n"
	        + "from leaves l\r\n"
	        + "join users u\r\n"
	        + "on l.user_id = u.id\r\n"
	        + "where l.status='Pending'");

	        ResultSet rs =
	        ps.executeQuery();

	        while(rs.next()) {

	            LeaveModel model =
	            new LeaveModel();

	            model.setId(
	            rs.getInt("id"));

	            model.setUserId(
	            rs.getInt("user_id"));
	            
	            model.setName(
	            rs.getString("name"));

	            model.setLeaveType(
	            rs.getString("leave_type"));

	            model.setFromDate(
	            rs.getString("from_date"));

	            model.setToDate(
	            rs.getString("to_date"));

	            model.setReason(
	            rs.getString("reason"));

	            model.setStatus(
	            rs.getString("status"));

	            list.add(model);
	        }

	    } catch(Exception ex) {

	        ex.printStackTrace();
	    }

	    return list;
	}
	@Override
	public ArrayList<LeaveModel>
	rejectedLeaves() {

	    ArrayList<LeaveModel> list =
	    new ArrayList<LeaveModel>();

	    try {

	        PreparedStatement ps =
	        con.prepareStatement(
	        "select l.*, u.name\r\n"
	        + "from leaves l\r\n"
	        + "join users u\r\n"
	        + "on l.user_id = u.id\r\n"
	        + "where l.status='Rejected'");

	        ResultSet rs =
	        ps.executeQuery();

	        while(rs.next()) {

	            LeaveModel model =
	            new LeaveModel();

	            model.setId(
	            rs.getInt("id"));

	            model.setUserId(
	            rs.getInt("user_id"));
	            
	            model.setName(
	            rs.getString("name"));

	            model.setLeaveType(
	            rs.getString("leave_type"));

	            model.setFromDate(
	            rs.getString("from_date"));

	            model.setToDate(
	            rs.getString("to_date"));

	            model.setReason(
	            rs.getString("reason"));

	            model.setStatus(
	            rs.getString("status"));

	            list.add(model);
	        }

	    } catch(Exception ex) {

	        ex.printStackTrace();
	    }

	    return list;
	}
	@Override
	public boolean rejectLeave(int id) {

	    try {

	        PreparedStatement ps =
	        con.prepareStatement(
	        "update leaves set status='Rejected' where id=?");

	        ps.setInt(1, id);

	        int value =
	        ps.executeUpdate();

	        return value > 0;

	    } catch(Exception ex) {

	        ex.printStackTrace();
	    }

	    return false;
	}
	@Override
	public ArrayList<LeaveModel>
	viewLeaves() {

	    ArrayList<LeaveModel> list =
	    new ArrayList<LeaveModel>();

	    try {

	        PreparedStatement ps =
	        con.prepareStatement(
	        "select l.*,u.name from leaves l join users u on l.user_id=u.id");

	        ResultSet rs =
	        ps.executeQuery();

	        while(rs.next()) {

	            LeaveModel model =
	            new LeaveModel();

	            model.setId(
	            rs.getInt("id"));

	            model.setUserId(
	            rs.getInt("user_id"));

	            model.setEmployeeName(
	            rs.getString("name"));

	            model.setLeaveType(
	            rs.getString("leave_type"));

	            model.setFromDate(
	            rs.getString("from_date"));

	            model.setToDate(
	            rs.getString("to_date"));

	            model.setReason(
	            rs.getString("reason"));

	            model.setStatus(
	            rs.getString("status"));

	            model.setAppliedAt(
	            rs.getString("applied_at"));

	            list.add(model);
	        }

	    } catch(Exception ex) {

	        ex.printStackTrace();
	    }

	    return list;
	}
	@Override
	public LeaveModel
	getLeaveById(int id) {

	    LeaveModel model =
	    null;

	    try {

	        PreparedStatement ps =
	        con.prepareStatement(
	        "select * from leaves where id=?");

	        ps.setInt(1, id);

	        ResultSet rs =
	        ps.executeQuery();

	        if(rs.next()) {

	            model =
	            new LeaveModel();

	            model.setId(
	            rs.getInt("id"));

	            model.setUserId(
	            rs.getInt("user_id"));

	            model.setLeaveType(
	            rs.getString("leave_type"));

	            model.setFromDate(
	            rs.getString("from_date"));

	            model.setToDate(
	            rs.getString("to_date"));

	            model.setReason(
	            rs.getString("reason"));

	            model.setStatus(
	            rs.getString("status"));
	        }

	    } catch(Exception ex) {

	        ex.printStackTrace();
	    }

	    return model;
	}

	@Override
	public boolean
	updateLeave(LeaveModel model) {

	    try {

	        PreparedStatement ps =
	        con.prepareStatement(

	        "update leaves set leave_type=?, from_date=?, to_date=?, reason=?, status='Pending' where id=?"

	        );

	        ps.setString(
	        1,
	        model.getLeaveType());

	        ps.setString(
	        2,
	        model.getFromDate());

	        ps.setString(
	        3,
	        model.getToDate());

	        ps.setString(
	        4,
	        model.getReason());

	        ps.setInt(
	        5,
	        model.getId());

	        int value =
	        ps.executeUpdate();

	        return value > 0;

	    } catch(Exception ex) {

	        ex.printStackTrace();
	    }

	    return false;
	}
	@Override
	public ArrayList<LeaveModel>
	searchLeaveByType(String leaveType) {

	    ArrayList<LeaveModel> list =
	    new ArrayList<LeaveModel>();

	    try {

	        PreparedStatement ps =
	        con.prepareStatement(
	        "select l.*,u.name from leaves l join users u on l.user_id=u.id where leave_type like ?");

	        ps.setString(
	        1,
	        "%"+leaveType+"%");

	        ResultSet rs =
	        ps.executeQuery();

	        while(rs.next()) {

	            LeaveModel model =
	            new LeaveModel();

	            model.setId(
	            rs.getInt("id"));

	            model.setUserId(
	            rs.getInt("user_id"));

	            model.setEmployeeName(
	            rs.getString("name"));

	            model.setLeaveType(
	            rs.getString("leave_type"));

	            model.setFromDate(
	            rs.getString("from_date"));

	            model.setToDate(
	            rs.getString("to_date"));

	            model.setReason(
	            rs.getString("reason"));

	            model.setStatus(
	            rs.getString("status"));

	            model.setAppliedAt(
	            rs.getString("applied_at"));

	            list.add(model);
	        }

	    } catch(Exception ex) {

	        ex.printStackTrace();
	    }

	    return list;
	}
	
}
