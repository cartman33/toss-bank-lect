package day0;

// * 연산자
// - 산술 연산자 : +, -, *, /, %
// - 단항 연산자 : ++, --
// - 비교 연산자 : <, >, <=, >=, ==, !=
// - 대입 연산자 : =
// - 기타 : ? :(삼항 연산자), 복합대입연산자

public class E_operator {

    public static void exam1() {
        int a = 1;
        int b = 2;

        System.out.printf("%d + %d = %d\n", a, b, a + b);
        System.out.printf("%d - %d = %d\n", a, b, a - b);
        System.out.printf("%d * %d = %d\n", a, b, a * b);
        System.out.printf("%d / %d = %d\n", a, b, a / b);
        //% 연산자를 출력하기 위해 %%를 사용해야한다.
        // 단일 %는 포맷 지정자로 인식이 안되기 때문
        System.out.printf("%d %% %d = %f\n", a, b, (float) a % b);
    }

    public static void exam2() {
        int i = 1;
        System.out.println("증감 연산자"); //감소도 동일
        System.out.println("전위형 : " + ++i);
        System.out.println(i);
        System.out.println("후위형 : " + i++);
        System.out.println(i);
    }

    public static void exam3() {
        // 비교연산자
        System.out.printf("10 == 10.0f \t %b\n", 10 == 10.0f); //\t은 탭키와 같은 스페이스바 4칸
        System.out.printf("'0' == 0 \t %b\n", '0' == 0);
        System.out.printf("'A' == 65 \t %b\n", 'A' == 65);
        System.out.printf("'A' > 'B' \t %b\n", 'A' > 'B');
        System.out.printf("'A' + 1 != 'B' \t %b\n", 'A' + 1 != 'B');
    }

    public static void exam4() {
        String str1 = new String("Hello");
        String str2 = new String("Hello");
        System.out.println(str1 == str2); //서로 다른 객체 str1, str2 = 서로 다른 주소

        String str3 = "Hello";
        String str4 = "Hello";
        System.out.println(str3 == str4); //str3, str4 둘다 같은 객체임 = 서로 같은 주소

        System.out.println(str1.equals(str2)); //이게 진짜 값 비교 equals 사용
    }

    // 논리 연산자
    // && : 그리고(AND) - 모두 true일 때, true
    // || : 또는(OR) - 둘 중 하나만 true여도 true
    // ! : 논리 부정 연산 - x가 true 일 때, !x는 false
    public static void exam5() {

        boolean a = true;
        boolean b = false;
        boolean c = true;

        System.out.println("a && b : " + (a && b));
        System.out.println("c && a : " + (c && a));
        System.out.println("a || b : " + (a || b));
        System.out.println("!a : " + !a);

    }

    public static void main(String[] args) {
        exam5();
    }
}
