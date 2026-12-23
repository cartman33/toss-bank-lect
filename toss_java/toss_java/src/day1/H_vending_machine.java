package day1;

import java.util.Scanner;

public class H_vending_machine {

    //돈넣기
    //메뉴 선택시 음료가 나옴, 돈 차감
    //종료시 잔돈 반환

    static final int coke = 500, cider = 500, fanta = 300, water = 200;

    public static void printMenu(int totalMoney) {
        System.out.println("============== 자판기 ==============");
        System.out.println("[1]콜라 : 500, [2]사이다 : 500, [3]환타 : 300, [4]물 : 200");
        System.out.println("[5]돈 넣기, [6]종료");
        System.out.println("현재 금액 : " + totalMoney + "원");
        System.out.println("==================================");
    }

    //메뉴 선택 함수
    public static int getChoice() { //main에서 getChoice 호출 및 입력
        Scanner sc = new Scanner(System.in);
        System.out.println("메뉴 선택해라 애송이");

        return sc.nextInt(); //return sc.nextInt(); 로 받고, 반환까지 한번에 가능
    }

    // 돈 입력 함수
    public static int getMoney() {
        Scanner sc = new Scanner(System.in);
        System.out.println("돈을 넣으세요");
        return sc.nextInt(); //값 반환
    }

    public static int calcMoney(int money, int menu) { //result = calcMoney(totalMoney, water); 이므로 매개변수가 2개 있어야됨
        //그래서 받아줄 매개변수 money, menu 함수에 넣기
        money -= menu;
        return money;
    }

    public static void calcMoneyException() {
        System.out.println("잔돈이 부족합니다");
    }

    public static void main(String[] args) {

        int totalMoney = 0;
        int result = -1; // 초기화

        while (true) {
            printMenu(totalMoney);
            //메뉴 번호를 사용자로 부터 받아주세요.
            int choice = getChoice();
            System.out.println(choice);
            //6번 누르면 종료
            if (choice == 6) {
                System.out.println("잔돈 " + totalMoney + "원이 반환되었습니다");
                break; //return? 교체?
            }
            //getmoney 함수 호출
            else if (choice == 5) {
                totalMoney += getMoney();

                //물
            } else if (choice == 4) {
                result = calcMoney(totalMoney, water);
                if (result < 0) {
                    calcMoneyException();
                } else {
                    totalMoney = result; // result는 돈을 차감한 값 대입
                    System.out.println("물이 나왔습니다.");
                }
                //환타
            } else if (choice == 3) {
                result = calcMoney(totalMoney, fanta);
                if (result < 0) {
                    calcMoneyException();
                } else {
                    totalMoney = result; // result는 돈을 차감한 값 대입
                    System.out.println("환타가 나왔습니다.");
                }
                //사이다
            } else if (choice == 2) {
                result = calcMoney(totalMoney, cider);
                if (result < 0) {
                    calcMoneyException();
                } else {
                    totalMoney = result; // result는 돈을 차감한 값 대입
                    System.out.println("사이다가 나왔습니다.");
                }
                //콜라
            } else if (choice == 1) {
                result = calcMoney(totalMoney, coke);
                if (result < 0) {
                    calcMoneyException();
                } else {
                    totalMoney = result; // result는 돈을 차감한 값 대입
                    System.out.println("콜라가 나왔습니다.");
                }
            }
        }
    }
}
