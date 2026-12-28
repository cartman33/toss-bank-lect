package day3;

// * String 클래스의 특징
// - 불변성(Immutable)
// String 객체가 생성되면 그 객체의 문자열 값은 변경할 수 없다.
// 문자열을 수정하려면 새로운 String객체를 생성해야한다.
// - 메모리 효율성
// 같은 값을 가진 String 값은 같은 메모리에서 공유된다.

import java.util.Locale;

public class L_String {

    // 1. charAt(int index)
    // 문자열에서 특정 위치에 있는 문자(char)를 반환한다.
    public static void exam1() {
        String str = "hello";

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            System.out.println(c);
        }
    }

    // 2. substring(int beginIndex, int endIndex)
    // 문자열의 특정 부분을 추출하여 반환한다.
    public static void exam2() {
        String str = "algorithm";

        // beginIndex포함, endIndex 포함하지 않음 -> 0 ~ 4
        String sub = str.substring(0, 5);

        System.out.println(sub);
    }

    // 3. split(String regex)
    // 주어진 정규 표현식을 기준으로 문자열을 분리하여 배열로 반환한다.
    public static void exam3() {
        String packet = "one#two#three#four"; //사이 사이에 # 무조건 넣어야됨

        String[] split = packet.split("#"); //#을 기준으로 잘라라

        for (String s : split) {
            System.out.println(s);
        }
    }

    // 4. toCharArray()
    // 문자열을 문자 배열로 반환한다.
    public static void exam4() {
        String str = "hello";
        char[] charArray = str.toCharArray(); //ctrl + alt + v 하면 앞에 char[] charArray 자동 생성

        for(char c : charArray) {
            System.out.println(c);
        }
    }

    // 5. equals(String targetStr)
    // 두 문자열의 값을 비교하여 같으면 true, 다르면 false를 반환한다.
    public static void exam5() {
        String str1 = "hello1";
        String str2 = "hello2";

        System.out.println(str1.equals(str2));
    }

    // 6. contains(CharSequence s)
    // 문자열이 특정 문자열을 포함하고 있는지 확인한다.
    public static void exam6() {
        String str = "hello";
        System.out.println(str.contains("ell")); //ex) 게시글에 비속어 포함되어있는지 확인할때 사용
    }

    // 7. replace(char oldChar, char newChar)
    // 문자열 내의 특정 문자 또는 문자열을 다른 문자 또는 문자열로 대체한다.
    public static void exam7() {
        String str = "hello";
        String newstr = str.replace('l','L');

        System.out.println(newstr);
    }

    // 8. indexOf(String str) 및 lastIndexOf(String str)
    // 특정 문자열이 처음 또는 마지막으로 나타나는 위치를 반환한다.
    public static void exam8() {
        String str = "hello";

        int index = str.indexOf('l');
        int lastIndex = str.lastIndexOf('l');

        System.out.println(index);
        System.out.println(lastIndex);
    }

    // 9. StringBuilder 및 StringBuffer
    // StringBuilder와 StringBuffer는 가변(mutable) 문자열을 다루기 위한 클래스이다.
    // StringBuilder는 성능이 우수하며, StringBuffer는 스레드 안전(thread-safe)한 버전이다.
    //String 보단 StringBuilder를 사용함 = 가변 배열
    public static void exam9() {
        StringBuilder sb = new StringBuilder(); //Buffer는 Builder랑 동일한 문장으로 사용
        sb.append("hello");
        sb.append(" world");
        String result = sb.toString(); //result에 hello world를 집어넣음
        System.out.println(result);

        StringBuffer sf = new StringBuffer();
        sf.append("hello");
        sf.append(" world");
        sf.append(" ang");
        result = sf.toString(); //append로 합치고 toString은 String으로 가져온다는 의미
        System.out.println(result);
    }

    // 10. reverse()
    // 문자열을 뒤집는다.
    // String자체에는 reverse()없지만, StringBuilder를 통해서 문자열을 뒤집을 수 있다.
    public static void exam10() {
        String str = "hello";
        StringBuilder sb = new StringBuilder(str); //str을 StringBuilder로 넣기
        String result = sb.reverse().toString();
        System.out.println(result);
    }

    public static void exam11() {
        String str1 = "aello";
        String str2 = "borld";

        int resultIdx = str1.compareTo(str2); //a가 b보다 먼저이므로 -1 , 같으면 0 , 크면 1

        System.out.println(resultIdx);
    }

    // 12. toLowerCase(), toUpperCase()
    // 문자열을 소문자 또는 대문자로 변환한다.
    public static void exam12() {
        String str = "Hello";

        String lower = str.toUpperCase();
        String upper = str.toLowerCase();
        System.out.println(lower + " " + upper );
    }

    public static void main(String[] args) {
        exam12();
    }
}
