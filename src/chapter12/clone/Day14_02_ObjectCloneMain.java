//#throws #Object #예외처리 #다운캐스팅 #Day14
package chapter12.clone;

public class Day14_02_ObjectCloneMain {

    // throws CloneNotSupportedException:
    // "여기서 복제 관련 에러가 날 수 있는데, 내(main)가 처리 안 하고 던질게"
    // try-catch 배우기 전이라 임시로 이렇게 처리함
    public static void main(String[] args) throws CloneNotSupportedException {

        Day14_02_Circle circle = new Day14_02_Circle(10, 20, 30);
        
        // clone()은 Object 타입을 반환하므로 다운캐스팅 필수!
        // (Day14_02_Circle) 형변환 필요
        Day14_02_Circle circleCopy = (Day14_02_Circle)circle.clone();
        
        System.out.println(circle);
        System.out.println(circleCopy);
        
        // identityHashCode: 실제 메모리 주소 기반 해시코드
        // 객체가 서로 다른지 확인할 때 사용
        System.out.println(System.identityHashCode(circle));
        System.out.println(System.identityHashCode(circleCopy));
        // 주소가 다름 = 서로 다른 객체 = 복제 성공!
        
    }//main
    
    /* [주요 개념]
     * 1. throws (던지다):
     *    - 예외 처리를 미루는 키워드
     *    - "나(메서드)를 호출한 쪽에서 알아서 처리해라"
     *    - 여기선 main이 JVM에게 던짐 (에러 나면 프로그램 종료)
     * 
     * 2. 다운캐스팅 이유:
     *    - Object obj = circle.clone(); (반환타입이 Object)
     *    - Circle c = (Circle) obj; (자식 타입으로 변환해야 기능 사용 가능)
     * 
     * 3. System.identityHashCode():
     *    - 일반 hashCode()는 오버라이딩 될 수 있음 (내용 기반)
     *    - identityHashCode()는 오버라이딩 무시하고 "진짜 메모리 주소" 기반 값 반환
     */

}//Day14_02_ObjectCloneMain class
