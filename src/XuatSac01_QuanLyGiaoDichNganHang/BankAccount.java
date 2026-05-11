package XuatSac01_QuanLyGiaoDichNganHang;

import java.util.Scanner;

public class BankAccount {
    private String accountId;
    private double balance;

    public BankAccount(){}
    public BankAccount(String accountId, double balance) {
        this.accountId = accountId;
        this.balance = balance;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void withdraw(double balance) throws InvalidAmountException, InsufficientFundsException
    {
        if(balance > this.getBalance()){
            throw new InsufficientFundsException("So du tai khoan khong du!");
        }
        if(balance <= 0){
            throw new InvalidAmountException("So tien rut > 0!");
        }
        this.balance -= balance;
    }

    public void deposit(double balance) throws InvalidAmountException
    {
        if(balance <= 0){
            throw new InvalidAmountException("So tien gui > 0!");
        }
        this.balance += balance;
    }

    public void display()
    {
        System.out.println("ID: "  + this.getAccountId());
        System.out.println("Balance: " + this.getBalance());
    }
}
