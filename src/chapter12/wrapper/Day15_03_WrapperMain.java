//#Double.parseDouble() #isDigit #JOptionPane_alternatives
package chapter12.wrapper;

import javax.swing.JOptionPane;

public class Day15_03_WrapperMain {

	public static void main(String[] args) {

		String str1 = "";
		String str2 = "";
		char ch = 65; //A
		double num1, num2;
		
		num1 = Double.parseDouble(JOptionPane.showInputDialog("값1"));
		num2 = Double.parseDouble(JOptionPane.showInputDialog("값2"));
		
		if(num2 !=0) {
			System.out.println(num1/num2);
		}
		
		//isDigit: 숫자인지 아닌지
		if(Character.isDigit(ch)) {
			System.out.println(ch + "는 숫자입니다.");
		} else {
			System.out.println(ch + "는 문자입니다.");
			
		}//if
		
		
	}//main

}//class
//wrapper가 뭐지.
//char 쓰고 '' 안 쓰면 그걸 아스키코드로 변환하던가?
//JOptionPane으로 가져오는 건 스트링
//String의 double로의 다운캐스팅은 불가함. 용량이 다름. Integer가 특수한 거임.
//발목을 잡는 건 코딩이 아니고 데이터다. 
//리액트랑 크롤링을 안 배워서 JOptionPane을 쓰는데. <- 그것들이 뭔데
//Double.parseDouble(). 생각해보면 Integer.parseInt()로 string을 int 변환하던가
//그러면 double의 객체는 Double인 거임? 이름 센스하고는.
//다른 일반형 타입들도 저렇게 바꾸면 되나? Char.parseChar() 같은 것들이 있나?

//--- 보충 각주 ---
//
//1. "wrapper가 뭐지."
//→ 판단: 학습 질문
//→ Wrapper 클래스는 기본형(primitive type)을 객체로 감싼(wrap) 참조형 클래스입니다.
// int → Integer, double → Double, char → Character, boolean → Boolean 등이 있습니다.
// 컬렉션(List, Map)에는 객체만 담을 수 있어서 wrapper가 필요합니다.
// 현업에서는 null 처리가 필요하거나 유틸리티 메서드(parseInt, isDigit 등)를 쓸 때 활용합니다.
//
//2. "char 쓰고 '' 안 쓰면 그걸 아스키코드로 변환하던가?"
//→ 판단: 표현은 거칠지만 개념은 맞음
//→ char ch = 65; 처럼 정수를 대입하면 해당 유니코드 값(아스키 포함)의 문자로 변환됩니다.
// 65는 'A'에 해당하므로 ch에는 'A'가 저장됩니다.
// 엄밀히는 "아스키코드 → 문자 변환"이 아니라 "정수 리터럴을 char 타입으로 해석"한 것입니다.
// 현업에서는 가독성을 위해 char ch = 'A'; 처럼 직접 문자를 쓰는 게 일반적입니다.
//
//3. "JOptionPane으로 가져오는 건 스트링"
//→ 판단: 맞는 설명
//→ JOptionPane.showInputDialog()는 항상 String을 반환합니다.
// 사용자가 "123"을 입력해도 문자열 "123"이므로, 숫자 계산을 위해선
// Integer.parseInt() 또는 Double.parseDouble()로 변환해야 합니다.
//
//4. "String의 double로의 다운캐스팅은 불가함. 용량이 다름. Integer가 특수한 거임."
//→ 판단: 틀렸거나 오해의 소지가 있음
//→ String과 Double은 상속 관계가 아니므로 캐스팅 자체가 불가능합니다.
// parseDouble()은 캐스팅이 아니라 "파싱(parsing)", 즉 문자열 분석 후 숫자로 변환하는 과정입니다.
// Integer도 특수한 게 아니라, 모든 wrapper 클래스가 parseXxx() 메서드를 제공합니다.
// 예: Integer.parseInt("123") → int 123
//     Double.parseDouble("3.14") → double 3.14
//
//5. "Double.parseDouble(). 생각해보면 Integer.parseInt()로 string을 int 변환하던가"
//→ 판단: 맞는 설명
//→ 정확한 연결입니다. parseXxx() 패턴은 모든 숫자형 wrapper에 공통적입니다.
// 현업에서는 사용자 입력, 파일 읽기, API 응답 파싱 시 자주 사용됩니다.
// NumberFormatException 처리도 함께 고려해야 합니다.
//
//6. "그러면 double의 객체는 Double인 거임? 이름 센스하고는."
//→ 판단: 맞는 설명
//→ 네, double의 wrapper 클래스는 Double입니다.
// 모든 기본형 wrapper는 첫 글자만 대문자로 바꾼 형태입니다.
// 예외는 int → Integer, char → Character 정도입니다.
// 자바 초기 설계 결정이라 지금 와서는 어색하지만 표준으로 굳어졌습니다.
//
//7. "다른 일반형 타입들도 저렇게 바꾸면 되나? Char.parseChar() 같은 것들이 있나?"
//→ 판단: 틀렸거나 오해의 소지가 있음
//→ Character에는 parseChar() 메서드가 없습니다.
// char는 한 글자이므로 String의 charAt(0)이나 toCharArray()[0]로 추출합니다.
// parseXxx()는 숫자형 wrapper(Integer, Double, Long, Float 등)에만 있습니다.
// Boolean.parseBoolean("true")는 예외적으로 존재합니다.
// 예: String s = "A"; char c = s.charAt(0); // 'A' 추출

