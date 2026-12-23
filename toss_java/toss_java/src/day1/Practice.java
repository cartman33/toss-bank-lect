package day1;

import java.util.Scanner;

public class Practice { //클래스 안에 함수 만들어야됨

    //비밀번호와 잔액은 1234, 500으로 상수 설정
    static final int PASSWORD = 1234, FEE = 500;

    static final Scanner sc = new Scanner(System.in);

    // login 함수 , 비밀번호를 최대 3번 입력받아 맞으면 true, 모두 틀리면 false를 return
    public static boolean login() {

        int count = 3;

        while (count > 0) {
            System.out.println("비밀번호 : ");
            if (PASSWORD == sc.nextInt()) {
                System.out.println("로그인 성공\n");
                return true;
            } else {
                count--;
                System.out.printf("틀렸습니다. 남은 횟수 %d번\n", count);
            }
        }
        return false;
    }

    // 메뉴 함수, 메뉴와 현재 잔액 출력
    public static void printMenu(int balance) {
        System.out.printf("[1]입금 [2]출금 [3]잔액 조회 [4]종료\n");
        System.out.printf("현재 잔액 : %d\n", balance);
    }

    // 입금 함수 0보다 큰 금액이 입력될 때까지 반복해서 입력받아 반환 , 입금
    public static int getAmount(String message) {
        int amount;

        do {
            System.out.println(message);
            amount = sc.nextInt(); // 실제 금액 입력

            if (amount < 0) {
                System.out.println("0원보다 더 큰 금액을 입력하세요");// ③ 0 이하면 안내 문구 출력
            }
        } while (amount <= 0); /* 어떤 금액일 때 다시 받아야 할까? */

        return amount;
    }

    // 출금함수 출금액과 수수료를 뺀 잔액을 반환 (음수면 잔액 부족)
    public static int calcWithdraw(int balance, int amount) {
        return balance - (amount + FEE); // balance : 잔액, amount : 입출금 금액, 500 : 수수료 = FEE
    }

    //메인 함수
    public static void main(String[] args) {

        //로그인 함수 호출 , True, False 호출하기에 !하면 False일 경우 return으로 종료
        //로그인 실패시 종료
        if (!login()) {
            return;
        }
        int balance = 0; //balance 잔액 변수는 main에서 선언 및 초기화

        //로그인에 성공했다면 while true 무한루프
        while (true) {

            //메뉴 함수 호출
            printMenu(balance);

            int choice = sc.nextInt();

            if (choice == 1) {
                balance += getAmount("입금할 금액: ");
            }

            else if (choice == 2) {
                int amount = getAmount("출금할 금액: ");
                int result = calcWithdraw(balance, amount);
                if(result < 0) {
                    System.out.println("잔액이 부족합니다");
                }
                else {
                    balance = result; //result가 잔액이 되어야함
                }
            }

            else if (choice == 3) {
                System.out.printf("현재 잔액: %d 원\n", balance);
            }

            else if (choice == 4) {
                printMenu(balance);
                break;
            }
            else {
                System.out.println("다른 숫자는 넣지 마세요");
            }
        }
    }
}
