//#함수형인터페이스 #익명객체즉시호출 #메서드체이닝 #Day14
package chapter11;

public class Day14_07_FunInterMain {
    
    public void test() {
        
        //인터페이스로 객체 생성을 할 수 없는 이유 -> 추상 메서드 때문. 오버라이드가 필요
        //앞에 'Day14_07_FunInter fi =' 이 생략되어 있음. 자바 8부터 생략 가능.
        new Day14_07_FunInter() {
            
            @Override
            public void printData() {
                System.out.println("실행됨");
            }//printData
        }.printData();  // <- 객체 생성하자마자 바로 메서드 호출 (변수에 안 담음)
                        // 객체명(= 변수명) 없이 바로 .printData() 호출 (메서드 체이닝)
    }//test
    
    public static void main(String[] args) {
        Day14_07_FunInterMain funinter = new Day14_07_FunInterMain();
        funinter.test();
    }//main
    
    /* 
     * [주요 개념]
     * FunctionalInterface(함수형인터페이스):
     * - Functional: 함수의, 기능의 (어원: function = 기능)
     * - 추상 메서드가 딱 1개만 있는 인터페이스
     * - 람다식으로 간단하게 작성 가능
     * 
     * 익명 객체 즉시 호출:
     * 일반 방식:
     *   Day14_07_FunInter fi = new Day14_07_FunInter() {...};
     *   fi.printData();
     * 
     * 간단한 방식 (Java 8+):
     *   new Day14_07_FunInter() {...}.printData();
     *   ↑ 변수(fi) 생략하고 바로 메서드 호출
     * 
     * 메서드 체이닝:
     * - chaining: 사슬처럼 연결 (어원: chain = 사슬)
     * - 객체.메서드1().메서드2() 형태
     * - 여기서는 new {...}.printData() 형태
     */

}//Day14_07_FunInterMain class
