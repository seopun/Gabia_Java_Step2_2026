//#String #Immutable #concat #indexOf #toLowerCase #toUpperCase
package chapter12.string;

public class Day14_01_StringMain {

    public static void main(String[] args) {

        // String -> 불변 객체(Immutable Object)
        String str = "";
        String str1 = "Hi everybody!";
        String str2 = " Have a nice Day!";

        // str1 주소 같음
        System.out.println(System.identityHashCode(str1)); // 925858445
        str = str1 + str2;
        System.out.println(System.identityHashCode(str)); // 980546781
        System.out.println(System.identityHashCode(str1)); // 925858445
        System.out.println(str);

        // str1.concat 컴파일시 새로운 객체로 문자열이 반환됨
        str = str1.concat(str2);
        System.out.println(System.identityHashCode(str1)); // 925858445

        str = str1.concat(str2);
        System.out.println(System.identityHashCode(str1)); // 925858445

        System.out.println("str1 글자수: " + str1.length());
        System.out.println("str2 글자수: " + str2.length());

        System.out.println("str1 d글자 위치: " + str1.indexOf('d'));
        System.out.println("str2 D글자 위치: " + str2.indexOf('D'));

        System.out.println("str1 모두 소문자로: " + str1.toLowerCase());
        System.out.println("str2 모두 소문자로: " + str2.toLowerCase());

        System.out.println("str1 모두 대문자로: " + str1.toUpperCase());
        System.out.println("str2 모두 대문자로: " + str2.toUpperCase());

    }
}

// concat이 뭐지?
// -> concat()은 두 문자열을 연결(concatenate)하는 메서드입니다.
//    str1.concat(str2)는 str1 뒤에 str2를 붙인 새로운 String을 리턴합니다.
//    중요한 건 원본(str1)은 절대 안 바뀝니다. String은 불변(immutable)이기 때문입니다.
//    여러 번 연결도 가능: str1.concat("A").concat("B").concat("C") 이런 식으로 체이닝 가능.

// identityHashCode란?
// -> 객체의 메모리 주소를 해시값으로 변환한 숫자입니다. 같은 객체면 같은 값, 다른 객체면 다른 값이 나옵니다.

// String 불변성의 의미:
// -> String은 한번 생성되면 내용을 바꿀 수 없습니다.
//    str1 + str2 또는 str1.concat(str2)를 하면 새로운 String 객체가 힙 메모리에 생성됩니다.
//    원본 str1은 그대로 유지되므로, identityHashCode(str1)은 계속 같은 값이 출력됩니다.
