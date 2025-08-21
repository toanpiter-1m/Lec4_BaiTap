
package Lec4_BaiTap;

import java.util.Scanner;

public class Ex8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("nhap x: ");
        double x = scanner.nextDouble();
        System.out.print("nhap y: ");
        double y = scanner.nextDouble();
        if (x>0 && y>0){
            System.out.println("diem nam trong goc phan tu thu " +1);
        }else if(x<0 && y>0){
            System.out.println("diem nam trong goc phan tu thu " +2);
        }else if(x<0 && y<0){
            System.out.println("diem nam trong goc phan tu thu " +3);
        }else if(x>0 && y<0){
            System.out.println("diem nam trong goc phan tu thu " +4);
        }else if(x==0 || y==0){
            System.out.println("diem nay nam tren truc " );
        }
    }
}
