//2026.01.08. 시작
//#인터페이스 #추상메서드생략 #default메서드 #Day14
package chapter10.Multinterface;

public interface Day14_03_Inter_Menu1 {

    abstract String jajang();
    
    String jjambbong(); // 인터페이스에서 abstract는 생략이 가능하다
    // 컴파일러가 자동으로 public abstract를 붙여줌
    
    default void show() {
        System.out.println("맛집~~~~");
    }
}
