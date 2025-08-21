
package Lec4_BaiTap;

import java.util.Scanner;

public class Ex7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("nhap so a: ");
        int n1 = scanner.nextInt();
        System.out.print("nhap so b: ");
        int n2 = scanner.nextInt();
        System.out.print("nhap so c: ");
        int n3 = scanner.nextInt();
        if (n1<n2&&n2<n3){
            System.out.println(n3);
        }else if (n1<n3&&n3<n2){
            System.out.println(n2);
        }else {
            System.out.println(n1);
        }
    }
}