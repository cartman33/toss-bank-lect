package day5;

import java.util.Objects;
import java.util.Scanner;

public class R_account_book {

    //[실습] 데이터베이스(다차원 배열) - 가계부
    //날짜별로 아이템 (제품명, 가격) 맨아래 : 합계 => 날짜, 아이템명, 가격
    //조회 : 날짜 조회
    //수정 : 날짜 조회 후 인덱스로 수정
    //삭제 : 아이템 삭제, 날짜 삭제
    //종료

    static String[][] items = new String[100][2];//항목은 100개까지 일단 입력 받음
    static int[] prices = new int[100]; //가격만 받을거라 1차원 배열
    static int nullPoint = 0; //빈칸의 위치
    static Scanner sc = new Scanner(System.in);

    public static void selectMenu() {
        while (true) {
            System.out.println("가계부에 오신걸 환영합니다 메뉴 선택 : [1]추가, [2]조회, [3]수정, [4]삭제, [5]종료");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    create();
                    break;
                case 2:
                    read();
                    break;
                case 3:
                    update();
                    break;
                case 4:
                    delete();
                    break;
                case 5:
                    System.out.println("굿바이엽");
                    return; //break는 switch만 끝냄, return은 함수 종료
                default:
                    System.out.println("제대로 눌러라잉");
            }
        }
    }

    public static void printSum() { //합계 출력
        int sum = 0;
        for(int i = 0; i < prices.length; i++) {
            sum += prices[i];
        }
        System.out.printf("합계 %d\n", sum);
    }

    public static void create() {
        System.out.println("몇 개 입력할건데?");

        int qty = sc.nextInt(); // 개수

        if (qty > 100 - nullPoint) { //100칸 - 빈칸의 위치를 빼면 남은 칸이 나옴 남은 칸보다 많으면
            System.out.println("너무 많아요");
        }
        else {
            for (int i = 0; i < qty; i++) {
                System.out.println("날짜 입력");
                items [nullPoint][0]= sc.next();

                System.out.println("아이템명 입력");
                items [nullPoint][1]= sc.next();

                System.out.println("가격 입력");
                prices [nullPoint]= sc.nextInt();
                nullPoint++;
            }
        }
        printSum();
    }

    public static void read() {//날짜를 입력하면 항목 출력되게끔

        System.out.println("조회하려면 날짜를 입력하세요");

        String day = sc.next();

        for (int i = 0; i < nullPoint; i++) {
            if (day.equals(items[i][0])) {
                System.out.print(items[i][0]);
                System.out.print(" ");
                System.out.print(items[i][1]);
                System.out.print(" ");
                System.out.println(prices[i]);
            }
        }
    }

    public static void update() {

    }

    public static void delete() {

    }

    public static void main(String[] args) {
        selectMenu();
    }
}
