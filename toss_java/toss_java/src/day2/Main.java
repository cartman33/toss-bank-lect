package day2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("============== 자판기 ==============");
        System.out.println("[1]콜라 : 500, [2]사이다 : 500, [3]환타 : 300, [4]물 : 200, [5]돈 넣기, [6]종료");
        System.out.println("현재 금액 : 0");
        System.out.println("====================================");
        System.out.println("원하는 메뉴를 선택하시오.");

        Scanner scanner = new Scanner(System.in);
        int menu = scanner.nextInt();

        System.out.println("돈을 넣으시오.");
        int money = scanner.nextInt();

        System.out.println("메뉴 출력, 현재 금액 : " + money);

        while (true) {

            menu = scanner.nextInt();

            if (menu == 1) {
                if(money < 500) {
                    System.out.println("잔돈이 부족합니다.");
                }
                else {
                    money -= 500;
                    System.out.println("메뉴 출력, 현재 금액 : " + money);
                    System.out.println("콜라가 나왔습니다.");
                }
            }
            if (menu == 2) {
                if(money < 500) {
                    System.out.println("잔돈이 부족합니다.");
                }
                else {
                    money -= 500;
                    System.out.println("메뉴 출력, 현재 금액 : " + money);
                    System.out.println("사이다가 나왔습니다.");
                }

            }
            if (menu == 3) {
                if(money < 300) {
                    System.out.println("잔돈이 부족합니다.");
                }
                else {
                    money -= 300;
                    System.out.println("메뉴 출력, 현재 금액 : " + money);
                    System.out.println("환타가 나왔습니다.");
                }
            }
            if (menu == 4) {
                if(money < 200) {
                    System.out.println("잔돈이 부족합니다.");
                }
                else {
                    money -= 200;
                    System.out.println("메뉴 출력, 현재 금액 : " + money);
                    System.out.println("물이 나왔습니다.");
                }
            }
            if (menu == 6) {
                System.out.println("잔돈" + money + "원이 반환되었습니다.");
                break;
            }
        }
    }
}
