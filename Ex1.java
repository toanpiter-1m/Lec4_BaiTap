
package Lec4_BaiTap; 
import java.util.Scanner;
public class Ex1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("nhap so: ");
        int s = scanner.nextInt();
        if (s % 2 == 0){
            System.out.println("so chan");
        }else{
            System.out.println("so le");
        }
    }
}