public class Billing {
    public static double[] computePaymentAmount(Patient patient, double amount) {
        double[] payments = new double[2];
        HealthInsurancePlan patientInsurancePlan = patient.getInsurancePlan();

        double discount= 0;
        double patientBill;
        if (patientInsurancePlan != null) {
            if(patientInsurancePlan instanceof PlatinumPlan) discount = 50.0;
            if (patientInsurancePlan instanceof GoldPlan) discount = 40.0;
            if (patientInsurancePlan instanceof SilverPlan) discount = 30.0;
            if (patientInsurancePlan instanceof BronzePlan) discount = 25.0;
            patientBill = amount*(1 - patientInsurancePlan.getCoverage());
        }
        else{
            discount = 20.0;
            patientBill = amount;
        }
        payments[0] = Math.round(amount - patientBill);
        payments[1] = Math.round(patientBill-discount);

        return payments;
    }
}
