package Kha02_ChuyenSoThanhChuoi;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int soChuoi = 4;
        ArrayList<String> khongHopLe = new ArrayList<>();
        ArrayList<Integer> hopLe = new ArrayList<>();
        for (int i = 1; i <= soChuoi; i++) {
            System.out.print("Nhap chuoi: ");
            String str = null;
            try {
                str = input.nextLine();
                int new_str = Integer.parseInt(str);
                hopLe.add(new_str);
            } catch (NumberFormatException e) {
                System.out.println("Chuoi so nguyen khong hop le");
                khongHopLe.add(str);
            }
        }
        System.out.println("Ds hop le: " + hopLe);
        System.out.println("Ds khong hop le: " + khongHopLe);
    }
}
