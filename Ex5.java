
package Lec4_BaiTap;

import java.util.Scanner;

public class Ex5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
         System.out.print("nhap so: ");
        int n = scanner.nextInt();
          switch(n){
            case 2:System.out.println("thu 2");break;
            case 3:System.out.println("thu 3");break;
            case 4:System.out.println("thu 4");break;
            case 5:System.out.println("thu 5");break;
            case 6:System.out.println("thu 6");break;
            case 7:System.out.println("thu 7");break;
            case 1:System.out.println("chu nhat");break;
            default:System.out.println("nhap sai");
        }
    }
    
}
