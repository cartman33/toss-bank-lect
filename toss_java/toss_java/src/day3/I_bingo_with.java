package day3;

import java.util.Random;
import java.util.Scanner;

public class I_bingo_with {
    // [요구사항]
    // 5x5판에 1~25를 중복 없이 랜덤으로 채운다
    //번호를 입력하면 판에서 지운다
    //가로, 세로, 대각선 빙고를 세고 3줄이 되면 승리

    static final int SIZE = 5; //빙고판 사이즈
    static final int GOAL = 3; //빙고수

    public static void fillBoard(int[][] board) {
        int num = 1;

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = num;
                num++;
            }
        }
    }

    public static void shuffleBoard(int[][] board) {
        Random rand = new Random();

        for (int i = 0; i < 100; i++) { //100번 섞음
            int r1 = rand.nextInt(SIZE); //SIZE의 인덱스 사이에서 Swap
            int r2 = rand.nextInt(SIZE);
            int c1 = rand.nextInt(SIZE);
            int c2 = rand.nextInt(SIZE);

            int temp = board[r1][c1];
            board[r1][c1] = board[r2][c2];
            board[r2][c2] = temp;
        }
    }

    public static void printBoard(int[][] board) {
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] == 0) {
                    System.out.print("    X");
                }
                else {
                    System.out.printf("%4d" , board[i][j]); //X아니면 원래 숫자 출력하게끔 함
                }
            }
            System.out.println();
        }
    }

    public static int countBingo(int[][] board) {

        int count = 0; // 빙고를 셀 변수

        int temp = 0; //0을 셀 변수

        //가로
        for (int i = 0; i < SIZE; i++) {
            temp = 0;
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] == 0) {
                    temp++;
                }
            }
            if (temp == SIZE) {
                count++;
            }
        }
        //세로
        for (int i = 0; i < SIZE; i++) {
            temp = 0;
            for (int j = 0; j < SIZE; j++) {
                if (board[j][i] == 0) {
                    temp++;
                }
            }
            if (temp == SIZE) {
                count++;
            }
        }
        //하향 대각
        for (int i = 0; i < SIZE; i++) {
            temp = 0;
            if(board[i][i] == 0){
                temp++;
            }
            if (temp == SIZE) {
                count++;
            }
        }
        //상향 대각
        for (int i = 0; i < SIZE; i++) {
            temp = 0;
            if(board[SIZE - i -1][i] == 0){
                temp++;
            }
            if (temp == SIZE) {
                count++;
            }
        }

        return count;
    }

    public static int getNumber() {
        Scanner sc = new Scanner(System.in);
        System.out.println("번호를 입력하세요");
        return  sc.nextInt();
    }

    public static boolean markNumber(int[][] board,int number) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] == number) {
                    board[i][j] = 0;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int count = 0;
        //판생성
        int[][] board = new int[SIZE][SIZE];

        //fillBoard 함수에서 1~25까지 중복 없이 값을 셋팅
        fillBoard(board);
        //1~25 사이의 값을 무작위로 swap해서 shuffle
        shuffleBoard(board);

        while (true) {

            printBoard(board);
            int bingo = countBingo(board);
            System.out.println("현재 빙고 : " + bingo + "줄");

            if (countBingo(board) >= GOAL) {
                //빙고 N줄 완성 !  N번만에 성공했습니다.
                System.out.printf("빙고 %d 줄 완성! %d 번만에 성공했습니다", countBingo(board), count);
                return;
            }

            int num = getNumber();
            if (markNumber(board, num)) {
                count++;
            }
            else {
                System.out.println("이미 지웠거나 없는 번호입니다");
            }
            System.out.println();
        }
    }
}
