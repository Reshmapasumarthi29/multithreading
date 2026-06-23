public class WhatsAppTask implements Runnable{

    private Customer customer;

    public WhatsAppTask(Customer customer) {
        this.customer = customer;
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " WhatsApp message sending to " + customer.getPhoneNumber());
        System.out.println("Hi " + customer.getCustName() + " , Big Billion Day Sale is live now. Get up to 80% discount on mobiles, laptops, fashion, and electronics. Hurry up! Since the ecommerce application may have thousands or lakhs of customers, sending notifications one by one using a single thread will take more time.");

        try {
            Thread.sleep(2000);
        }catch (Exception e){
            e.printStackTrace();
        }
        System.out.println( Thread.currentThread().getName()+ " message sent " +customer.getCustName());
    }
}
