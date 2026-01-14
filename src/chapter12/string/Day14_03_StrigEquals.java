//#Constant pool #상수풀 #equals
package chapter12.string;

public class Day14_03_StrigEquals {

    public static void main(String[] args) {

        // String도 엄연히 말하면 객체이므로 아래의 구조가 정석
        String strVar1 = new String("홍길동"); // heap 메모리가 같은지 반환
        String strVar2 = "홍길동"; // 상수풀(JVM에서 특별관리하는 메모리 영역 ->Constant pool)

        // 외부 메모리 주소 비교
        if(strVar1==strVar2) {
            System.out.println("같은 String 객체를 참조");
        } else {
            System.out.println("다른 String 객체를 참조");
        }

        //-----------------------------------------------

        // 내부 메모리 주소 비교
        // String에서 사용하는 equals는 이미 오버라이딩되어 있다. 중요.
        if(strVar1.equals(strVar2)) {
            System.out.println("같은 String 객체를 참조");
        } else {
            System.out.println("다른 String 객체를 참조");
        }

        //-----------------------------------------------

        System.out.println();
        String str1 = new String("test");
        String str2 = new String("test");

        System.out.println(str1==str2); // heap메모리. 참조 address가 다름
        System.out.println(str1.equals(str2)); // data로 재정의 되었음.

        // 상수풀.
        String str = "abc";
        String str3 = "abc";
        System.out.println(str==str3); // true가 나온다. 상수풀에 있는 String들은 true가 나옴.
        System.out.println(str.equals(str3)); // 당연히 true가 나온다.
        // 힙메모리에서 끌어올 때는 equals를 써야 한다. 상수풀에서 끌고 오면 ==도 된다. 그런데 잘 모르니까 그냥 equals 쓰는 거지

        System.out.println();
        Integer i1 = new Integer(100);
        Integer i2 = new Integer(100);
        System.out.println(i1==i2); // false가 나온다. 
        // Integer에 취소선이 있는 이유는 이 기능을 곧 없앨거라고 Java가 협박하는 거임.(그렇게 7년째가 되었다나)

    }//main
}

// 상수풀(String Constant Pool)이란?
// -> JVM이 관리하는 특별한 메모리 영역입니다.
//    리터럴("")로 만든 String은 이 상수풀에 저장되고, 같은 내용이면 재사용합니다.
//    예: "abc"를 여러 번 써도 모두 같은 메모리 주소를 가리킵니다.
//    메모리 절약과 성능 향상이 목적입니다.

// new String()과의 차이:
// -> new String("홍길동")은 무조건 힙 메모리에 새로운 객체를 생성합니다.
//    같은 내용이어도 주소가 다릅니다. 따라서 == 비교하면 false가 나옵니다.

// ==와 equals()의 차이:
// -> ==는 메모리 주소(참조값)를 비교합니다.
//    equals()는 객체의 내용(값)을 비교합니다.
//    String 클래스는 equals()를 오버라이딩해서 문자열 내용을 비교하도록 만들어놨습니다.

// Integer 취소선 이유?
// -> new Integer(int) 생성자는 Java 9부터 deprecated(사용 중단 권고)되었습니다.
//    이유: 매번 새 객체를 만들어서 메모리 낭비가 심합니다.
//    대안: Integer.valueOf(int)를 사용하면, 작은 숫자(-128~127)는 캐싱된 객체를 재사용해서
//         메모리와 성능이 훨씬 좋습니다.
//    예: Integer i1 = Integer.valueOf(100); 이렇게 쓰는 게 권장됩니다.
//    "7년째" 이야기는 deprecated 선언 후에도 실제로 제거되지 않고 있다는 의미입니다.
