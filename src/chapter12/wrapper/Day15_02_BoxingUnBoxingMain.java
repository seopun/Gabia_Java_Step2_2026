//#boxing #unboxing #generics
package chapter12.wrapper;

public class Day15_02_BoxingUnBoxingMain {

public static void main(String[] args) {

//AutoBoxing(Integer)
Integer obj1 = new Integer(100);
Integer obj2 = new Integer(200);
Integer obj3 = Integer.valueOf(300); //<- 잘 쓰이진 않는 형식.

//int sum = obj1+obj2; <- 객체와 객체의 합인데, 기본형에 넣을 수 있다는 게 생각해보면 참 신기하네
Integer total1 = obj1+obj2;
Integer total2 = obj2+obj3;
// int total3 = (int)obj1+obj3;

System.out.println("Integer total1 "+total1);
System.out.println("Integer total2 "+total2);

Integer obj = 100;
System.out.println(obj.intValue()); //언박싱
//int a = Integer obj
//System.out.println(a);


int value1=obj1.intValue();
int value2=obj2.intValue();
int value3=obj3.intValue();

Integer total3 = value1+value2;
Integer total4 = value3+value3;

System.out.println("Integer total3: "+total3);
System.out.println("Integer total4: "+total4);

}

}
//Integer랑 int는 다운*업캐스팅의 개념이 아닌. 박싱 언박싱의 개념임.
//똑같은 4byte이나, stack 메모리를 사용하냐 heap 메모리를 사용하냐의 차이임

//--- 보충 각주 ---
//
//1. "Integer.valueOf(300); <- 잘 쓰이진 않는 형식."
//→ 판단: 틀렸거나 오해의 소지가 있음
//→ 오히려 현업에서는 valueOf()가 권장되는 방식입니다.
// new Integer()는 Java 9부터 deprecated되었고, 매번 새 객체를 생성합니다.
// 반면 valueOf()는 -128~127 범위에서 캐싱된 객체를 재사용해 메모리 효율이 좋습니다.
// 예: Integer a = Integer.valueOf(100); // 권장
//     Integer b = Integer.valueOf(100); // a와 같은 객체 참조 (캐싱)
//     Integer c = new Integer(100); // 매번 새 객체 생성 (비권장)
//
//2. "객체와 객체의 합인데, 기본형에 넣을 수 있다는 게 생각해보면 참 신기하네"
//→ 판단: 표현은 거칠지만 개념은 맞음
//→ 맞습니다. 컴파일러가 자동으로 언박싱 코드를 삽입하기 때문입니다.
// obj1 + obj2는 내부적으로 obj1.intValue() + obj2.intValue()로 변환됩니다.
// 현업에서는 이런 편의성 덕분에 wrapper 클래스를 기본형처럼 쓸 수 있지만,
// null 체크를 소홀히 하면 NullPointerException이 발생할 수 있어 주의가 필요합니다.
//
//3. "Integer랑 int는 다운*업캐스팅의 개념이 아닌. 박싱 언박싱의 개념임."
//→ 판단: 맞는 설명
//→ 정확한 이해입니다. 캐스팅은 상속 관계에 있는 참조형 간의 변환이고,
// 박싱/언박싱은 기본형 ↔ wrapper 클래스 간의 변환입니다.
// int와 Integer는 상속 관계가 아니므로 캐스팅이 아닙니다.
//
//4. "똑같은 4byte이나, stack 메모리를 사용하냐 heap 메모리를 사용하냐의 차이임"
//→ 판단: 맞는 설명
//→ 정확합니다. int는 스택에 값 자체가 저장되고(value type),
// Integer는 힙에 객체가 생성되고 스택에는 그 참조값(주소)만 저장됩니다(reference type).
// 이 차이 때문에 int가 메모리와 성능 면에서 더 효율적이며,
// 현업에서는 null 처리가 필요하거나 컬렉션(List, Map 등)에 담을 때만 wrapper를 사용합니다.
// 예: List<Integer> list = new ArrayList<>(); // 제네릭은 참조형만 가능
//     int[] array = new int[100]; // 단순 숫자 배열은 기본형이 효율적

