package Gioi02_KiemTraSoDT;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Nhap day so dien thoai: ");
        String phone_list = input.nextLine();
        String[] phone_list_array = phone_list.split(",");
        ArrayList<String> valid = new ArrayList<>();
        ArrayList<String> invalid = new ArrayList<>();
        for(String s : phone_list_array) {
            try
            {
                s = s.trim();
                validatePhoneNumber(s);
                valid.add(s);
            }
            catch(InvalidPhoneNumberLengthException | InvalidSpaceContainsException | InvalidCharacterException e) {
                //System.out.println(e.getMessage());
                invalid.add(s);
            }
        }
        System.out.println("So dien thoai hop le: ");
        for(String s : valid) {
            System.out.println("- " + s);
        }
        System.out.println("\nSo dien thoai khong hop le: ");
        for(String s : invalid) {
            System.out.print("- " + s + ": ");
            try
            {
                validatePhoneNumber(s);
            }
            catch(InvalidPhoneNumberLengthException | InvalidSpaceContainsException | InvalidCharacterException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static void validatePhoneNumber(String phone) throws InvalidPhoneNumberLengthException, InvalidSpaceContainsException, InvalidCharacterException
    {
        if (phone.contains(" "))
        {
            throw new InvalidSpaceContainsException("Khong duoc chua khoang trang");
        }

        if(phone.length() != 10)
        {
            throw new InvalidPhoneNumberLengthException("Do dai khong hop le (10)");
        }

        try {
            long i =  Long.parseLong(phone);
        }
        catch(NumberFormatException e) {
            throw new InvalidCharacterException("Chua ky tu khong hop le");
        }
    }
}
