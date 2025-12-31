package src.model.user;

public class Member extends User {
    private static final long serialVersionUID = 1L;
    
    private String membershipNo;
    private String membershipStatus;
    private int borrowCount;
    private double outstandingFine;
    
    public Member(String id, String name, String email, String phone, String address) {
        super(id, name, email, phone, address);
        this.membershipStatus = "ACTIVE";
        this.borrowCount = 0;
        this.outstandingFine = 0.0;
    }
    
    @Override
    public String getRole() {
        return "MEMBER";
    }
    
    // Getters and Setters
    public String getMembershipNo() { return membershipNo; }
    public void setMembershipNo(String membershipNo) { this.membershipNo = membershipNo; }
    
    public String getMembershipStatus() { return membershipStatus; }
    public void setMembershipStatus(String membershipStatus) { this.membershipStatus = membershipStatus; }
    
    public int getBorrowCount() { return borrowCount; }
    public void setBorrowCount(int borrowCount) { this.borrowCount = borrowCount; }
    
    public double getOutstandingFine() { return outstandingFine; }
    public void setOutstandingFine(double outstandingFine) { this.outstandingFine = outstandingFine; }
    
    @Override
    public String toString() {
        return super.toString() + ", Member{" +
                "membershipNo='" + membershipNo + '\'' +
                ", membershipStatus='" + membershipStatus + '\'' +
                ", borrowCount=" + borrowCount +
                ", outstandingFine=" + outstandingFine +
                '}';
    }
}
