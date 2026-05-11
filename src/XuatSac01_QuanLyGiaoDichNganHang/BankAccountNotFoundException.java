package XuatSac01_QuanLyGiaoDichNganHang;

public class BankAccountNotFoundException extends Exception {
    public BankAccountNotFoundException() {}
    public BankAccountNotFoundException(String id) {
        super("Khong tim thay tai khoan id: " + id);
    }
}
