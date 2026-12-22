package day0;
import java.util.Scanner;

public class C_scanner_print {
    public static void main(String[] args) {
        String name = "이종엽";
        System.out.printf("이름 : %s\n", name);


        int age = 20;
        System.out.printf("나이 :%d\n", age);

        System.out.println("당신의 이름은?");

        Scanner sc = new Scanner(System.in);

        String username = sc.nextLine();

        System.out.printf("제 이름은 %s입니다\n" , username);

        System.out.printf("당신의 나이는?");
        int userage = sc.nextInt();
        System.out.printf("제 나이는 %d입니다\n" , userage);
    }
}
