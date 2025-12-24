public class IndividualClient extends Client {
    private final String firstName;
    private final String lastName;
    public IndividualClient(String clientId, String firstName, String lastName) {
        super(clientId);
        this.firstName = firstName;
        this.lastName = lastName;
    }
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
}