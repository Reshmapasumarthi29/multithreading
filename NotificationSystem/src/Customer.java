public class Customer {

    private String custName;
    private String email;
    private String phoneNumber;

    public Customer(String custName, String email, String phoneNumber) {
        this.custName = custName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public String getCustName() {
        return custName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}
