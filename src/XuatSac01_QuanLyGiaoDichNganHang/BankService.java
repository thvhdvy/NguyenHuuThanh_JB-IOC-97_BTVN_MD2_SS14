package XuatSac01_QuanLyGiaoDichNganHang;

import javax.security.auth.login.AccountNotFoundException;
import java.util.ArrayList;

public class BankService {

    public BankAccount findAccount(ArrayList<BankAccount> lst, String id) throws BankAccountNotFoundException
    {
        for(BankAccount a : lst)
        {
            if(a.getAccountId().equalsIgnoreCase(id))
                return a;
        }
        throw new BankAccountNotFoundException(id);
    }

    public void transfer(BankAccount from, BankAccount to, double amount) throws  InvalidAmountException, InsufficientFundsException
    {
        System.out.println("-------- DANG BAT DAU QUA TRINH CHUYEN KHOAN -----------");
        if(amount < 0)
        {
            throw new InvalidAmountException("So tien chuyen phai > 0!");
        }
        if(from.getBalance() < amount)
        {
            throw new InsufficientFundsException("So du hien tai khong du");
        }

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
        System.out.println("------ CHUYEN KHOAN THANH CONG -------");
    }
}
