package Policy_Holder_Risk_Assessment;
import java.util.*;
import java.util.stream.*;
import java.util.*;
import java.util.stream.*;

public class Main {

    public static void main(String[] args) {

        List<PolicyHolder> holders = Arrays.asList(
                new PolicyHolder(1, "Ravi", 65, "Life", 40000),
                new PolicyHolder(2, "Anita", 70, "Life", 20000),
                new PolicyHolder(3, "Kiran", 55, "Health", 30000)
        );

        List<RiskAssessment> assessments =
                holders.stream()
                        .filter(h -> h.getPolicyType().equals("Life"))
                        .filter(h -> h.getAge() > 60)
                        .map(h -> {
                            double riskScore = h.getPremiumAmount() / h.getAge();
                            String category = riskScore > 0.5 ? "High Risk" : "Low Risk";
                            return new RiskAssessment(
                                    h.getHolderId(),
                                    h.getName(),
                                    riskScore,
                                    category
                            );
                        })
                        .sorted(Comparator.comparingDouble(RiskAssessment::getRiskScore)
                                .reversed())
                        .collect(Collectors.toList());

        assessments.forEach(System.out::println);
    }
}

