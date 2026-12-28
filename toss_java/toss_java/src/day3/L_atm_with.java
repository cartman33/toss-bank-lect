package day3;

import java.util.Scanner;

public class L_atm_with {

    // [요구사항]
    // 비밀번호 확인 -> 3번 틀리면 종료
    // 입금, 출금, 잔액 조회
    // 잔액이 부족하거나 0원 이하의 금액이면 안내만한다.

    static final int PASSWORD = 1234;
    static final int MAX_TRY = 3;

    public static int getPassword() {
        Scanner sc = new Scanner(System.in);
        System.out.println("비밀번호를 입력해주세요.");

        return sc.nextInt();
    }

    public static void printMenu() {
        System.out.println("============== ATM ==============\n" +
                "[1]입금 [2]출금 [3]잔액 조회 [4]종료\n" +
                "=================================\n");
    }

    public static int getChoice() {
        Scanner sc = new Scanner(System.in);
        System.out.println("원하는 번호를 입력하세요");

        return sc.nextInt();
    }

    public static int getMoney() {
        Scanner sc = new Scanner(System.in);
        System.out.println("금액을 입력하세요");

        return sc.nextInt();
    }

    public static int deposit(int balance, int money) {
        return balance + money; // 2개 더해서 return
    }

    public static int withdraw(int balance, int money) {
        return balance - money;
    }

    public static void main(String[] args) {

        // 비밀번호 확인
        int tryCnt = 0;

        while (true) {

            // 사용자로부터 비밀번호를 받는다.(함수로 작성해주세요.)
            int password = getPassword();

            // 비밀번호 비교 -> 맞다면 break로 while문 탈출
            if (password == PASSWORD) {
                System.out.println("로그인되었습니다.");
                break;
            }

            // 3번 틀렸다면 종료시켜 주세요.
            tryCnt++;
            if (tryCnt == MAX_TRY) {
                System.out.println("비밀번호를 " + MAX_TRY + "회 틀려 종료합니다.");
                return;
            }

            // 현재 몇 번 틀렸는지만 출력해주세요
            System.out.println("비밀번호가 틀렸습니다. (남은 기회 : " + (MAX_TRY - tryCnt) + "번)");
        }

        int balance = 0;
        while (true) {
            printMenu();
            int choice = getChoice();
            int money = 0;

            switch (choice) {
                case 1:
                    money = getMoney();
                    if (money <= 0) {
                        System.out.println("0원보다 더 큰 금액을 넣으세요");
                    } else {
                        balance = deposit(balance, money);
                        System.out.println(money + "원이 입금되었습니다.");
                    }
                    break;
                case 2:
                    money = getMoney(); //돈을 가져옴
                    if (money <= 0) {
                        System.out.println("0원보다 더 큰 금액을 넣으세요");
                    } else if (money > balance) { //현재 금액보다 빼려는 금액이 더 크면
                        System.out.println("잔액이 부족합니다");
                    } else {
                        balance = withdraw(balance, money);
                        System.out.println(money + "원이 출금되었습니다.");
                    }
                    break;
                case 3:
                    System.out.println("현재 잔액은 " + balance + " 원입니다");
                    break;
                case 4:
                    System.out.println("이용해주셔서 감사합니다");
                    return;
                default:

            }
        }
    }
}
