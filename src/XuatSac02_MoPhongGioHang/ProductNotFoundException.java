package XuatSac02_MoPhongGioHang;

public class ProductNotFoundException extends Exception {
    public ProductNotFoundException() {
    }
    public ProductNotFoundException(String id) {
        super("Khong tim thay san pham id: " + id);
    }
}
