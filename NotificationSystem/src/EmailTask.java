public class EmailTask implements Runnable{

    private Customer customer;

    public EmailTask(Customer customer) {
        this.customer = customer;
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " Email sending to " + customer.getEmail());
        System.out.println("Hi " + customer.getCustName() + " , Big Billion Day Sale is live now. Get up to 80% discount on mobiles, laptops, fashion, and electronics. Hurry up! Since the ecommerce application may have thousands or lakhs of customers, sending notifications one by one using a single thread will take more time.");

        try {
            Thread.sleep(2000);
        }catch (Exception e){
            e.printStackTrace();
        }
        System.out.println( Thread.currentThread().getName()+ " email sent " + customer.getCustName());
    }
}
