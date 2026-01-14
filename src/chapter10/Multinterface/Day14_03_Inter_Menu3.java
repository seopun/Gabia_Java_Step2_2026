//#다중인터페이스상속 #extends #인터페이스끼리상속 #Day14
package chapter10.Multinterface;

public interface Day14_03_Inter_Menu3 extends Day14_03_Inter_Menu1, Day14_03_Inter_Menu2{
    // Menu1의 jajang(), jjambbong(), show()
    // Menu2의 tangsuyuck()
    // 위 4개 메서드를 전부 물려받음!
    
    abstract String boggembab();
    
    // 결과: Menu3를 구현하는 클래스는 총 5개 메서드를 구현해야 함
}

//[핵심] 인터페이스끼리는 extends로 상속 (다중 상속 가능!)
//클래스 → 인터페이스: implements (다중 구현 가능)
//인터페이스 → 인터페이스: extends (다중 상속 가능)
//클래스 → 클래스: extends (단일 상속만 가능)
