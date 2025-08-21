package Lec4_BaiTap;

import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("nhap so a: ");
        int n1 = scanner.nextInt();
        System.out.print("nhap so b: ");
        int n2 = scanner.nextInt();
        scanner.nextLine();
        System.out.print("nhap toan tu: ");
        String t = scanner.nextLine();
        switch (t){
            case "+":System.out.print("a+b= "+(n1+n2));break;
            case "-":System.out.print("a-b= "+(n1-n2));break;
            case "*":System.out.print("a*b= "+(n1*n2));break;
            case "/":if(n2==0){
                System.out.println("sai");
            }else {
                System.out.println("a/b="+(n1/n2));
            }break;
        }
    }
}