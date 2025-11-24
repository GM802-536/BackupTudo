public class PlatinumPlan extends HealthInsurancePlan {
    public PlatinumPlan() {
        super(0.9);
    }

    @Override
    public double computeMonthlyPremium(double salary, int age,
                                        boolean smoking) {
        return 0.08 * salary +
                getOfferedBy().computeMonthlyPremium(this, age, smoking);
    }
}
