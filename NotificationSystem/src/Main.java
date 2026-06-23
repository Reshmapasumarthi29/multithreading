import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {

           NotificationService service = new NotificationService();

        List<Customer> cust = service.getAllCustomers();

            ExecutorService executor = Executors.newFixedThreadPool(3);
        for (Customer customer:cust){
            executor.submit(new EmailTask(customer));
            executor.submit(new WhatsAppTask(customer));

        }

            executor.shutdown();
    }
}