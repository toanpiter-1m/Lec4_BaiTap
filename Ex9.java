
package Lec4_BaiTap;

import java.util.Scanner;

public class Ex9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("nhap so: ");
        int n = scanner.nextInt();
        int abs = (n > 0) ? n : n*(-1);
        System.out.println(abs);
   
    }
}
