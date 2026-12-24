package day2;

import java.util.Scanner;

public class J_Practice01 {

    //memberCnt는 "현재 인원 수"이자 "다음에 회원을 넣을 빈 칸의 위치"라는 두 의미를 함께 가지기 때문에 static 변수로 선언 및 초기화
    static int memberCnt = 0;

    //요금제 메뉴 출력, 선택 번호 반환
    public static int printPricePlan() {
        System.out.println("[요금제를 선택하세요]\n" +
                "[1]Lite : 10명 [2]Basic : 20명 [3]Premium : 30명");

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        return num; //요금제 번호를 넘김
    }

    //업무 메뉴 출력(현재인원/정원 포함), 선택 번호 반환
    public static int printMenu(int member) { //static 변수를 받을때도 형 꼭 적어주기
        System.out.printf("[수행할 업무를 선택하세요 - 현재 회원수 : %d/%d\n]", memberCnt, member);
        System.out.println("[1]회원추가 [2]회원조회(메일) [3]회원조회(이름)\n" +
                "[4]회원전체조회 [5]회원정보 수정 [6]회원삭제\n" +
                "[7]프로그램 종료\n");

        Scanner sc = new Scanner(System.in);
        return sc.nextInt();
    }


    //회원 추가 (정원·중복 검사 포함)
    public static <string> void addMember(string[][] members) {

        if (memberCnt == members.length) {
            System.out.println("회원이 꽉 찼습니다");
        }
        else {
            Scanner sc = new Scanner(System.in);
            String name = sc.nextLine();
            selectName(name, members);

            // 이름 등록, 조회부터 다시 해보기 ... 메뉴 출력까진 됨 !!
            
            /*String email = sc.nextLine();
             for(int i = 0; i < memberCnt; i++) {
                if(email == members[0][i]) {
                    System.out.println("중복된 이메일입니다.");
                }
            }
            String Telephone = sc.nextLine();
            for(int i = 0; i < memberCnt; i++) {
                if(Telephone == members[0][i]) {
                    System.out.println("중복된 전화번호입니다.");
                }
            }*/

        }
    }

    /*
    //이메일 중복 여부(true/false) 판단
    public static void checkEmail(members, email) {

    }

    //이메일로 조회
    public static void selectEmail(members) {

    }

     */

    //이름으로 조회
    public static <string> void selectName(string name, string[][] members) {

        boolean flag = false;
        for(int i = 0; i < memberCnt; i++) {
            if(name == members[0][i]) {
                System.out.println("중복된 이름입니다.");
            }
            else {
                members[0][memberCnt+1] = name;
                System.out.println("등록되었습니다.");
            }
        }
    }
/*
    //전체 조회
    public static void selectAll(members) {

    }

    //정보 수정
    public static void updateMember(members) {

    }

    //삭제 + 당기기
    public static void deleteMember(members) {

    }

    */

    //전체 흐름: 요금제 → 배열 생성 → 메뉴 반복
    public static void main(String[] args) {

        //입력받은 요금제의 수만큼 배열 생성
        int num = printPricePlan();
        String totalCnt[][] = new String[num * 10][3];

        while (true) {
            switch (printMenu(totalCnt.length)) { //1번 호출 반복
                case 1: //멤버 추가
                    addMember(totalCnt);
                case 2: //이메일 조회
                    //selectEmail();
                case 3: //이름 검색
                    //selectName(totalCnt);
                case 4: //전체 조회
                    //selectAll();
                case 5: //회원 정보 수정
                    //updateMember();
                case 6: //회원 삭제
                    //deleteMember();
                case 7: //종료
                    return;
                default: //안내 초기화
                    printMenu(0);
            }
        }
    }
}
