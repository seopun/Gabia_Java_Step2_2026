//#Object #AutoBoxing
package chapter12.string;

public class Day14_02_StringObject {

    // 자바 클래스의 최상위이므로 객체도 최상위
    Object vlaue;

    public Object getVlaue() {
        return vlaue;
    }

    public void setVlaue(Object vlaue) {
        this.vlaue = vlaue;
    }
}

// Object 클래스:
// -> 자바의 모든 클래스는 Object를 상속받습니다.
//    따라서 Object 타입 변수에는 어떤 타입의 객체든 담을 수 있습니다.
