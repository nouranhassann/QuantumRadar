import java.util.List;

public class Fine {

    private String plateNumber;
    private List<Violation> violations;
    private int totalAmount;

    public Fine(String plateNumber,
                List<Violation> violations,
                int totalAmount) {

        this.plateNumber = plateNumber;
        this.violations = violations;
        this.totalAmount = totalAmount;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public List<Violation> getViolations() {
        return violations;
    }

    public int getTotalAmount() {
        return totalAmount;
    }
}