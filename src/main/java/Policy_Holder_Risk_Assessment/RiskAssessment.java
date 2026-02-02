package Policy_Holder_Risk_Assessment;

class RiskAssessment {
    private int holderId;
    private String name;
    private double riskScore;
    private String riskCategory;

    public RiskAssessment(int holderId, String name,
                          double riskScore, String riskCategory) {
        this.holderId = holderId;
        this.name = name;
        this.riskScore = riskScore;
        this.riskCategory = riskCategory;
    }

    public double getRiskScore() {
        return riskScore;
    }

    @Override
    public String toString() {
        return holderId +" | " + name + " | Score: " + riskScore + " | " + riskCategory;
    }
}
