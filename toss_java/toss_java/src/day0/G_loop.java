package day0;

import java.util.Scanner;

public class G_loop {

    public static void exam1() {
        for (int i = 0; i < 10; i++) {
            System.out.println("cnt : " + i);
        }
    }

    public static void exam2() { // 구구단
        for (int i = 2; i < 10; i++) {
            for (int j = 1; j < 10; j++) {
                System.out.printf("%d * %d = %d\n", i, j, i * j);
            }
        }
    }

    //continue 1 ~ 100까지 짝수만 출력

    public static void exam3() {
        for (int i = 1; i <= 100; i++) {
            if (i % 2 != 0) { //2로 나눴을때 나머지가 0이 아니면 홀수이므로 continue;
                continue;
            }
            System.out.println("cnt : " + i);
        }
    }

    //홀수만
    public static void exam4() {
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) { //2로 나눴을때 나머지가 0이 아니면 홀수이므로 continue;
                continue;
            }
            System.out.println("cnt : " + i);
        }
    }

    //break;
    public static void exam5() {
        for (int i = 1; i <= 100; i++) {
            System.out.println("cnt : " + i);
            if (i == 30) { //30일때 break;
                break;
            }
        }
    }

    //삼중루프
    public static void exam6() {
        for (int i = 0; i <= 3; i++) {
            System.out.println("1번째 cnt : " + i);
            for (int j = 0; j <= 3; j++) {
                System.out.println("2번째 cnt : " + i);
                for (int k = 0; k <= 3; k++) {
                    System.out.println("3번째 cnt : " + i);
                }
            }
        }
    }

    public static void exam7() {
        int i = 0;
        for (; i < 10; i++) {
            System.out.println(i++);
        }
    }


    public static void exam8() {
        int i = 0;
        for (; ; ) {
            if (i > 10) break;
            System.out.println(++i);
        }
    }

    //무한 루프
    public static void exam9() {
        int i = 0;
        for (; true; ) {
            System.out.println(i++);
        }
    }

    //구구단 9~2단
    public static void exam10() {
        for (int j = 9; j >= 1; j--) {
            for (int i = 9; i >= 1; i--) {
                System.out.printf("%d * %d = %d\n", j, i, j * i);
            }
        }
    }

    //while

    public static void exam11() {
        int cnt = 0;
        while (cnt <= 10) {
            System.out.println("cnt : " + cnt);
            cnt++;
        }
    }

    public static void exam12() {
        int cnt = 1;
        while (cnt < 10) {
            System.out.printf("2 x %d = %d\n", cnt, cnt * 2);
            cnt++;
        }
    }


    //구구단 출력 while문으로
    public static void exam13() {

        int dan = 2;

        while (dan < 10) {
            int cnt = 1;
            while (cnt < 10) {
                System.out.printf("%d * %d = %d\n", dan, cnt,  dan * cnt);
                cnt++;
            }
            dan++;
        }
    }

    //정수 입력시 출력 후 0일땐 break;
    public static void exam14() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            int sum = 0; //while 시작시 초기화
            int n = sc.nextInt();

            if (n == 0) {
                break;
            }

            for (int i = 1; i <= n; i++) {
                sum += i;
            }
            System.out.println(sum);
        }
    }

    public static void exam15() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            int dan = sc.nextInt();
            if (dan == 0) {
                break;
            }

            for(int i = 1; i <= 9; i++) {
                System.out.printf("%d * %d = %d\n", dan, i, dan * i);
            }
        }
    }

    //10까지 짝수인것만 출력
    public static void exam16() {
        int i = 1;
        while (i <= 10) {
            if(i % 2 == 0) {
                System.out.println(i);
            }
            i++;
        }
    }

    public static void exam17() {
        int i = 0;
        while (i != 0) {
            System.out.println("while문입니다");
        }

        do {
            System.out.println("do- while문임");
        } while (i != 0); //do-while문에서는 실행 이후 조건 검사를 하기 때문에 적어도 1번은 실행이 됨
    }


    public static void main(String[] args) {
        exam17();
    }
}


