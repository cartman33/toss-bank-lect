package day2;

import java.util.Random;

public class J_array_2 {

    public static void exam1() {
        int[][] scores = new int[3][2]; //3행 2열

        scores[0][0] = 10;
        scores[0][1] = 20;
        scores[1][0] = 30;
        scores[1][1] = 40;
        scores[2][0] = 50;
        scores[2][1] = 60;

        System.out.println(scores.length); //3행
        System.out.println(scores[0].length); //2열 , 행과 열 크기 출력

        //출력
        for (int i = 0; i < scores.length; i++) {
            for (int j = 0; j < scores[i].length; j++) {
                System.out.println(scores[i][j]);
            }
        }
    }

    public static void exam2() {
        int[][] scores = {{1, 2}, {3, 4}};

        for (int i = 0; i < scores.length; i++) {
            for (int j = 0; j < scores[i].length; j++) { //{1,2}가 0번째 인덱스이므로 score[i].length
                System.out.println(scores[i][j]);
            }
        }
    }

    //3 ~ n차원 배열
    public static void exam3() {
        int[][][] scores = new int[2][2][2];
        int[][][] scores2 = new int[2][2][];
    }

    // 가변 배열
    // 2차원 이상의 다차원 배열을 생성할때 전체 배열 차수 중 마지막 차수의 길이를 지정X
    // 추후에 각기 다른 길이의 배열을 생성함으로 고정된 형태 X, 유동적인 가변 배열 구성
    public static void exam4() {

        int[][] scores = new int[2][];

        scores[0] = new int[]{1, 2}; //행별로 다르게 줄 수 있음
        scores[1] = new int[3];

        scores[1][0] = 3;
        scores[1][1] = 4;
        scores[1][2] = 5;

        for (int i = 0; i < scores.length; i++) {
            for (int j = 0; j < scores[i].length; j++) { //0,1번째 길이가 다름
                System.out.println(scores[i][j]);
            }
        }
    }

    //5 * 5판을 만들고 '0'으로 채워주세요
    public static char[][] makeBoard() {

        char[][] board = new char[5][5];

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                board[i][j] = '0';
            }
        }

        return board;
    }

    //판 출력
    public static void printBoard(char[][] board) { //char[][]board 5x5 배열을 받는 매개변수
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void exam6() {
        char[][] board = makeBoard();
        printBoard(makeBoard());
    }

    // 2행 가로줄만 X로 출력되게끔
    public static void exam7() {

        char[][] board = makeBoard();

        for (int j = 0; j < board.length; j++) {
            board[1][j] = 'X';
        }

        printBoard(board);
    }

    public static void exam8() {

        char[][] board = makeBoard();

        for (int j = 0; j < board.length; j++) {
            board[j][1] = 'X';
        }
        printBoard(board);
    }

    //대각선 좌상, 우하 , X자 표시
    public static void exam9() {
        char[][] board = makeBoard();

        for (int j = 0; j < board.length; j++) {
            board[j][j] = 'X';
        }
        printBoard(board);
    }

    //대각선 좌하, 우상
    public static void exam10() {
        char[][] board = makeBoard();

        for (int i = board.length - 1; i >= 0; i--) {
            board[i][board.length - i - 1] = 'X';
        }
        printBoard(board);
    }

    //X자 한번에
    public static void exam11() {
        char[][] board = makeBoard();

        for (int i = 0; i < board.length; i++) {
            board[i][i] = 'X';
            board[i][board.length - i - 1] = 'X';
        }
        printBoard(board);
    }

    //셔플 : 판의 숫자를 랜덤하게 섞기
    //1~25까지 순서대로 채움
    public static void exam12() {

        int num = 1;

        int [][] board = new int[5][5];

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                board[i][j] = num++;
            }
        }

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(board[i][j]);
                System.out.print(" ");
            }
            System.out.println();
        }
    }

    public static void exam13() {

        Random random = new Random();

        int num = 1;

        int sf = 24; //섞는 횟수

        int [][] board = new int[5][5];

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                board[i][j] = num++;
            }
        }

        for (int i = 0; i < sf; i++) {

            int temp = 0; //swap을 위한 변수 생성

            int x1 = random.nextInt(5); //temp에 넣을 행값1
            int y1 = random.nextInt(5); //temp에 넣을 열값1
            int x2 = random.nextInt(5); //교환할 행값2
            int y2 = random.nextInt(5); //교환할 열값2

            //swap 진행
            temp = board[x1][y1];
            board[x1][y1] = board[x2][y2];
            board[x2][y2] = temp;
        }

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.printf("%3d", board[i][j]);
            }
            System.out.println();
        }
    }


    public static void main(String[] args) {
        exam13();
    }
}
