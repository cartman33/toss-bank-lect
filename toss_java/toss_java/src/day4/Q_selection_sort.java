package day4;

public class Q_selection_sort {

    //원본 출력
    public static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    //복사본 출력
    public static int[] copyArray(int[] arr) {
        int[] copied = new int[arr.length]; //새로운 배열 생성 및 채워넣기

        for (int i = 0; i < arr.length; i++) {
            copied[i] = arr[i];
        }
        return copied;
    }

    //선택 정렬
    // i 번째 자리에 들어갈 값 = i ~ 끝 중 가장 작은 값 -> 찾아서 i번째와 스왑
    public static void selectionSort(int[] arr) {
        // 5, 3, 8, 1, 9, 2
        // i : 5
        // j : 3, 8, 1, 9, 2 => 최소값 : 1
        // 1, 3, 8, 5, 9, 2
        // i : 3
        // j : 8, 5, 9, 2 => 최소값 : 2
        // 1, 2, 8, 5, 9, 3
        for (int i = 0; i < arr.length; i++) {
            int compareIdx = i;
            for (int j = i + 1; j < arr.length; j++) { //시작점이 i 다음 인덱스부터
                if (arr[j] < arr[compareIdx]) {
                    compareIdx = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[compareIdx];
            arr[compareIdx] = temp;

            System.out.print((i+1 + "회전 : "));
            printArray(arr);
        }
    }

    public static void run(int[] origin) {
        System.out.println("[원본]");
        printArray(origin);

        int[] copied = copyArray(origin);
        selectionSort(copied);
    }

    public static void main(String[] args) {

        //원본
        run(new int[]{5, 3, 8, 1, 9, 2});
        run(new int[]{1, 2, 3, 5, 8, 9});
        run(new int[]{9, 8, 5, 3, 2, 1});
    }
}
