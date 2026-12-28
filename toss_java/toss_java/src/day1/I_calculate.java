package day1;

import java.util.Scanner;

public class I_calculate {

    public static void printMenu() {
        System.out.println("============== 계산기 ==============\n" +
                "[1]더하기 [2]빼기 [3]곱하기 [4]나누기 [5]나머지 [6]종료\n" +
                "====================================\n" +
                "원하는 연산을 선택하세요.\n");
    }

    public static void main(String args[]) {
        while (true) {
            printMenu();

            Scanner sc = new Scanner(System.in);
            int menu = sc.nextInt();

            if (menu == 6) { //case 대신에 6 입력시 종료
                System.out.println("계산기를 종료합니다");
                return;
            }

            System.out.println("첫번째 숫자를 입력해주세요");
            int num = sc.nextInt();
            System.out.println("두번째 숫자를 입력해주세요");
            int num2 = sc.nextInt();

            switch (menu) {

                case 1:
                    System.out.printf("%d + %d = %d\n", num, num2, num + num2);
                    break;
                case 2:

                    System.out.printf("%d - %d = %d\n", num, num2, num - num2);
                    break;
                case 3:
                    System.out.printf("%d * %d = %d\n", num, num2, num * num2);
                    break;
                case 4:
                    System.out.printf("%d / %d = %.2f\n", num, num2, (double)(num / num2));
                    break;
                case 5:
                    System.out.printf("%d %% %d = %d\n", num, num2, num % num2);
                    break;
                default:
                    System.out.println("다른 숫자를 입력해주세요");
                    break;
            }
        }
    }
}