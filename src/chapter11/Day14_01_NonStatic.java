//#NonStatic내부클래스 #외부객체필수 #Day14
package chapter11;

import javax.swing.JOptionPane;

class Out{
    //멤버변수
    static int a = 1;  // 정적변수: 모든 Out 객체가 공유하는 변수, Metaspace 영역
    
    //생성자
    
    //메서드
    
    //내부 클래스
    public class In{
        
        //멤버변수
        
        //생성자
        
        //메서드
        public String Infun() {
            return a + "번째 Non-Static 내부";
        }
        
    }//In class
}//Out class


public class Day14_01_NonStatic {

    public static void main(String[] args) {
        //#1 Out class
        Out obj1 = new Out();
        //#2 In class
        Out.In obj2 = obj1.new In();  // 이해하기 쉽도록 풀어서 써준 거임. 원래는 이렇게 안 씀.
        String str = obj2.Infun();
        
        System.out.println(str);
        JOptionPane.showMessageDialog(null, str + "\n Success");
    }//main
    
    /* [주요 개념]
     * 1. Non-Static 내부 클래스의 특징:
     *    - 외부 클래스 객체가 먼저 있어야 함 (Out obj1 필요)
     *    - 생성 방법: 외부객체.new 내부클래스()
     *    - In은 Out 없이 혼자 존재 불가
     * 
     * 2. 메모리 구조:
     *    - Out 객체 생성 → 그 안에 In 객체 생성
     *    - Out이 사라지면 In도 함께 사라짐
     * 
     * 3. 실무 팁:
     *    - obj1.new In()은 학습용 표현
     *    - 실무에서는 한 줄로: new Out().new In()
     * 
     * 4. 정적변수(static int a):
     *    - 모든 Out 객체가 공유하는 변수
     *    - Metaspace 영역에 저장
     *    - Out.a로 접근 가능 (객체 생성 없이도)
     */
    
}//Day14_01_NonStatic class
