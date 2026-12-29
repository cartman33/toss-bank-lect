package day3;

import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class I_array_hw {

    static final int TRY_CNT = 1000; //주사위 던지는 횟수

    public static void print_str(int[] str) {
        System.out.println(Arrays.toString(str)); //toString으로 하면 문자열로 출력됨 !!
    }

    public static int sum_str(int[] str) {
        int sum = 0;
        for (int i = 0; i < str.length; i++) {
            sum += str[i];
        }
        return sum;
    }

    public static double avg_str(int[] str) {
        sum_str(str);
        double avg = (double) sum_str(str) / str.length;

        return avg;
    }

    public static int max_str(int[] str) {
        int max = str[0];
        int idx = 0;
        for (int i = 1; i < str.length; i++) {
            if (str[i] > max) {
                max = str[i];
                idx = i;
            }
        }
        return idx;
    }

    public static int min_str(int[] str) {
        int min = str[0];
        int idx = 0;
        for (int i = 1; i < str.length; i++) {
            if (str[i] < min) {
                min = str[i];
                idx = i;
            }
        }
        return idx;
    }

    public static int cnt_avg(int[] str) {
        int cnt = 0;
        for (int i = 0; i < str.length; i++) {
            if (str[i] >= avg_str(str)) {
                cnt++;
            }
        }
        return cnt;
    }

    public static int[] dice (int[] dice_str) {
        //요구사항
        //굴리는 횟수 1000은 바뀌지 않는 값으로 선언한다.
        //굴릴 횟수를 받아 눈마다 나온 횟수를 배열로 돌려주는 함수를 만든다.
        //눈마다 변수를 6개 만들지 않고, 배열 하나로 센다.
        //눈마다 횟수와 함께, 10번마다 * 하나씩 막대를 출력한다.

        Random rand = new Random();

        for (int i = 0; i < TRY_CNT; i++) { //상수 1000번을 굴림
            dice_str[rand.nextInt(6)]++;
        }
        return dice_str;
    }

    public static void print_dice(int[] dice_str) {
        //주사위 1000번 굴리기
        //1 : 159번 ***************
        //2 : 142번 **************
        //3 : 180번 ******************
        //4 : 176번 *****************
        //5 : 173번 *****************
        //6 : 170번 *****************
        //합계 : 1000번

        System.out.println("주사위 " + TRY_CNT + "번 굴리기");
        for (int i = 0; i < dice_str.length; i++) {
            System.out.print(i+1 + " : " + dice_str[i] + "번 ");
            for(int j = 0; j < dice_str[i]/10; j++) { //dice_str[i] 의 값 /10 만큼 *을 출력하게끔 함
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[] str = {85, 92, 78, 64, 99, 71, 88};

        System.out.print("점수 : ");
        print_str(str);
        System.out.printf("합계 %d\n", sum_str(str));
        System.out.printf("평균 : %.2f\n", avg_str(str));
        System.out.printf("최고점 : %d (%d번)\n", str[max_str(str)], max_str(str));
        System.out.printf("최저점 : %d (%d번)\n", str[min_str(str)], min_str(str));
        System.out.printf("평균 이상 : %d명\n", cnt_avg(str));

        int[] dice_str = new int[6];
        dice(dice_str);
        print_dice(dice_str);

        System.out.println("합계 : " + sum_str(dice_str) + "번");
    }
}
