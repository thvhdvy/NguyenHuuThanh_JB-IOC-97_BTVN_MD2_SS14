package XuatSac02_MoPhongGioHang;

import XuatSac01_QuanLyGiaoDichNganHang.BankAccount;
import XuatSac01_QuanLyGiaoDichNganHang.BankAccountNotFoundException;
import XuatSac01_QuanLyGiaoDichNganHang.InsufficientFundsException;
import XuatSac01_QuanLyGiaoDichNganHang.InvalidAmountException;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product("P01", "Laptop Dell", 15000));
        products.add(new Product("P02", "iPhone 15", 25000));
        products.add(new Product("P03", "Ban phim co", 1200));
        products.add(new Product("P04", "Chuot Logitech", 450));
        products.add(new Product("P05", "Tai nghe Sony", 2300));
        ShoppingCart cart = new ShoppingCart();
        boolean flag = true;
        while (flag) {
            mainMenu();
            int choice = Integer.parseInt(input.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("Danh sach san pham: ");
                    for(Product p : products) {
                        System.out.println(p.toString());
                    }
                    break;
                case 2:
                    try
                    {
                        System.out.print("Nhap id san pham: ");
                        String id = input.nextLine();
                        Product p = findProduct(products, id);
                        System.out.print("Nhap so luong: ");
                        int quantity = Integer.parseInt(input.nextLine());
                        cart.addToCard(p, quantity);
                        System.out.println("Da them san pham vao gio!");
                    }
                    catch (ProductNotFoundException | InvalidQuantityException e)
                    {
                        System.out.println(e.getMessage());
                    }
                    catch (NumberFormatException e)
                    {
                        System.out.println("Nhap so luong khong hop le");
                    }
                    break;
                case 3:
                    try
                    {
                        System.out.print("Nhap id san pham muon xoa: ");
                        String id = input.nextLine();

                        cart.removeFromCard(id);
                    }
                    catch (ProductNotFoundException e)
                    {
                        System.out.println(e.getMessage());
                    }

                    break;
                case 4:
                    cart.displayCart();
                    break;
                case 5:
                    cart.checkout();
                    System.out.println("Da thanh toan!");
                    cart =  new ShoppingCart();
                    break;
                case 0:
                    System.out.println("Thank You!");
                    flag = false;
                    break;
                default:
                    System.out.println("Lua chon khong hop le");
                    break;
            }
        }

    }

    public static void mainMenu()
    {
        System.out.println("=========== MENU =========");
        System.out.println("1. Xem danh sach san pham");
        System.out.println("2. Them san pham vao gio hang");
        System.out.println("3. Xoa san pham khoi gio hang");
        System.out.println("4. Xem gio hang");
        System.out.println("5. Thanh toan");
        System.out.println("0. Thoat");
        System.out.println("==========================");
        System.out.print("Lua chon cua ban: ");
    }

    public static Product findProduct(ArrayList<Product> products, String id) throws ProductNotFoundException
    {
        for(Product p : products)
        {
            if(p.getId().equals(id))
            {
                return p;
            }
        }
        throw new ProductNotFoundException("id");

    }
}
