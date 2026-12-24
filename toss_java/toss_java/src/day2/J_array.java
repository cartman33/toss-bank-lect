package day2;

// * 배열
// 같은 타입의 여러 변수를 하나의 묶음으로 다루는 것
// 변수와 달리 배열은 각 저장공간이 연속적으로 배치되어 있다.

// - 주소 간격 = 요소 타입의 크기 (int는 4byte라서 4씩 차이난다)
// int[] scores = new int[3];
// &1 -> &5 -> &9

// * 배열의 생성
// 타입[] 변수이름 = new 타입[길이]
// 배열의 첫 번째 주소를 알면 나머지 주소를 알 수 있다.

public class J_array {


    public static void exam1() {

        int[] score = new int[3]; //배열의 크기가 정해지지 않은 경우는 new를 반드시 써야 힙 영역에 자리를 잡음 = 객체 생성

        score[0] = 10;
        score[1] = 20;
        score[2] = 30;

        System.out.println(score); //score의 주소 출력

        for (int i = 0; i < 3; i++) {
            System.out.println(score[i]);
        }
    }

    public static void exam2() {
        int[] scores = {10, 20, 30}; //크기가 정해질때는 new 사용 X
        System.out.println("length = " + scores.length); //배열의 크기를 알 수 있음

        for (int i = 0; i < scores.length; i++) {
            System.out.println(scores[i]); //배열은 인덱스로 접근
        }
    }

    public static void exam3() {

        int[] scores = new int[3]; //[4]로 하면 되지않나? =? 밑에서 length로 받고 있기 때문에 인덱스 오류 발생함

        for (int i = 1; i <= scores.length; i++) {
            scores[i - 1] = 10 * i; //인덱스를 벗어나기 때문에 i-1
        }

        for (int score : scores) { //인덱스 전체 출력시에 사용하는 반복문
            System.out.println(score);
        }
    }

    public static void exam4() {

        char[] chars = {'a', 'b', 'c', 'd'};

        int len = chars.length;

        for (int i = 0; i < len; i++) {
            System.out.println(chars[i]);
        }
    }

    public static void exam5() {
        char[] chars = {'a', 'b', 'c', 'd'};

        for (char ch : chars) { //인덱스 필요없고 출력만 한다고 할때
            System.out.println(ch);
        }
    }

    public static void exam6() {
        String[] words = {"apple", "banana", "carrot", "drug"};

        for (String word : words) {
            System.out.println(word);
        }
    }

    //Call by value , Call by Reference
    public static void exam7() {

        int[] scores = {10, 20, 30}; // 스택 메모리에 쌓임 , 참조형 - 주소를 들고 있음
        int num = 20; //스택 메모리에 쌓임, 기본형 - 값이 들어있음

        for (int i = 0; i < scores.length - 1; i++) { // -1하는 이유는 인덱스가 0부터 시작이기 때문에
            System.out.println(scores[i]);
        }

        System.out.println("=========================================");
        exam7_sub(scores, num); //함수에 값,주소 전달
        //exam7_sub(scores[1], num); 이라고 하면 scores가 call by value 형태가 되므로 밑에 sub함수도 변경되어야함 [] 빼서 받기
        for (int i = 0; i < scores.length - 1; i++) {
            System.out.println(scores[i]);
        }
        System.out.println("==========================================");
        System.out.println(num);
    }

    // Call by Value : int num => 기본형 90
    // Call by Reference : int[] => new => 참조형(주소를 담고 있다)
    public static void exam7_sub(int[] scores, int num) { //배열도 인자로 받을 수 있음, 인자는 스택 영역에, 인자 = 인수
        // 매개변수는 함수에서 받을때 사용 = 괄호 안에 scores, num

        scores[1] = 90;
        num = 90;

    }

    // 스왑(swap) : 두 저장공간의 값을 서로 바꾸기
    // a = b; b = a; 처럼 바로 바꾸면 a의 원래 값이 사라진다.
    // -> 임시 변수(temp)에 잠깐 맡겨 두고 바꾼다.
    public static void exam8() {

        int a = 10;
        int b = 20;

        System.out.println(a);
        System.out.println(b);

        System.out.println("==================");

        int temp = a;
        a = b;
        b = temp;
        System.out.println(a);
        System.out.println(b);

        System.out.println("==================");
        //0,4 인덱스 바꾸기
        int[] nums = {10, 20, 30, 40, 50};

        System.out.println(nums[0]);
        System.out.println(nums[4]);

        int c = nums[0];
        int d = nums[4];
        temp = nums[0];
        nums[0] = nums[4];
        nums[4] = temp;

        System.out.println(nums[0]);
        System.out.println(nums[4]);


        System.out.println("==================");

        //스왑으로 배열 뒤집기, 양 끝에서부터 가운데까지 짝지어 버린다.
        //
        int[] arr = {1, 2, 3, 4, 5};

        // 스왑으로 배열 뒤집기 : 양 끝에서부터 가운데까지 짝지어 바꾼다(swap)
        // [0] <-> [4], [1] <-> [3],..[2] 가운데라 그대로
        for (int i = 0; i < arr.length / 2; i++) { //한번에 양쪽이 해결되므로 /2 절반만 돌릴 것

            int temp2 = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp2;
        }

        //출력
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }


    public static void main(String[] args) {
        exam7();
    }
}
