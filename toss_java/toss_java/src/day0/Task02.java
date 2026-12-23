package day0;

import java.util.Scanner;

public class Task02 {
    public static void main(String[] args) {

        System.out.println("============== 자판기 ==============\n" +
                "[1]콜라 : 500, [2]사이다 : 500, [3]환타 : 300, [4]물 : 200, [5]돈 넣기, [6]종료\n" +
                "현재 금액 : 0\n" +
                "====================================");

        Scanner sc = new Scanner(System.in);

        int money = 0;

        while (true) {

            System.out.printf("([1]콜라 : 500, [2]사이다 : 500, [3]환타 : 300, [4]물 : 200, [5]돈 넣기, [6]종료, 현재 금액 : %d)\n", money);

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    if(money >= 500) {
                        System.out.println("콜라가 나왔습니다.");
                        money -= 500;
                    }
                    else {
                        System.out.println("잔돈이 부족합니다.");
                    }
                    break;
                case 2:
                    if(money >= 500) {
                        System.out.println("사이다가 나왔습니다.");
                        money -= 500;
                    }
                    else {
                        System.out.println("잔돈이 부족합니다.");
                    }
                    break;
                case 3:
                    if(money >= 300) {
                        System.out.println("환타가 나왔습니다.");
                        money -= 300;
                    }
                    else {
                        System.out.println("잔돈이 부족합니다.");
                    }
                    break;
                case 4:
                    if(money >= 200) {
                        System.out.println("물이 나왔습니다.");
                        money -= 200;
                    }
                    else {
                        System.out.println("잔돈이 부족합니다.");
                    }
                    break;
                case 5:
                    System.out.printf("돈을 넣으시오.");
                    money += sc.nextInt(); // 돈을 넣고 또 넣을 수 있기 때문에 +=으로 변경
                    break;
                case 6:
                    System.out.printf("잔돈 %d원이 반환되었습니다", money);
                    return;
            }

        }

    }
}
