package day4;

public class Q_bubble_sort {

    //출력
    public static void printArray(int[]arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]); //출력
            if (i < arr.length - 1) { //마지막에 , 안나오게끔 -1 만큼 반복
                System.out.print(", ");
            }
        }
        System.out.print("]");
    }

    public static int[] copiedArray(int[] arr) {
        int [] copied = new int[arr.length]; //복사본 새로운 배열 , 원본 배열만큼 생성

        for (int i = 0; i < arr.length; i++) {
            copied[i] = arr[i]; // 복사본에 원본값 넣어주기
        }
        return copied; //복사본 돌려주기
    }

    public static int bubbleSort(int[] arr) {
        int compareCnt = 0; // 비교횟수

        for (int i = 0; i < arr.length - 1; i++) {
            boolean flag = false; // 일찍 끝난다면 조기 종료할 boolean
            for (int j = 0; j < arr.length - i - 1; j++) {
                compareCnt++; // 비교횟수 증가
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    flag = true;
                }
            }
            System.out.print((i+1 + "회전 : ")); //break 앞에 있어야 5회전까지 출력 가능
            printArray(arr);
            System.out.println();
            if (!flag) {
                break; //교환 없으면 종료
            }

        }
        return compareCnt; //비교 횟수 return
    }

    public static void run (int[] arr) {
        //원본 출력
        System.out.print("원본 : ");
        printArray(arr);
        System.out.println();

        int [] copied= copiedArray(arr); //원본 배열을 담은 copied 함수에서 받은 return 값을 copied에 넣어주고

        //회차 출력
        int compareCnt = bubbleSort(copied);

        //비교 횟수 출력
        System.out.println("비교 횟수 : " + compareCnt);

        //정렬 후 원본 출력
        System.out.print("정렬 후 원본 : ");
        printArray(arr);
        System.out.println();
    }

    public static void main(String[] args) {
        int [] arr = {5, 3, 8, 1, 9, 2};
        run(arr);
    }
}
