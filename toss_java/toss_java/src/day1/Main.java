package day1;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("숫자를 맞춰봐! (1 ~ 100)");

        Random rand = new Random();
        int answer = rand.nextInt(100) + 1;

        Scanner sc = new Scanner(System.in);

        int count = 0;

        while (true) {
            System.out.print("입력 > ");
            int guess = sc.nextInt();
            if (guess == answer) {
                System.out.println("정답입니다!" + count + "번 만에 맞췄어요!");
                break;
            } else if (guess > answer) {
                System.out.println("DOWN! 더 작은 수 입니다.");
                count++;
            } else {
                System.out.println("UP! 더 큰 수입니다.");
                count++;
            }
        }
    }
}