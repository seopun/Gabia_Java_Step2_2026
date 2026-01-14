//#Cloneable #implements #toString #Day14
package chapter12.clone;

// Cloneable 인터페이스:
// "이 클래스는 복제(clone)를 허용합니다"라는 마크(표시) 역할
// 이게 없으면 clone() 호출 시 에러 발생!
public class Day14_02_Circle implements Cloneable {

    Day14_02_Point point;  // Point 객체를 멤버로 가짐 (포함 관계)
    int radius;
    
    public Day14_02_Circle(int x, int y, int radius) {
        point = new Day14_02_Point(x, y);
        this.radius = radius;
    }
    
    // clone() 오버라이딩 필수!
    // Object 클래스의 clone()은 protected라 외부에서 못 씀 -> public으로 바꿔줘야 함
    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
    
    // toString(): 객체를 문자열로 표현하는 메서드
    // 이게 없으면 '클래스명@해시코드'가 출력됨
    @Override
    public String toString() {
        return "Circle [point=" + point + ", radius=" + radius + "]";
    }
    
    /* [주요 개념]
     * 1. Cloneable 인터페이스:
     *    - 내용이 텅 빈 인터페이스 (Marker Interface)
     *    - 단지 "복제 가능함"을 표시하기 위해 존재
     * 
     * 2. String의 toString():
     *    - String은 이미 내부적으로 toString()이 오버라이딩 되어 있음
     *    - 그래서 주소값이 아니라 문자열이 바로 나옴
     *    - 우리가 만드는 클래스도 예쁘게 출력하려면 toString() 오버라이딩 필수!
     */
    
}//Day14_02_Circle class
