public class ProfessionalClient extends Client {
    private final String companyName;
    private final String vatNumber;
    private final String registrationNumber;
    private final double annualRevenue;
    public ProfessionalClient(String clientId, String companyName, String vatNumber,
                              String registrationNumber, double annualRevenue) {
        super(clientId);
        this.companyName = companyName;
        this.vatNumber = vatNumber;
        this.registrationNumber = registrationNumber;
        this.annualRevenue = annualRevenue;
    }
    public String getCompanyName() {
        return companyName;
    }
    public String getVatNumber() {
        return vatNumber;
    }
    public String getRegistrationNumber() {
        return registrationNumber;
    }
    public double getAnnualRevenue() {
        return annualRevenue;
    }
}