package day5;

import java.util.Scanner;

public class R_account_book {

    //[실습] 데이터베이스(다차원 배열) - 가계부
    //날짜별로 아이템 (제품명, 가격) 맨아래 : 합계 => 날짜, 아이템명, 가격
    //조회 : 날짜 조회
    //수정 : 날짜 조회 후 인덱스로 수정
    //삭제 : 아이템 삭제, 날짜 삭제
    //종료

    static String[][] items = new String[100][3]; //항목은 100개까지 일단 입력 받음

    public static void selectMenu() {
        while (true) {
            System.out.println("가계부에 오신걸 환영합니다 메뉴 선택 ㄱ : [1]추가, [2]조회, [3]수정, [4]삭제, [5]종료");
            Scanner sc = new Scanner(System.in);
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    create();
                case 2:
                    read();
                case 3:
                    update();
                case 4:
                    delete();
                case 5:
                    System.out.println("굿바이엽");
                    return;
                default:
                    System.out.println("제대로 눌러라잉");
            }
        }
    }

    public static void create() {
        System.out.println("몇 개 입력할건데?");
        Scanner sc = new Scanner(System.in);
        int Qty = sc.nextInt();

        if (Qty == items.length) { //수량이 item길이보다 많을때
            System.out.println("너무 많아");
        }

        for (int i = 0; i < Qty; i++) {
            System.out.println("날짜 입력");
            String day = sc.nextLine();

        }
    }

    public static void read() {

    }

    public static void update() {

    }

    public static void delete() {

    }

    public static void main(String[] args) {
        selectMenu();
    }
}
