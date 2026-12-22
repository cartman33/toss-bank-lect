package day0;

// * JVM의 주요 메모리 영역
// - 메서드 영역 : 클래스 정보, static 변수 (클래스가 로딩될 때 생성)
// - 스택 영역 : 지역변수, 매개변수 (함수가 호출될 때 생성, 함수가 끝나면 제거)
// - 힙 영역 : 객체, 배열 (new 등으로 생성, 더 이상 참조되지 않으면 GC가 정리)

// * 변수 : 값을 저장할 수 있는 메모리상의 공간
// age 공간 20값 -> 주소
// 변수 타입 : 변수에 저장될 값이 어떤 타입인지를 저장하는 것.
// 변수 이름 : 변수에 붙인 이름
// 변수 초기화 : 변수를 사용하기 전에 처음으로 값을 저장하는 것.

// * 변수의 명명 규칙
// 1. 대소문자가 구분되며 길이에 제한이 없다.
// 2. 예약어를 사용해서는 안된다 ex)static, main, int,...
// 3. 숫자로 시작하면 안된다.
// 4. 특수문 '_'와 '$'만을 허용한다.

// * 변수의 타입
// 기본형과 참조형
// 자료형은 크게 '기본형'과 '참조형' 두 가지로 나눌 수 있는데
// 기본형 변수는 실제 값(data)을 저장하는 반면
// 참조형 변수는 어떤 값이 저장되어 있는 주소를 값으로 갖는다.
// - 기본형 : 논리형(boolean), 문자형(char), 정수형(byte, short, int, long), 실수형(float, double)
// - 참조형 : 객체의 주소를 저장한다. 기본형을 제외한 나머지 타입(String, new,...)

// * 기본형
// - 논리형 : boolean
// true 와 false 중 하나를 값으로 갖으며, 조건식과 논리적 계산에 사용된다.
// 크기 : 1byte
// 범위 : -
// - 문자형 : char
// 크기 : 2byte
// 범위 : 0 ~65,535
// - 정수형 : byte, short, int, long
// 정수를 저장하는데 사용된다.
// byte는 이진데이터를 다룰 때, short은 C언어와의 화환을 위해 추가되었다.
// 크기 : byte(1byte - 8bit), short(2byte), int(4byte), long(8byte)
// 범위 : byte(-128 ~ 127), short(-32,768 ~ 32,767), int(약 20억), long()
// - 실수형 : float, double
// 실수를 저장하는데 사용된다.
// 크기 : float(4byte), double(8byte)

// * 상수(Constant) : 변수와 마찬가지로 '값을 저장할 수 있는 공간'이지만,
// 변수와 달리 한번 값을 저장하면 다른 값으로 변경할 수 없다.
// 변수 타입 앞에 'final'을 붙여주면 된다.

// * 비트(bit)와 바이트(byte)
// 한 자리의 2진수를 '비트'라고 하며, 1비트는 컴퓨터가 값을 저장할 수 있는 최소단위다.
// 1비트 8개를 묶어서 '바이트'라는 단위로 정해서 데이터 기본 단위로 사용한다.

// * 워드(word)
// CPU가 한 번에 처리할 수 있는 데이터의 크기를 의미한다.
// 32비트 CPU에서 1워드는 4바이트, 64 CPU에서는 8바이트이다.


public class B_veriable_method {

    // * 함수 : 프로그래밍에서 특정 작업을 수행하기 위해 작성된 코드의 묶음
    /*
        1. 함수 선언 : 함수의 이름과 특성을 정의하는 부분
        2. 매개 변수(파라미터) : 매개변수는 함수가 작업을 수행하는 데 필요한 입력값을 전달받는 부분
        3. 반환 타입 : 함수가 어떤 값을 반환할지를 정의하는 부분
     */

    public static void exam() {
        System.out.println("exam");
        byte mybyte = 127;
        System.out.println("mybyte: " + mybyte);

        short myshort = 32767;
        System.out.println("myshort: " + myshort);

        int age = 20;
        System.out.println("age: " + age);

        int num1 = 100;
        System.out.println("num1: " + num1);
        num1 = 200;
        System.out.println("num1: " + num1);
        num1 = 200 + 300;
        System.out.println("num1: " + num1);

        long num2 = 123456789123456789L;
        System.out.println("num2: " + num2);

        char ch = 'a';
        System.out.println("ch: " + ch);
        ch = 65;
        System.out.println("ch: " + ch);
        boolean bool = true;
        System.out.println("bool: " + bool);
        bool = false;
        System.out.println("bool: " + bool);

        //상수
        final float PI = 3.14f;
        System.out.println("PI: " + PI);
        final double PI2 = 3.14159265358979;
        System.out.println("PI2: " + PI2);

        //문자열
        String str = "hello world";
        System.out.println("str: " + str);
    }
    public static void main(String[] args) {
        //함수 호출
        exam();

    }
}
