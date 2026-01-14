//#배열복사 #clone #깊은복사 #FixedLength #Day14
package chapter12.clone;

public class Day14_01_ArrayCloneMain {

    public static void main(String[] args) {
        
        // Fixed Length (고정 길이):
        // 배열은 한 번 생성하면 길이를 바꿀 수 없음! (늘리거나 줄이기 불가)
        // Fixed: 고정된, Length: 길이
        int[] arr1 = { 1, 2, 3, 4, 5 };
        int[] arr2;
        
        // clone(): 객체를 복제(복사)하는 메서드
        // 배열에서의 clone()은 새로운 배열을 만들어서 값을 복사함 (깊은 복사)
        arr2 = arr1.clone();
        
        System.out.println("복사된 arr2 배열");
        for(int num : arr2) {
            System.out.print(num + " ");
        }
        System.out.println();
        
        // 원본(arr1)과 복사본(arr2)이 서로 다른 메모리 공간을 쓰는지 확인
        arr2[3] = 0;  // 복사본의 값을 변경
        
        System.out.println("변경 후 arr1 배열 (원본 영향 없음)");
        for(int num : arr1) {
            System.out.print(num + " ");
        }
        System.out.println();
        
        System.out.println("변경 후 arr2 배열 (복사본만 변경됨)");
        for(int num : arr2) {
            System.out.print(num + " ");
        }
        System.out.println();
        // 결론: clone()을 쓰면 원본과 복사본은 완전히 남남! (독립적)
        
    }//main
    
    /* [주요 개념]
     * 1. Fixed Length (고정 길이):
     *    - 배열은 생성 시 크기 고정 (불편함)
     *    - 이를 해결하기 위해 나중에 '컬렉션(Collection)'을 배움
     * 
     * 2. 컬렉션(Collection)이 뭔가요?
     *    - 크기가 자유자재로 늘어나는 배열 (ArrayList 등)
     *    - 곧 배울 예정!
     * 
     * 3. clone()의 역할:
     *    - 똑같은 값을 가진 새로운 객체를 생성
     *    - 원본 데이터 보호를 위해 사용
     */
    
    /* [clone() 사용을 위한 4대 관문 (시행착오 과정)]
     * 
     * 1. 권한 부여 (implements)
     *    - 에러: CloneNotSupportedException 발생
     *    - 해결: class MyClass implements Cloneable 추가
     *    - 이유: "복제 허용" 마크가 없으면 자바가 보안상 막음
     * 
     * 2. 오버라이딩 (Override)
     *    - 에러: clone() 메서드가 안 보임 (The method clone() is not visible)
     *    - 해결: @Override protected Object clone() ... 추가
     *    - 이유: Object의 clone()은 protected라 외부에서 사용 불가
     * 
     * 3. 예외 던지기 (throws)
     *    - 에러: Unhandled exception type CloneNotSupportedException
     *    - 해결: main 메서드 옆에 throws CloneNotSupportedException 추가
     *    - 이유: 복제 실패 가능성을 대비해 예외 처리를 강제함
     * 
     * 4. 형변환 (Downcasting)
     *    - 에러: Type mismatch: cannot convert from Object to MyClass
     *    - 해결: (MyClass)obj.clone();
     *    - 이유: clone()의 반환 타입은 Object(부모)라서 자식 그릇에 바로 못 담음
     */

}//Day14_01_ArrayCloneMain class
