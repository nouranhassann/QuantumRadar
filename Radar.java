import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Radar {

    private List<Rule> rules;
    private List<Fine> fines;
    private Map<String, Integer> violatedRulesCount;

    public Radar() {

        rules = new ArrayList<>();
        fines = new ArrayList<>();
        violatedRulesCount = new HashMap<>();

        rules.add(new PrivateSpeedRule());
        rules.add(new SeatbeltRule());
    }

    public void observe(Observation observation) {

        List<Violation> violations = new ArrayList<>();
        int totalAmount = 0;

        for (Rule rule : rules) {

            Violation violation = rule.check(observation);

            if (violation != null) {

                violations.add(violation);

                totalAmount += violation.getFee();

                violatedRulesCount.put(
                        rule.getRuleName(),
                        violatedRulesCount.getOrDefault(rule.getRuleName(), 0) + 1
                );
            }
        }

        if (!violations.isEmpty()) {

            Fine fine = new Fine(
                    observation.getPlateNumber(),
                    violations,
                    totalAmount
            );

            fines.add(fine);

            printFine(fine);
        }
    }

    private void printFine(Fine fine) {

        System.out.println("Traffic for car " + fine.getPlateNumber());
        System.out.println("Total amount: " + fine.getTotalAmount() + " EGP");
        System.out.println("Violations:");

        for (Violation violation : fine.getViolations()) {

            System.out.println("- "
                    + violation.getDescription()
                    + " : "
                    + violation.getFee()
                    + " EGP");
        }

        System.out.println();
    }

    public void getAllPossibleFines() {

        System.out.println("All Fines:");

        for (Fine fine : fines) {

            System.out.println(
                    fine.getPlateNumber()
                            + " -> "
                            + fine.getTotalAmount()
                            + " EGP"
            );
        }
    }

    public void getAllViolatedRulesCount() {

        System.out.println("Violated Rules Count:");

        for (String rule : violatedRulesCount.keySet()) {

            System.out.println(
                    rule
                            + " -> "
                            + violatedRulesCount.get(rule)
            );
        }
    }
}