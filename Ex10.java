
package Lec4_BaiTap;

import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("nhap canh a: ");
        double a = scanner.nextDouble();
        System.out.print("nhap canh b: ");
        double b = scanner.nextDouble();
         System.out.print("nhap canh c: ");
        double c = scanner.nextDouble();
        while (a <= 0 || b <= 0 || c <= 0) {
            System.out.println("sai");
        }
        if (a <= b + c && b <= a + c && c <= a + b) {
            if (a == b && a == c) {
                System.out.println("tam giac deu");
            } else if (a == b || a == c || b == c) {
                System.out.println("tam giac can");
            } else {
                System.out.println("tam giac binh thuong");
            }
        } else {
            System.out.println("sai");
        }
    }
    
}
