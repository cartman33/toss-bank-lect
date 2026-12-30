package day4;

import java.util.Scanner;

public class Q_binary_search {

    static int lineCompareCnt = 0; //선형 비교 횟수
    static int binaryCompareCnt = 0; //이진 비교 횟수

    //main에서 받은 배열과 target을 받고, 각각의 선형, 이진 탐색 로직에 보냄, 각각에선 i 인덱스를 받음
    public static void search(int[] arr, int target) {
        System.out.printf("[%d 찾기]\n", target);

        int linearSearchIdx = linearSearch(arr, target);
        int binarySearchIdx = binarySearch(arr, target);

        System.out.printf("선형 탐색 : 인덱스 : %d, %d번 비교\n", linearSearchIdx, lineCompareCnt);
        System.out.printf("이진 탐색 : 인덱스 : %d, %d번 비교\n", binarySearchIdx, binaryCompareCnt);
    }

    public static void round_print(int low, int mid, int high, int[] arr) {
        System.out.println("    low : " + low + " mid : " + mid + " high : " + high + " -> " + arr[mid]);
    }

    //선형 탐색, search에서 받은 배열과 target 받기
    public static int linearSearch(int[] arr, int target) {
        lineCompareCnt = 0; // 비교횟수

        for (int i = 0; i < arr.length; i++) {
            lineCompareCnt++;
            if (arr[i] == target) {
                return i; //인덱스를 돌려줌
            }
        }
        return -1; //값이 없으면 -1을 돌려줌
    }

    //이진 탐색, search에서 받은 배열과 target 받기
    public static int binarySearch(int[] arr, int target) {

        binaryCompareCnt = 0; //비교 횟수

        int low = 0; //첫 번째 인덱스
        int high = arr.length - 1; //마지막 인덱스

        while (low <= high) {// low가 high보다 작을때까지 반복
            int mid = (low + high) / 2; //중간 인덱스 mid
            round_print(low, mid, high, arr); //반복문이 돌면서 low, mid, high, 배열인덱스 값 전달 = 회차 출력
            binaryCompareCnt++; //비교 횟수 증가
            if (arr[mid] == target) {//찾는 값과 중간값이[중간값 인덱스] 가 같다면
                return mid;
            } else if (arr[mid] < target) { //찾는 값보다 작다면 첫 번째 인덱스를 늘리기
                low = mid + 1;
            } else { //찾는 값이 high보다 작다면 마지막 인덱스를 줄이기
                high = mid - 1;
            }
        }
        return -1; //값이 없으면 -1을 돌려줌
    }

    public static void binaryupdowngame() { //binary와 동일하게 진행
        Scanner sc = new Scanner(System.in);

        int low = 0;
        int high = 100; //1 ~ 100까지라
        int count = 0; //질문 횟수

        System.out.println("1 ~ 100 중 숫자 하나를 마음속으로 정하세요.");
        while (low <= high) { //binarysearch와 동일하게
            count++;
            int mid = (low + high) / 2;
            System.out.printf("컴퓨터 : %d 인가요? [1]UP [2]DOWN [3]정답\n", mid);
            int n = sc.nextInt();

            if (n == 3) { //정답
                System.out.printf("컴퓨터가 %d 번 만에 맞혔습니다!", count);
                return;
            } else if (n == 2) { //down
                high = mid - 1; //중간보다 1 작은 값으로 설정
            } else if (n == 1) { //up
                low = mid + 1; //중간보다 1 큰 값으로 설정해야 커지고, 작아짐
            }
        }
        System.out.println("답을 잘못 알려주신 것 같아요.");
    }


    public static void main(String[] args) {
        int[] arr = {3, 8, 15, 21, 34, 42, 57, 63, 78, 91};

        search(arr, 63); //search에 배열과 target 전달
        search(arr, 3);
        search(arr, 50);
        binaryupdowngame();
    }
}
