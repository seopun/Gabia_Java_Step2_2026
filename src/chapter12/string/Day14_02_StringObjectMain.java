//#AutoBoxing #Unboxing
package chapter12.string;

public class Day14_02_StringObjectMain {

    public static void main(String[] args) {

        Day14_02_StringObject v1 = new Day14_02_StringObject();
        v1.setVlaue(v1);
        System.out.println(v1.getVlaue());

        Day14_02_StringObject v2 = new Day14_02_StringObject();

        // AutoBoxing: int를 넣어도 알아서 Integer로 치환해서 넣어줌.
        // Integer v2 = new Integer(100);가 생략되었다고 생각하면 됨.
        v2.setVlaue(100); // 원래는 안 되어야 할 텐데, object라서 가능
        System.out.println(v2.getVlaue());

        //------------------------------
        // v2.getVlaue()는 Integer임. autoboxing되므로
        // 다운캐스팅함. 정확히는 unboxing임.
        int i = (int)v2.getVlaue(); 
        System.out.println(i+2);

    }
}

// AutoBoxing이란?
// -> 원시 타입(int, double 등)을 자동으로 객체(Integer, Double)로 변환하는 것입니다.
//    v2.setVlaue(100)에서 100은 int인데, Object 타입 자리에 들어가려면 객체여야 합니다.
//    자바 컴파일러가 자동으로 Integer.valueOf(100)을 호출해서 Integer 객체로 포장합니다.

// Unboxing이란?
// -> 객체(Integer, Double)를 다시 원시 타입(int, double)으로 변환하는 것입니다.
//    (int)v2.getVlaue()에서 Object로 리턴된 값을 int로 강제 형변환하면,
//    내부의 Integer 객체가 자동으로 int 값으로 언박싱됩니다.
