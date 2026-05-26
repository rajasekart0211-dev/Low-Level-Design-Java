class LeaveRequest{
    private final int id;
    private final int employeeId;
    private final String reason;
    private final int days;
    private String status;

    LeaveRequest(int id, 
                int employeeId, 
                String reason, 
                int days
                ){
        this.id = id;
        this.employeeId = employeeId;
        this.reason = reason;
        this.days = days;
        this.status = "Pending";
    }

    public void setStatusApproved(){
        this.status = "Approved";
    }

    public void setStatusRejected(){
        this.status = "Rejected";
    }

    @Override
    public String toString(){
        return "\nRequest Id: "+id+
                "\nEmployee Id: "+employeeId+
                "\nReason: "+reason+
                "\nDays: "+days+
                "\nStatus: "+status;
    }
}