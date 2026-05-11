package XuatSac01_QuanLyGiaoDichNganHang;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        BankAccount b1 = new BankAccount("B1", 10000);
        BankAccount b2 = new BankAccount("B2", 12000);
        ArrayList<BankAccount> bankAccounts = new ArrayList<>();
        bankAccounts.add(b1);
        bankAccounts.add(b2);
        BankService bankService = new BankService();
        boolean flag = true;
        while (flag) {
            System.out.println("Account Id: " + b1.getAccountId());
            System.out.println("1. Gui tien");
            System.out.println("2. Rut tien");
            System.out.println("3. Chuyen tien");
            System.out.println("4. Tai khoan");
            System.out.print("Lua chon: ");
            int choice = Integer.parseInt(input.nextLine());
            switch (choice) {
                case 1:
                    try
                    {
                        System.out.print("Nhap so tien gui: ");
                        double amount = Double.parseDouble(input.nextLine());
                        b1.deposit(amount);
                    }
                    catch (NumberFormatException e)
                    {
                        System.out.println("Vui long nhap so !");
                    }
                    catch (InvalidAmountException e)
                    {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 2:
                    try
                    {
                        System.out.print("Nhap so tien rut: ");
                        double amount = Double.parseDouble(input.nextLine());
                        b1.withdraw(amount);
                    }
                    catch (NumberFormatException e)
                    {
                        System.out.println("Vui long nhap so !");
                    }
                    catch (InvalidAmountException | InsufficientFundsException e)
                    {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    try
                    {
                        // check nguoi nhan
                        System.out.print("Nhap id tai khoan nhan: ");
                        String id_to = input.nextLine();
                        BankAccount to = bankService.findAccount(bankAccounts, id_to);
                        // nhap so tien chuyen
                        System.out.print("Nhap so tien chuyen: ");
                        double amount = Double.parseDouble(input.nextLine());
                        bankService.transfer(b1, to, amount);
                    }
                    catch (BankAccountNotFoundException | InvalidAmountException | InsufficientFundsException e)
                    {
                        System.out.println(e.getMessage());
                    }
                    catch (NumberFormatException e)
                    {
                        System.out.println("Vui long nhap so !");
                    }
                    break;
                case 4:
                    b1.display();
                    break;
                default:
                    System.out.println("Lua chon khong hop le");
                    break;
            }
        }
    }
}
