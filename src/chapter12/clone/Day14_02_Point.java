//#포함관계 #toString #Day14
package chapter12.clone;

public class Day14_02_Point {

    // 좌표를 나타내는 클래스
    int x;
    int y;
    
    public Day14_02_Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    // Circle에서 point를 출력할 때 이 메서드가 호출됨
    @Override
    public String toString() {
        return "Point [x=" + x + ", y=" + y + "]";
    }

}//Day14_02_Point class
