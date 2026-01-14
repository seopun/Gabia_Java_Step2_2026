//#enum #ordinal #열거형 #상수집합 #Day14
package chapter11;

import java.util.Scanner;

public class Day14_08_EnumMain {
    
    public enum Item {
        Start, Pause, Exit  // static final 생략됨
                            // Start:0, Pause:1, Exit:2 (자동으로 순서 번호 부여)
    }
    
    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);
        
        while(true) {
            System.out.print("숫자를 입력하세요 [0:게임시작, 1:일시정지, 2:게임종료] :  ");
            
            int n = scan.nextInt();  // 0, 1, 2
            
            Item start = Item.Start;  // start를 Item.Start로 정의
            Item pause = Item.Pause;  // pause를 Item.Pause로 정의
            Item exit = Item.Exit;    // exit를 Item.Exit로 정의
            
            // ordinal(): enum 상수의 순서 번호를 반환 (0부터 시작)
            if(n == start.ordinal()) {  // start.ordinal() = 0
                System.out.println("게임을 시작함");
            } else if(n == pause.ordinal()) {  // pause.ordinal() = 1
                System.out.println("게임을 정지함");
            } else if(n == exit.ordinal()) {  // exit.ordinal() = 2
                System.out.println("게임을 종료함");
                return;  // <- break; 말고 return;을 통해서도 빠져나올 수 있음.
                         // return: 메서드 자체를 종료 (main 끝 = 프로그램 종료)
                         // break: 반복문만 종료
            } else {
                System.out.println("서비스 지원이 없는 번호입니다.");
            }//if
            
        }//while
    }//main
    
    /* [주요 개념]
     * enum (열거형):
     * - enumeration의 약자 (어원: enumerate = 열거하다, 나열하다)
     * - 연관된 상수들을 하나로 묶어놓은 것
     * - 클래스도 인터페이스도 아닌 독립적인 타입
     * 
     * enum vs 인터페이스:
     * enum은 인터페이스가 아님! 완전히 다른 문법
     * - enum: 상수 집합 (Start, Pause, Exit)
     * - interface: 메서드 규약
     * 
     * ordinal() 메서드:
     * - ordinal: 순서의, 서수의 (어원: order = 순서)
     * - enum 상수의 선언 순서를 반환 (0부터 시작)
     * - Item.Start.ordinal() = 0
     * - Item.Pause.ordinal() = 1
     * - Item.Exit.ordinal() = 2
     * 
     * return vs break:
     * return: 메서드 전체를 종료 (여기서는 main 종료 = 프로그램 종료)
     * break: 현재 반복문만 종료
     * 
     * 왜 enum을 쓰나?
     * 기존 방식:
     *   public static final int START = 0;
     *   public static final int PAUSE = 1;
     *   public static final int EXIT = 2;
     * 
     * enum 방식:
     *   enum Item { Start, Pause, Exit }
     *   더 간결하고 타입 안정성 보장
     * 
     * 영단어 정리:
     * - enum: enumeration (열거, 나열)
     * - ordinal: 순서의, 서수의 (1st, 2nd, 3rd의 개념)
     * - functional: 기능의, 함수의
     * - chaining: 사슬처럼 연결하기
     */

}//Day14_08_EnumMain class
