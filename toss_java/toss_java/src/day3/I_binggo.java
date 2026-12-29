package day3;

import java.util.Random;
import java.util.Scanner;

public class I_binggo {

    // [요구사항]
    // 5x5판에 1~25를 중복 없이 랜덤으로 채운다
    //번호를 입력하면 판에서 지운다
    //가로, 세로, 대각선 빙고를 세고 3줄이 되면 승리

    static int trycount = 0;

    /*
    public static void make_binggo() { //step1 : 1부터 25까지 나열된 5x5 배열 생성
        int [][] binggo =  new int [5][5];
        int num = 1;
        for(int i = 0; i < 5; i++) {
            for(int j = 0; j < 5; j++) {
                binggo[i][j] = num++;
            }
        }
    }
    */

    public static int[][] mix_binggo() { //step2 : 1~25까지 난수가 무작위로 중복없이 대입된 빙고판 생성
        Random random = new Random();

        int num = 1;

        int sf = 24; //섞는 횟수

        int[][] binggo = new int[5][5];

        for (int i = 0; i < binggo.length; i++) {
            for (int j = 0; j < binggo.length; j++) {
                binggo[i][j] = num++;
            }
        }

        //섞는 횟수 만큼 섞어주기
        for (int i = 0; i < sf; i++) {
            int temp = 0;

            //배열 인덱스 0~4 사이에 난수 즉 난수 배열 인덱스 부여
            int x1 = random.nextInt(5);
            int y1 = random.nextInt(5);
            int x2 = random.nextInt(5);
            int y2 = random.nextInt(5);

            //swap으로 무작위 값 변경
            temp = binggo[x1][y1];
            binggo[x1][y1] = binggo[x2][y2];
            binggo[x2][y2] = temp;
        }
        return binggo;
    }

    public static int input_binggo() { //step 3: 번호를 입력 받기
        Scanner sc = new Scanner(System.in);
        System.out.println("번호를 입력하세요");
        trycount++; //시도 횟수 증가
        return sc.nextInt();
    }

    public static void delete_binggo(int[][] binggo, int num) {
        for (int i = 0; i < binggo.length; i++) {
            for (int j = 0; j < binggo.length; j++) {
                if (binggo[i][j] == num) {
                    binggo[i][j] = 0;
                    return; //함수 끝낼땐 return
                }
            }
        }
        System.out.println("이미 지운거나 없는 번호입니다.");
    }

    public static int count_binggo(int[][] binggo) {

        int cnt = 0;

        //가로줄 확인
        for (int i = 0; i < binggo.length; i++) {
            int temp = 0;
            for (int j = 0; j < binggo.length; j++) {
                if (binggo[i][j] == 0) { //0이 아니라면 break;
                    temp++;
                }
            }
            if (temp == 5) {
                cnt++;
            }
        }

        //세로줄 확인
        for (int i = 0; i < binggo.length; i++) {
            int temp = 0;
            for (int j = 0; j < binggo.length; j++) {
                if (binggo[j][i] == 0) { //0이 아니라면 break;
                    temp++;
                }
            }
            if (temp == 5) {
                cnt++;
            }
        }

        //아래 대각 확인
        int temp = 0;
        for (int i = 0; i < binggo.length; i++) {
            if(binggo[i][i] == 0){
                temp++;
            }
            if(temp == 5){
                cnt++;
            }
        }

        //위 대각 확인
        int temp2 = 0;
        for (int j = binggo.length - 1; j >= 0; j--) {

            if (binggo[j][binggo.length - j - 1] == 0) {
                temp2++;
            }
            if (temp2 == 5) {
                cnt++;
            }
        }
        return cnt;
    }

    public static void print_binggo(int[][] binggo) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (binggo[i][j] == 0) { //빙고가 0이면 X로 변경해서 출력
                    System.out.printf("%3s", 'X');
                    continue;
                }
                System.out.printf("%3d", binggo[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int correct = 0;

        int[][] binggo = mix_binggo(); //빙고는 한번만

        while (correct < 3) { //3보다 더 커지면 종료
            print_binggo(binggo); //빙고 판 출력
            int num = input_binggo();
            delete_binggo(binggo, num);
            correct = count_binggo(binggo);
            System.out.printf("현재 빙고 : %d줄\n", correct);
        }
        print_binggo(binggo); //끝나면 빙고 한번 더 출력
        System.out.printf("빙고 3줄 완성 %d 번만에 성공했습니다\n", trycount);
    }
}
