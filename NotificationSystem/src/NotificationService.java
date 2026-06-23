import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    public List<Customer> getAllCustomers(){
        List<Customer> cust = new ArrayList<>();
        cust.add(new Customer("John","john@gmail.com","789654321"));
        cust.add(new Customer("Joseph","joseph@gmail.com","789087654"));
        cust.add(new Customer("sneha","sneha@gmail.com","8976543219"));
        cust.add(new Customer("manasa","manasa@gmail.com","6547894321"));
        cust.add(new Customer("anu","anu@gmail.com","9876507654"));
        cust.add(new Customer("Jyothi","jyothi@gmail.com","8769065432"));

        return cust;
    }
}
