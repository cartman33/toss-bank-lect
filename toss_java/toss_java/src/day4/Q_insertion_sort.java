package day4;

public class Q_insertion_sort {

    public static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.print("]");
    }

    public static int[] copyArray(int[] arr) {
        int[] copied = new int[arr.length]; //새로운 배열 생성 및 채워넣기

        for (int i = 0; i < arr.length; i++) {
            copied[i] = arr[i];
        }
        return copied;
    }

    public static int[] insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i]; //0번째 말고 1번째 key로 대입
            int j = i - 1; //i -1 번
            while (j >= 0) { //i - 1만큼
                if (arr[j] > key) { //i-1 인덱스의 값이 key보다 크면
                    arr[j + 1] = arr[j]; //
                    j--;
                } else {
                    break;
                }
            }
            arr[j + 1] = key; //key 넣기
        }
        return arr;
    }

    public static void run(int[] origin) {
        System.out.println("[원본]");
        printArray(origin);

        System.out.println();

        int[] copied = copyArray(origin);
        insertionSort(copied);
        System.out.println("[복사본 결과]");
        printArray(copied);
    }

    public static void main(String[] args) {
        run(new int[]{5, 3, 8, 1, 9, 2});
    }
}
