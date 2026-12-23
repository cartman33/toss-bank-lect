package day1;

import java.util.Random;
import java.util.Scanner;

//1~100 랜덤 정답 정하기
// 입력값 적으면 up, 높으면 down

public class I_updown_game_v1 {
    public static void main(String[] args) {

        Random random = new Random(); //랜덤 객체 생성

        int answer = random.nextInt(100) + 1; //정답은 0~99 랜덤에서 +1을 해야 1~ 100 사이의 난수가 됨 ,
        int count = 0;

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("정답 입력 =>");

            //숫자가 아닌 입력 막기
            if (!sc.hasNextInt()) {
                System.out.println("숫자만 입력해라잉");
                //잘못된 입력이 버퍼에 그대로 남기 때문에 next()로 꺼내서 버린다
                sc.next();
                continue;
            }
            int guess = sc.nextInt();

            //범위 확인

            if (guess < 1 || guess > 100) {
                System.out.println("1~100 사이로 입력해라잉");
                continue;
            }
            count++;

            //정답을 맞췄을때
            if (guess == answer) {
                System.out.println("정답이야 " + count + "번만에 맞춤 ㅊㅊ");
                return;
            }

            //더 큰 숫자일때
            else if (guess < answer) {
                System.out.println("UP 더 큰 숫자야");
                count++;
            }

            //더 작은 숫자일때
            else if (guess > answer) {
                System.out.println("DOWN 더 작은 숫자야");
                count++;
            }
        }
    }
}
