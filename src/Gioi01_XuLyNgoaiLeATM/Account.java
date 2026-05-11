package Gioi01_XuLyNgoaiLeATM;

public class Account {
    private double balance;
    public final double maintain_fee = 50000;
    public Account(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getMaintain_fee() {
        return maintain_fee;
    }

    public void rutTien(double soTien) throws NhoHonPhiDuyTriException, RutQuaSoDuException
    {
        if (soTien > this.getBalance()) {
            throw new RutQuaSoDuException("Loi: So tien rut vuot qua so du!");
        }
        if(this.getBalance() - soTien < this.getMaintain_fee()){
            throw new NhoHonPhiDuyTriException("Loi: Tai khoan phai duy tri so du toi thieu 50000 dong !");
        }
        this.setBalance(this.getBalance() - soTien);
        System.out.println("Rut tien thanh cong !");
        System.out.println("So tien da rut: " + soTien);
        System.out.println("So du con lai: " + this.getBalance());
    }

}
