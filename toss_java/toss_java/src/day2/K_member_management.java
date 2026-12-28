package day2;

import java.util.Scanner;

public class K_member_management {

    //memberCnt는 "현재 인원 수"이자 "다음에 회원을 넣을 빈 칸의 위치"라는 두 의미를 함께 가지기 때문에 static 변수로 선언 및 초기화
    //요금제 인원
    static int totalCnt = 0;
    //현재 회원 수
    static int memberCnt = 0;

    //요금제 메뉴 출력, 선택 번호 반환
    public static int printPricePlan() {
        System.out.println("[요금제를 선택하세요]\n" +
                "[1]Lite : 10명 [2]Basic : 20명 [3]Premium : 30명");

        Scanner sc = new Scanner(System.in);
        return sc.nextInt(); // 요금제를 입력 받고 넘김
    }

    //업무 메뉴 출력(현재인원/정원 포함), 선택 번호 반환
    public static int printMenu(int member) { //static 변수를 받을때도 형 꼭 적어주기
        System.out.printf("[수행할 업무를 선택하세요 - 현재 회원수 : %d/%d\n]", memberCnt, totalCnt);
        System.out.println("[1]회원추가 [2]회원조회(메일) [3]회원조회(이름)\n" +
                "[4]회원전체조회 [5]회원정보 수정 [6]회원삭제\n" +
                "[7]프로그램 종료\n");

        Scanner sc = new Scanner(System.in);
        return sc.nextInt(); // 메뉴 입력 받고 넘김
    }


    //회원 추가 (정원·중복 검사 포함)
    public static void addMember(String[][] members) {

        //== 말고 >= 으로 해야 안전함
        if (memberCnt >= totalCnt) {
            System.out.println("회원이 꽉 찼습니다");
            return;
        } else {
            Scanner sc = new Scanner(System.in);
            System.out.println("이름을 입력해주세요");
            String name = sc.nextLine();

            System.out.println("이메일을 입력해주세요");
            String email = sc.nextLine();
            if (checkEmail(members, email)) {
                System.out.println("이미 존재하는 회원입니다");
                return;
            }

            System.out.println("전화번호를 입력해주세요");
            String phone = sc.nextLine();

            //저장
            members[memberCnt][0] = name;
            members[memberCnt][1] = email;
            members[memberCnt][2] = phone;

            memberCnt++;
        }
    }


    //이메일 중복 여부(true/false) 판단
    public static boolean checkEmail(String[][] members, String email) {
        for (int i = 0; i < members.length; i++) { //현재 회원의 길이만큼
            if (email.equals(members[i][1])) { //email과 현재 멤버의 i행 1열 비교
                //email은 오리지날, members는 타겟이라면 왠만하면 오리지날은 null값이 안되는 것으로 두기
                //Null값 유의
                // ex) String str = "Hello";
                // null.equals(str) -> X //null은 equals를 쓸 수 없음
                // "hello".equals(str);
                return true;
            }
        }
        return false;
    }

    //이메일로 조회
    public static void selectEmail(String[][] members) {

        System.out.println("조회할 이메일을 입력해주세요");
        Scanner sc = new Scanner(System.in);
        String email = sc.nextLine();

        for (int i = 0; i < members.length; i++) {
            if (email.equals(members[i][1])) {
                System.out.printf("[이름] %s, [메일] %s, [연락처] %s \n", members[i][0], members[i][1], members[i][2]);
                return;
            }
            else {
                System.out.println("찾으시는 회원이 없습니다.");
            }
        }
    }

    //이름으로 조회
    public static void selectName(String[][] members) {

        Scanner sc = new Scanner(System.in);
        System.out.println("조회할 이름을 입력해주세요");
        String name = sc.nextLine();

        for (int i = 0; i < members.length; i++) {
            if (name.equals(members[i][0])) {
                System.out.printf("[이름] %s, [메일] %s, [연락처] %s \n", members[i][0], members[i][1], members[i][2]);
                return;
            }
        }
        System.out.println("찾으시는 정보가 없습니다.");
    }


    //전체 조회
    public static void selectAll(String[][] members) {
        for (int i = 0; i < memberCnt; i++) {
            System.out.printf("[이름] %s, [메일] %s, [연락처] %s \n", members[i][0], members[i][1], members[i][2]);
        }
    }

    //정보 수정
    public static void updateMember(String[][] members) {

        // 이메일을 입력받는다. -> 수정 : 이름, 이메일, 연락처
        Scanner sc = new Scanner(System.in);
        System.out.println("[수정] 이메일을 입력해주세요.");
        String email = sc.nextLine();
        // 이메일 조회 -> 복습 : checkEmail로 통합시켜보기 -> getEmail -> getInfo 이름 or 이메일
        int idx = -1;
        for ( int i = 0 ; i < members.length; i++ ) {
            if ( email.equals(members[i][1]) ) {
                idx = i;
                break;
            }
        }

        if ( idx == -1 ) {
            System.out.println("찾으시는 회원이 없습니다.");
            return;
        }

        // 해당 정보를 찾았으면 그행의 값을 수정한다. -> 사용자한테 수정할 정보들을 받는다.
        System.out.println("변경할 이름을 입력하세요.");
        String newName = sc.nextLine();
        System.out.println("변경할 이메일을 입력하세요.");
        String newEmail = sc.nextLine();
        System.out.println("변경할 연락처를 입력하세요.");
        String newPhone = sc.nextLine();

        // 수정
        members[idx][0] = newName;
        members[idx][1] = newEmail;
        members[idx][2] = newPhone;

        System.out.println("수정이 완료되었습니다.");
    }

    //삭제 + 당기기
    public static void deleteMember(String[][] members) {
        System.out.println("삭제할 정보의 이메일을 입력해주세요");
        Scanner sc = new Scanner(System.in);
        String deleteEmail = sc.nextLine();

        int idx = -1;

        //해당하는 인덱스의 값들을 null로 초기화한다.
        for (int i = 0; i < members.length; i++) {
            if (deleteEmail.equals(members[i][0])) {
                idx = i;
                break;
            }
        }

        if ( idx == -1 ) {
            System.out.println("찾으시는 회원이 없습니다.");
            return;
        }

        //값 떙기기
        for (int i = idx; i < memberCnt - 1; i++) {
            members[i][0] = members[i+1][0];
            members[i][1] = members[i+1][1];
            members[i][2] = members[i+1][2];
        }

        members[memberCnt - 1][0] = null; // 뒤에 부분
        members[memberCnt - 1][1] = null;
        members[memberCnt - 1][2] = null;

        memberCnt--; //현재 회원 수 차감
    }

    //전체 흐름: 요금제 → 배열 생성 → 메뉴 반복
    public static void main(String[] args) {

        // 1. 요금제 선택 -> 그에 맞는 2차원 배열 2행 3열 저장소가 생긴다.
        // 2. 7을 누르면 종료된다

        //입력받은 요금제의 수만큼 배열 생성
        int pricePlan = printPricePlan();
        totalCnt = pricePlan * 10; //요금제 수
        String[][] members = new String[totalCnt][3];
        System.out.println(totalCnt);

        while (true) {
            int menu = printMenu(pricePlan);
            System.out.println(menu);

            switch (menu) { //1번 호출 반복
                case 1: //멤버 추가
                    addMember(members);
                    break;
                case 2: //이메일 조회
                    selectEmail(members);
                    break;
                case 3: //이름 검색
                    selectName(members);
                    break;
                case 4: //전체 조회
                    selectAll(members);
                    break;
                case 5: //회원 정보 수정
                    updateMember(members);
                case 6: //회원 삭제
                    deleteMember(members);
                case 7: //종료
                    System.out.println("이용해주셔서 감사합니다");
                    return;
                default: //안내 초기화
                    System.out.println("잘못 눌렀습니다");
            }
        }
    }
}
