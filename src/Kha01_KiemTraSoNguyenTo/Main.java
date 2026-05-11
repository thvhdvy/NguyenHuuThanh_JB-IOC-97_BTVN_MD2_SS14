package Kha01_KiemTraSoNguyenTo;

import java.io.InvalidClassException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try
        {
            int n = nhapSo(input);
            System.out.println("So nguyen to: " + checkPrime(n));
        }
        catch (InputMismatchException e)
        {
            System.out.println("Vui long nhap so nguyen!");
        }
        catch (InvalidValueException e)
        {
            System.out.println(e.getMessage());
        }

    }

    public static int nhapSo(Scanner input) throws InputMismatchException, InvalidValueException
    {
        System.out.print("Nhap so: ");
        int n = input.nextInt();
        if (n <= 0)
        {
            throw new InvalidValueException("Nhap so > 0 !");
        }
        return n;
    }

    public static boolean checkPrime(int n)
    {
        if (n < 2) return false;
        for(int i = 2; i < n; i++)
        {
            if (n % i == 0)
            {
                return false;
            }
        }
        return true;
    }
}
