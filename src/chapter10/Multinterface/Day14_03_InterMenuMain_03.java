//#업캐스팅 #인터페이스다형성 #메인에서오버라이드 #다중구현 #Day14
package chapter10.Multinterface;

public class Day14_03_InterMenuMain_03 implements Day14_03_Inter_Menu3{

    public static void main(String[] args) {
        Day14_03_InterMenuMain_03 im = new Day14_03_InterMenuMain_03();

        // [핵심] 업캐스팅: 자식 타입을 부모 타입 변수에 담기
        // 부모(Inter_Menu3) = 자식(InterMenuMain_03)
        Day14_03_Inter_Menu1 im1=im; // Menu1 타입으로 봄 → jajang, jjambbong, show만 보임
        Day14_03_Inter_Menu2 im2=im; // Menu2 타입으로 봄 → tangsuyuck만 보임
        Day14_03_Inter_Menu3 im3=im; // Menu3 타입으로 봄 → 전부 보임
        
        System.out.println("-----Inter_Menu1-----");
        System.out.println(im1.jajang());
        System.out.println(im1.jjambbong());
        im1.show();
        // im1.boggembab(); ← 에러! Menu1 타입이라 boggembab 못 봄

        System.out.println("-----Inter_Menu2-----");
        System.out.println(im2.tangsuyuck());
        // im2.jajang(); ← 에러! Menu2 타입이라 jajang 못 봄

        System.out.println("-----Inter_Menu3-----");
        System.out.println(im3.boggembab());
        // im3는 Menu3 타입이라 모든 메서드 접근 가능
    }
    
    /* [주요 개념 정리]
     * 
     * 1. 메인에서도 오버라이드 가능 (잘 안 할 뿐)
     *    보통은 별도 클래스 만들지만, 연습용으로 Main 클래스에서 직접 구현
     * 
     * 2. 업캐스팅의 효과
     *    - 같은 객체(im)를 여러 타입으로 볼 수 있음
     *    - 타입에 따라 접근 가능한 메서드가 달라짐
     *    - 실제 실행은 자식(InterMenuMain_03)의 구현 코드로 동작
     * 
     * 3. 인터페이스 다중 구현
     *    - Menu3가 Menu1, Menu2를 extends했기 때문에
     *    - InterMenuMain_03은 Menu3만 implements 해도
     *    - Menu1, Menu2의 메서드까지 전부 구현해야 함 (총 5개)
     * 
     * 4. 왜 이렇게 하나?
     *    - 중국집 메뉴판을 "짜장면 전용", "탕수육 전용", "전체 메뉴"로 나눠서 보여주는 것
     *    - 상황에 따라 필요한 기능만 보이게 제한할 수 있음
     */

    @Override
    public String jajang() {
        return "하나죽으면 아는 짜장면";
    }

    @Override
    public String jjambbong() {
        return "해장하세요";
    }

    @Override
    public String tangsuyuck() {
        return "찹쌀 탕수육";
    }

    @Override
    public String boggembab() {
        return "후난식 볶음밥 강추!";
    }
}
