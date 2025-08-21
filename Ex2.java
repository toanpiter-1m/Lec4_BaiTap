
package Lec4_BaiTap;

import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("nhap tuoi: ");
        int t = scanner.nextInt();
        if (0<=t  && t<=12){
        System.out.println("tre em");
    } else if(13<=t  && t<=19) {
            System.out.println(" thieu nien");
    } else if(20<=t  && t<=59) {
            System.out.println(" nguoi lon");
    } else if(60<=t) {
            System.out.println(" nguoi cao tuoi");
    }
    }
}