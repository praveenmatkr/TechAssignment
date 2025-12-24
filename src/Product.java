public enum Product {
    HIGH_END_PHONE(1500, 1000, 1150),
    MID_RANGE_PHONE(800, 550, 600),
    LAPTOP(1200, 900, 1000);
    private final double individualPrice;
    private final double professionalHighRevenuePrice;
    private final double professionalLowRevenuePrice;
    Product(double individualPrice, double highRevenuePrice, double lowRevenuePrice) {
        this.individualPrice = individualPrice;
        this.professionalHighRevenuePrice = highRevenuePrice;
        this.professionalLowRevenuePrice = lowRevenuePrice;
    }
    public double getPrice(Client client) {
        if (client instanceof IndividualClient) {
            return individualPrice;
        } else if (client instanceof ProfessionalClient) {
            ProfessionalClient pc = (ProfessionalClient) client;
            if (pc.getAnnualRevenue() > 10_000_000) {
                return professionalHighRevenuePrice;
            } else {
                return professionalLowRevenuePrice;
            }
        }
        throw new IllegalArgumentException("Unknown client type");
    }
}