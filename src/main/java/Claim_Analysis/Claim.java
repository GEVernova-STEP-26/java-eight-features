package Claim_Analysis;
import java.time.LocalDate;

class Claim {
    private int claimId;
    private String policyNumber;
    private double claimAmount;
    private LocalDate claimDate;
    private String status;

    public Claim(int claimId, String policyNumber, double claimAmount,LocalDate claimDate, String status) {
        this.claimId = claimId;
        this.policyNumber = policyNumber;
        this.claimAmount = claimAmount;
        this.claimDate=claimDate;
        this.status = status;
    }

    public String getPolicyNumber() { return policyNumber; }
    public double getClaimAmount() { return claimAmount; }
    public String getStatus() { return status; }
}
