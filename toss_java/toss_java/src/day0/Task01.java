package day0;

import java.util.Scanner;
import java.util.Random;

public class Task01 {
    public static void main(String[] args) {

        System.out.println("숫자를 맞춰보세요.");

        Random rand = new Random();
        int answer = rand.nextInt(100) + 1; //1부터 100까지의 난수 , +1를 해 0~99까지인 수를 1 ~ 100까지로 바꿈

        int cnt = 0; //cnt를 입력할때마다 ++하게끔 해놔서 0으로 시작해도됨
        Scanner sc = new Scanner(System.in); //반복문 안에서 만들면 객체가 계속 생성되니 1번만 생성

        while(true) {
            System.out.println("입력 > ");
            cnt++;

            int guess = sc.nextInt(); //이게 입력을 받는 코드임 sc.nextInt();

            if(guess == answer) {
                System.out.println("정답입니다!" + cnt + "번만에 맞췄어요!");
                break;
            }
            else if(guess > answer) {
                System.out.println("DOWN! 더 작은 수에요!");
            }
            else {
                System.out.println("UP! 더 큰 수에요!");
            }
        }
    }
}