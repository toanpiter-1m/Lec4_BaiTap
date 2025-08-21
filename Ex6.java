
package Lec4_BaiTap;

import java.util.Scanner;

public class Ex6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("nhap diem: ");
        double d = scanner.nextDouble();
        if (9.0<=d  && d<=10){
        System.out.println("xuat sac");
    } else if(8.0<=d  && d<=8.9) {
            System.out.println(" gioi");
    } else if(6.5<=d  && d<=7.9) {
            System.out.println(" kha");
    } else if(5.0<=d && d<=6.5) {
            System.out.println(" trung binh");
    } else if(d<5.0){
        System.out.println("rot");
    }
    }
}
