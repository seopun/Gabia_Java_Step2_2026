//#static클래스 #메모리영역 #Metaspace #Heap #정적변수 #Day14
package chapter11;

public class Day14_03_StaticInner {

    //멤버변수
    int a = 10;  // Heap 영역 (일반변수)
    private int b = 10;  // Heap영역. class 내부에서만 사용가능
    static int c = 200;  // Metaspace영역 (정적변수)
    
    //생성자
    //메서드
    
    //내부 클래스 Metaspace
    static class Inner{
        
        //필드
        static int d = 1000;  // Metaspace 영역 (정적변수)
        
        //이건 static에 들어갈까? <- 안 들어감.
        public void printData() {
            //System.out.println("Metaspace 영역이 아니므로 사용 불가능: " + a);  // <- ERROR
            //System.out.println("Metaspace 영역이 아니므로 사용 불가능: " + b);  // <- ERROR
            System.out.println("Metaspace 영역이므로 사용 가능: " + c);
            System.out.println("Metaspace 영역이므로 사용 가능: " + d);
        }//printData()
        
    }//Inner class (static 내부 클래스)
    
    public static void main(String[] args) {
        Inner inner = new Inner();
        inner.printData();
    }//main
    
    /* [주요 개념]
     * 메모리 영역:
     * Heap: 일반변수 (a, b) - 객체마다 다름
     * Metaspace: 정적변수 (c, d) - 모든 객체 공유
     * 
     * Static 클래스 제약:
     * - Static 클래스는 외부의 일반변수(a, b) 접근 불가
     * - 정적변수(c, d)만 접근 가능
     * - printData()는 일반 메서드지만 Inner가 Static이라 제약 동일
     */
    
}//Day14_03_StaticInner class
