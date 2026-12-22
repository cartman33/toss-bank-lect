package day0;

import java.util.Scanner;

public class G_loop {

    public static void exam1(){
        for(int i = 0; i < 10; i++) {
            System.out.println("cnt : " + i);
        }
    }

    public static void exam2(){ // 구구단
        for(int i = 2; i < 10; i++) {
            for(int j = 1; j < 10; j++) {
                System.out.printf("%d * %d = %d\n",i,j,i*j);
            }
        }
    }

    public static void main(String[] args) {
        exam2();
    }
}
