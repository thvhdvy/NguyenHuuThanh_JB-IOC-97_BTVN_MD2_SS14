package Gioi01_XuLyNgoaiLeATM;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Account my_acc = new Account(1000000);
        try
        {
            System.out.print("Nhap so tien can rut: ");
            String str = input.nextLine();
            double soTien = Double.parseDouble(str);
            my_acc.rutTien(soTien);
        }
        catch (NumberFormatException e)
        {
            System.out.println("Loi: Vui long nhap mot so hop le !");
        }
        catch (NhoHonPhiDuyTriException | RutQuaSoDuException e)
        {
            System.out.println(e.getMessage());
        }
    }
}
