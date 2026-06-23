import java.util.Date;

public class BankAccount {

    private long accNumber;
    private String name;

    public BankAccount(long accNumber, String name) {
        this.accNumber = accNumber;
        this.name = name;
    }

    public long getAccNumber() {
        return accNumber;
    }

    public String getName() {
        return name;
    }

}
