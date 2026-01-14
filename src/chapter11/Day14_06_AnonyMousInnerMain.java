//#익명클래스 #멤버변수선언 #세미콜론 #온점의미 #Day14
package chapter11;

class OutterRunnable {
    
    //멤버변수
    Runnable runner = new Runnable() {
        
        @Override
        public void run() {
            System.out.println("Runnable이 구현된 익명의 클래스 변수");
        }//run
    };  // <- 생각해보니 얘는 세미콜론이 붙네. 왜지. 변수 선언문이라서!
    
}//OutterRunnable class


public class Day14_06_AnonyMousInnerMain {
    
    public static void main(String[] args) {
        OutterRunnable out = new OutterRunnable();
        out.runner.run();  // <- 오. 클래스 안 클래스는 그냥 클래스명 넣고, 온점만 넣어서 들어갈 수 있네. 약간 도메인이 생각나는군.
                           // 애당초 온점이 상징하는 바가 뭐지? "~의"라는 뜻
    }//main
    
    /* [주요 개념]
     * 세미콜론이 붙는 이유:
     * Runnable runner = ...;  ← 변수 선언문이라 세미콜론 필수
     * (int a = 10; 과 동일한 형태)
     * 
     * 온점(.)의 의미:
     * out.runner.run() = out의 runner의 run()
     * 도메인처럼: www.google.com = com의 google의 www
     * 
     * 6->5->4의 순으로 조금씩 콤팩트해짐. 가장 많이 사용하는 방식은 당연히 6 (실무).
     */

}//Day14_06_AnonyMousInnerMain class
