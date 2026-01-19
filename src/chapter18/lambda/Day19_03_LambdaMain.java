//#
package chapter18.lambda;

@FunctionalInterface
interface MyFunctionInterface {

	void showMsg(String message);
}

public class Day19_03_LambdaMain {

	public static void main(String[] args) {

		MyFunctionInterface f = s -> System.out.println(s);

		// #1
		f.showMsg("람다식 생성");

		// #2
		showMyMsg(f);

	}// main

	public static void showMyMsg(MyFunctionInterface f) {
		f.showMsg("매개 변수로 사용되는 람다식");
	}

}
//추상 메서드가 붙어 있는 클래스가 오류 나지 않게 하는 키워드가 뭐더라?

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day19_03_LambdaMain.java
//주제: 람다식, 함수형 인터페이스, 추상 메서드와 abstract
//작성일: 2026-01-15
//============================================
//
//[코드 핵심 개념 - 람다와 콜백 형태]
//→ 함수형 인터페이스를 람다식으로 구현하고, 그 람다를 메서드 인자로 넘겨서 "동작을 전달"하는 패턴을 연습하는 코드입니다.
//→ 자바 8 이후 콜백·이벤트 처리·스트림 API에서 자주 쓰이는 기본 형태입니다.
//
//1. "추상 메서드가 붙어 있는 클래스가 오류 나지 않게 하는 키워드가 뭐더라?"
//→ 설명: 추상 메서드를 가진 클래스가 오류 나지 않게 하는 키워드는 abstract 입니다. 클래스에 추상 메서드가 하나라도 있으면 그 클래스 선언부에 abstract를 붙여서 "이 클래스는 직접 객체를 만들지 않고, 자식 클래스가 구현을 완성해야 한다"는 것을 표시해야 합니다. 만약 abstract를 붙이지 않으면 "추상 메서드를 구현하지 않았다"는 컴파일 오류가 발생합니다.
//→ 관련 코드: abstract class MyClass { abstract void run(); }
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//- MyFunctionInterface - String 하나를 받아서 void를 반환하는 함수형 인터페이스로, showMsg라는 동작을 표현.
//- s -> System.out.println(s) - 매개변수 한 개짜리 람다식으로, showMsg 구현을 한 줄로 표현한 형태.
//- showMyMsg(MyFunctionInterface f) - 함수형 인터페이스 타입을 매개변수로 받아, 전달된 람다를 내부에서 호출하는 메서드.
//- abstract - 추상 메서드/추상 클래스를 선언할 때 사용하는 키워드로, "구현이 덜 된 설계용 클래스"라는 의미를 가짐.
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//- 추상 메서드가 있는 클래스는 반드시 abstract class로 선언해야 하며, 그렇지 않으면 컴파일 오류가 납니다.
//└ 검색어: "java abstract class keyword", "자바 추상 메서드 에러 해결", "java abstract vs interface 기초"
