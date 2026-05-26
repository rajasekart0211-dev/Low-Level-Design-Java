import java.util.*;

class LeaveRequestService{

    Map<Integer, LeaveRequest> leaveRequests = new HashMap<>();
    private int id = 1;

    public void applyLeave( 
                            int employeeId, 
                            String reason, 
                            int days
                            ){
        LeaveRequest leaveRequest = new LeaveRequest(id, employeeId, reason, days);
        leaveRequests.put(id, leaveRequest);
        this.id++;
        System.out.println("Leave Request Applied!");
    }

    public void displayLeaveRequests(){
        System.out.println("Leave Requests");
        System.out.println("================================\n");
        for(Map.Entry<Integer,LeaveRequest> leave : leaveRequests.entrySet()){
            System.out.println(leaveRequests.get(leave.getKey()).toString());
            System.out.println("-------------------------------------");
        }
    }

    public void changeStatus(int id, int option){
        if(!leaveRequests.containsKey(id)){
            System.out.println("Invalid Leave request id!");
            return;
        }
        LeaveRequest leaveRequest = leaveRequests.get(id);
        switch (option) {
            case 1->leaveRequest.setStatusApproved();
            case 2->leaveRequest.setStatusRejected();
            default->{
                        System.out.println("Invalid option");
            }
        }
    }
}