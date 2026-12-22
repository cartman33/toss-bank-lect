package day0;

import java.util.Scanner;

public class F_if_switch {

    public static void exam1() {

        int score = 90;
        if (score >= 90) {
            System.out.println("A학점임");
        }
    }

    public static void exam2() {
        int score = 9;

        if (score >= 90) {
            System.out.println("합격입니다");
        } else {
            System.out.println("불합격이여 gg여");
        }
    }

    public static void exam3() {
        System.out.println("점수를 입력해라");
        Scanner sc = new Scanner(System.in);
        int score = sc.nextInt();

        if (score >= 90) {
            System.out.println("A학점이여");
        } else if (score >= 80) {
            System.out.println("B학점이여");
        } else if (score >= 70) {
            System.out.println("C학점이여");
        } else System.out.println("나가리여 gg여");
    }

    public static void exam4() {
        System.out.println("점수를 입력해라");
        Scanner sc = new Scanner(System.in);
        int score = sc.nextInt();

        if (score >= 90) {
            if (score > 95) {
                System.out.println("A++이여 너 크랙이야");
            }
            System.out.println("A학점이여");
        } else if (score >= 80) {
            System.out.println("B학점이여");
        } else if (score >= 70) {
            System.out.println("C학점이여");
        } else {
            System.out.println("나가리여 gg여");
        }
    }

    //switch - case
    //switch 조건식 결과값이 반드시 정수, 문자열이여야함.
    //case 정수, 상수만 가능하며, 중복 X

    public static void exam5() {
        Scanner sc = new Scanner(System.in);
        System.out.println("음료 번호 눌러라");
        System.out.println("1.콜라 2.사이다 3. 환타");

        int menu = sc.nextInt();
        switch (menu) { //ctrl + alt + L 누르면 줄정리
            case 1:
                System.out.println("콜라나옴");
                break;
            case 2:
                System.out.println("사이다나옴");
                break;
            case 3:
                System.out.println("환타나옴");
                break;
            default:
                System.out.println("잘못누름");
        }
    }

    //A,B,C 학점 , 그외 F학점 점수에 맞게 생성

    public static char getGrade(int score) {
        if (score >= 90) {
            return ('A');
        } else if (score >= 80) {
            return ('B');
        } else if (score >= 70) {
            return ('C');
        } else {
            return ('F');
        }
    }

    public static void practice1() {

        Scanner sc = new Scanner(System.in);
        System.out.println("점수 입력해라잉");
        int score = sc.nextInt();

        char grade = getGrade(score);

        switch (grade) {
            case 'A':
                System.out.println("A학점");
                break;
            case 'B':
                System.out.println("B학점");
                break;
            case 'C':
                System.out.println("C학점");
                break;
            default:
                System.out.println("F학점");
        }
    }

    public static void exam6() {
        Scanner sc = new Scanner(System.in);
        System.out.println("1~12월중 하나를 입력");
        int month = sc.nextInt();

        switch (month) {
            case 1:
            case 2:
            case 3:
                System.out.println("1분기");
                break;
            case 4:
            case 5:
            case 6:
                System.out.println("2분기");
                break;
            case 7:
            case 8:
            case 9:
                System.out.println("3분기");
                break;
            case 10:
            case 11:
            case 12:
                System.out.println("4분기");
                break;
        }
    }

    public static void main(String[] args) {
        exam6();
    }
}
