//#얕은복사vs깊은복사 #equals #String비교 #Day14
package chapter12.clone;

// implements Cloneable: 이거 안 쓰면 clone() 호출 시 예외 발생!
class Book implements Cloneable {
    String title;
    
    public Book(String title) {
        this.title = title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    // 복제 권한 부여
    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
    
    @Override
    public String toString() {
        return title;
    }
    
}//Book class


public class Day14_03_MyBook {

    public static void main(String[] args) throws CloneNotSupportedException {
        
        Book book1 = new Book("자바");
        System.out.println(book1);
        
        // 다운캐스팅 필수
        Book book2 = (Book)book1.clone();
        System.out.println(book2);
        
        book2.setTitle("오라클");
        System.out.println("book1: " + book1);  // 자바 (변경 안 됨)
        System.out.println("book2: " + book2);  // 오라클 (변경됨)
        
    }//main
    
    /* [주요 개념]
     * 1. equals()의 비밀:
     *    - Object의 equals(): 주소값 비교 (== 과 동일)
     *    - String의 equals(): 내용 비교 (글자가 같은지)
     *    - String 클래스가 equals()를 재정의(Overriding) 했기 때문!
     * 
     * 2. Integer에서 equals() 사용:
     *    - Integer도 equals() 사용 가능! (내용 비교 됨)
     *    - Integer a = 10; a.equals(10); (O) → true
     * 
     * 3. 주의할 점:
     *    - int(기본타입)는 equals() 자체를 못 씀!
     *    - int a = 10; a.equals(10); (X) → 에러! (메서드 없음)
     *    - int는 그냥 == 로 비교해야 함
     */

}//Day14_03_MyBook class
