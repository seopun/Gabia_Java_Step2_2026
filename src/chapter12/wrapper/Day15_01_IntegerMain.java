//2026.01.09. 첫class
//#Integer #toString #autoboxing #deprecated
package chapter12.wrapper;

public class Day15_01_IntegerMain {

public static void main(String[] args) {

//int:기본형 | Integer:참조형
Integer i = new Integer(100); //int i = 100;

Integer num = 100; //참조형 변수(오토박싱)

int iNum = num.intValue(); //언박싱: 클래스(참조형) -> 일반형(기본형)

int jNum = 200;

//언박싱(Integer -> int)
int sum = iNum+jNum;
System.out.println(sum);
int total = num.intValue()+jNum;
System.out.println(total);

//오토박싱(int -> Integer)
Integer x = jNum;
Integer y = Integer.valueOf(jNum);
System.out.println(x);
System.out.println(y);

}

}
//String은 참조형(클래스)
//Integer는 자체적으로 toString이 포함.
//boxing unboxing
//언박싱을 하기 위해서는 intValue()를 외워야 하는 건가.
//Integer로 오토박싱 된 걸 Object로 오토박싱하진 않는다는 건가.
//잠 충분히 잔 거 같은데, 존나 졸리네
//valueOf()도 일단 기억은 해둬야 하나.
//캐스팅 없이 형변환이 가능해서 오토박싱인건가.

//--- 보충 각주 ---
//
//1. "언박싱: 클래스(참조형) -> 일반형(기본형이랑 같은 말인가?)"
//→ 판단: 맞는 설명
//→ 네, 일반형과 기본형(primitive type)은 같은 말입니다.
// int, double, boolean 등이 기본형이고, Integer, Double 등이 참조형(wrapper class)입니다.
// 현업에서는 주로 "기본형"이라는 용어를 사용합니다.
//
//2. "String은 참조형(클래스)"
//→ 판단: 맞는 설명
//→ String은 java.lang 패키지의 클래스이며, 참조형입니다.
// 다만 기본형처럼 리터럴 표기(String s = "hello")가 가능해서 특별하게 취급됩니다.
//
//3. "Integer는 자체적으로 toString이 포함."
//→ 판단: 맞는 설명
//→ 모든 wrapper 클래스는 Object를 상속받아 toString()을 오버라이딩합니다.
// Integer.toString()은 숫자를 문자열로 변환해주며, System.out.println()에서 자동 호출됩니다.
//
//4. "언박싱을 하기 위해서는 intValue()를 외워야 하는 건가."
//→ 판단: 표현은 거칠지만 개념은 맞음
//→ Java 5 이후로는 오토 언박싱 덕분에 intValue()를 명시적으로 쓸 필요가 거의 없습니다.
// 예: int result = num + 10; // 자동으로 언박싱됨
// 하지만 각 wrapper 클래스의 메서드(intValue, doubleValue 등)를 알아두면
// 코드 리딩 시 도움이 되고, 명시적 변환이 필요한 상황에서 유용합니다.
//
//5. "Integer로 오토박싱 된 걸 Object로 오토박싱하진 않는다는 건가."
//→ 판단: 틀렸거나 오해의 소지가 있음
//→ Integer는 Object의 하위 클래스이므로, Integer를 Object에 대입하는 것은
// 오토박싱이 아니라 "업캐스팅(upcasting)"입니다.
// 오토박싱은 오직 기본형 ↔ wrapper 클래스 간의 자동 변환만을 의미합니다.
// 예: Object obj = num; // 이건 업캐스팅 (Integer → Object)
//     Integer num = 100; // 이건 오토박싱 (int → Integer)
//
//6. "valueOf()도 일단 기억은 해둬야 하나."
//→ 판단: 맞는 설명
//→ Integer.valueOf()는 -128~127 범위에서 캐싱된 객체를 재사용하므로
// new Integer()보다 메모리 효율적입니다. (new Integer()는 Java 9부터 deprecated)
// 현업에서는 오토박싱이나 valueOf()를 주로 사용하며,
// valueOf()는 문자열 파싱 시에도 자주 쓰입니다: Integer.valueOf("123")
//
//7. "캐스팅 없이 형변환이 가능해서 오토박싱인건가."
//→ 판단: 표현은 거칠지만 개념은 맞음
//→ 오토박싱/언박싱은 컴파일러가 자동으로 변환 코드를 삽입해주는 syntactic sugar입니다.
// 명시적 캐스팅이 필요 없다는 점에서 이해는 맞지만,
// 정확히는 "기본형 ↔ wrapper 클래스 간 자동 변환"으로 이해하시면 좋습니다.
// 캐스팅은 주로 참조형 간 또는 숫자형 간 타입 변환을 의미하므로 구분이 필요합니다.
