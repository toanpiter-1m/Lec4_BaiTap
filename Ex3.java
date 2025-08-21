
package Lec4_BaiTap;

import java.util.Scanner;

public class Ex3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("nhap nam: ");
        int n = scanner.nextInt();
        if(n%4==0&&n%100!=0){
            System.out.println("nam nhuan"); 
        }else {
            System.out.println("nam khong nhuan"); 
        }
                
    }
}