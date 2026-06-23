import java.util.ArrayList;
import java.util.List;

public class BankService {

    public List<BankAccount> getAllAccounts() {
         List<BankAccount> accounts = new ArrayList<>();
        accounts.add(new BankAccount(2345678,"John"));
        accounts.add(new BankAccount(23458978,"sneha"));
        accounts.add(new BankAccount(23456778,"david"));
        accounts.add(new BankAccount(34256788,"joseph"));
        accounts.add(new BankAccount(12345678,"sushma"));
        accounts.add(new BankAccount(89074378,"abc"));
        accounts.add(new BankAccount(98643213,"jyothi"));
        accounts.add(new BankAccount(67098877,"vani"));
        accounts.add(new BankAccount(789086279,"aravind"));

        return accounts;
    }

     public List<AccTx> getTxHistory(String startDate, String endDate, long accNumber){

        List<AccTx> txList = new ArrayList<>();
        txList.add(new AccTx("Tx0001"));
        txList.add(new AccTx("Tx0002"));
        txList.add(new AccTx("Tx0021"));
        txList.add(new AccTx("Tx0201"));
        txList.add(new AccTx("Tx2001"));

        return txList;
     }
}
