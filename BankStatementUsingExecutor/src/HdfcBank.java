import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class HdfcBank {

    BankService service = new BankService();

    public void generateStatements(){

        String startDate ="01-05-2026";
        String lastDate = "31-05-2026";

        List<BankAccount> acc = service.getAllAccounts();
        ExecutorService executor = Executors.newFixedThreadPool(3);
        for(BankAccount account:acc){
            executor.submit(()->{
                List<AccTx> txList = service.getTxHistory(startDate,lastDate, account.getAccNumber());
                preparestmtpdf(txList,account);
            });

        }
        executor.shutdown();
    }

    public void preparestmtpdf(List<AccTx> txList, BankAccount acc){
        System.out.println(Thread.currentThread().getName() +"generated pdf for " +acc.getAccNumber());
        try{
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            System.out.println("can't generate pdf");
        }

        System.out.println(Thread.currentThread().getName() + "send pdf to customer email as an attachment");
    }

    public static void main(String[] args) {
            new HdfcBank().generateStatements();
    }



}