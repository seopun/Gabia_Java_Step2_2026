//#로컬내부클래스 #Runnable #익명의클래스 #FunctionalInterface #Day14
package chapter11;

class Outter {

    //외부 클래스 멤버변수
    int outNum = 100;  // 일반변수
    static int sNum = 200;  // 정적변수
    
    //class(X) 익명의 클래스(클래스명이 명확하게 없음)
    Runnable getRunnable(int i) {  // int i는 암묵적 final 처리
        
        int num = 100;  // 지역변수, 암묵적 final 처리
        
        class MyRunnable implements Runnable{
            
            int localNum = 10;  // 멤버변수 <- 지역변수 아닌가?
                                // MyRunnable 클래스 입장에서는 멤버변수 맞음!
            
            @Override
            public void run() {
                // num = 200;  // <- 재정의가 안 됨. 암묵적 final 처리되어서
                // i = 100;  // <- 마찬가지로 재정의 불가
                
                System.out.println("num=" + num);
                System.out.println("localNum=" + localNum);
                System.out.println("(외부)outNum=" + outNum);
                System.out.println("(외부 Metaspace)sNum=" + Outter.sNum);
            }//run
            
        }//MyRunnable class (로컬 내부 클래스)
        
        //runnable 타입의 메서드라고 생각해도 좋음. void가 아니므로 return 필요
        return new MyRunnable();
        
    }//getRunnable
    
}//Outter class


public class Day14_04_LocalInner {
    
    public static void main(String[] args) {
        Outter out = new Outter();
        Runnable runner = out.getRunnable(0); //꼭 0이 아니어도 됨.
        //out을 기반으로 실행한 메서드를 runner(변수명)에 넣고, runner를 통해 run() 메서드를 실행.
        runner.run();
        
    }//main
    
    /* [주요 개념]
     * 로컬 내부 클래스: 메서드 안에 정의된 클래스
     * 
     * localNum은 멤버변수:
     * - MyRunnable 클래스 바로 아래 선언 = 멤버변수
     * - num, i는 getRunnable 메서드 안 선언 = 지역변수
     * 
     * 암묵적 final 처리:
     * - num, i는 자동으로 final 취급 (수정 불가)
     * - 이유: 메서드 끝나도 MyRunnable 객체는 살아있음 → 값 변경되면 혼란
     * 
     * FunctionalInterface:
     * - 추상 메서드 1개만 있는 인터페이스 (Runnable은 run()만 있음)
     * - 스레드에서 자주 사용, 나중에 람다식으로 간단하게 작성 가능
     * 
     * 멤버변수 vs 지역변수
     * 클래스 { } 바로 아래 -> 멤버변수
     * 메소드 { } 안 -> 지역변수
     * 변수 선언문 바로 위 줄을 봤을 때 class가 있으면 멤버변수, 메소드명이 있으면 지역변수
     */

}//Day14_04_LocalInner class

//Runnable은 인터페이스인데, run 하나만 가지고 있다. (FunctionalInterface)
//스레드 가면 자동 완성될 녀석임.
