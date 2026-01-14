//#익명클래스 #클래스명생략 #세미콜론 #Day14
package chapter11;

//사실 class 안에 class를 넣는 쪽이 편한데, 초심자 입장에서는 알아보기 힘드니까 바깥으로 꺼내주는 강사님의 배려
class OutterRun {
    
    //익명의 클래스
    //근데 인터페이스 자체가 하나의 클래스인건가 <- 아님. 인터페이스를 구현한 클래스를 익명으로 만드는 것
    Runnable getRunnable(int i) {
        int num = 100;  // 지역변수, 암묵적 final
        
        return new Runnable() {  // 클래스 이름 없이 바로 구현
            
            @Override
            public void run() {
                //num = 200;  // <- 수정 안 됨. final 처리
                //i = 1;  // <- 수정 안 됨. final 처리
                System.out.println(i);
                System.out.println(num);
                
            }//run
        };  // class는 생략해도 된다. 세미콜론 필수! (return문의 끝)
    }//getRunnable
    
}//OutterRun class


public class Day14_05_AnonyMousInnerMain {
    
    public static void main(String[] args) {
        OutterRun out = new OutterRun();
        Runnable runnable = out.getRunnable(10);
        runnable.run();
    }//main
    
    /* [주요 개념]
     * 익명 클래스: 클래스 이름 없이 바로 구현
     * 
     * Day14_04 vs Day14_05:
     * Day14_04: class MyRunnable {...} + return new MyRunnable();
     * Day14_05: return new Runnable() {...};  ← 더 간결
     * 
     * 세미콜론 이유:
     * return new Runnable() {...};  ← return문이라 세미콜론 필수
     * 
     * 인터페이스는 클래스가 아님:
     * new Runnable()은 "Runnable을 구현한 이름 없는 클래스"를 만드는 것
     */

}//Day14_05_AnonyMousInnerMain class
