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

    public static int insertionSort(int[] arr) {

        int compareCnt = 0; //

        for (int i = 1; i < arr.length; i++) {
            int key = arr[i]; //0번째 말고 1번째 key로 대입
            int j = i - 1; //i -1 번
            while (j >= 0) {//i - 1만큼   

                compareCnt++;

                if (arr[j] > key) { //i-1 인덱스의 값이 key보다 크면
                    arr[j + 1] = arr[j]; //뒤로 한칸 밀기
                    j--;
                } else {
                    break;
                }

            }
            arr[j + 1] = key; //key 넣기
            System.out.print((i + "회전 : "));
            printArray(arr);
            System.out.println();
        }
        return compareCnt;
    }

    public static void run(int[] origin) {
        int compareCnt = insertionSort(origin); //회전 받기

        System.out.println("[원본]");
        printArray(origin);

        System.out.println();

        int[] copied = copyArray(origin);
        insertionSort(copied);
        System.out.println("[복사본 결과]");
        printArray(copied);
        System.out.println();
        System.out.println("비교 횟수 : " + compareCnt);
    }

    public static void main(String[] args) {
        run(new int[]{5, 3, 8, 1, 9, 2});
    }
}
