//#Static내부클래스 #외부객체불필요 #직접접근 #정적변수vs일반변수 #Day14
package chapter11;

import javax.swing.JOptionPane;

class Out2{
    //멤버변수
    static int a = 1;  // 정적변수: 모든 객체가 공유하는 변수
    int b;  // 일반변수: 객체마다 다른 값 가짐
    
    //class 자체를 static으로도 만들 수 있음.
    public static class In{
        String Infun() {
            return a + "번째 static 내부 클래스";
            // return b;  ← 에러! Static 클래스는 일반변수(b) 접근 불가
        }//Infun
        
    }//In class
}//Out2 class


public class Day14_02_StaticClassMain {

    public static void main(String[] args) {
        //static 클래스는 직접 접근이 가능하다.
        Out2.In obj1 = new Out2.In();  // Out2 객체 생성 없이 바로 가능!
        
        //내부 클래스 메서드
        obj1.Infun();  // <- 바로 읽을 수 있음. new를 또 쓰지 않아도.
        String str = obj1.Infun();
        JOptionPane.showMessageDialog(null, str + "\n Success");
        
    }//main
    
    /* [주요 개념]
     * Static 내부 클래스 vs Non-Static 내부 클래스:
     * Non-Static: Out obj = new Out(); 후 obj.new In(); (2단계)
     * Static: new Out2.In(); (1단계, 외부 객체 불필요)
     * 
     * 정적변수 vs 일반변수:
     * static int a: 정적변수, 모든 객체가 공유, Metaspace 영역
     * int b: 일반변수, 객체마다 다름, Heap 영역
     * 
     * Static 클래스 제약:
     * - 외부 클래스의 일반변수(b) 접근 불가
     * - 외부 클래스의 정적변수(a)만 접근 가능
     */

}//Day14_02_StaticClassMain class
