package chapter08;

public class Day12_11_Example01 {

	// Example클래스를 만들고
	// getResult()함수를 정의하세요. 반환형은 정수.
	// 인자 두개(n1, n2)를 받고 -1로 리턴하게 만듭니다.
	
	/*
	 * [멤버 변수 선언 불필요]
	 * 단순히 매개변수로 값을 받아서 계산만 하고 끝내는 기능이라면,
	 * 굳이 클래스 전체가 기억해야 할 '필드(멤버 변수)'를 만들 필요가 없음.
	 * (지역 변수로 해결 가능하므로 메모리 절약)
	 */
	// int n1;
	// int n2;
	
	
	public int getResult(int n1, int n2) {
		//this.n1 = n1;
		//this.n2 = n2;
		return -1;
	}
	// 관례: return 값이 0이면 그 자체로 완결된 코드로 취급.
	
	// CalPlus클래스를 만들어 Example클래스를 상속받으세요.
	// 오버라이딩을 이용하여 Example의 getResult()함수를
	// 인자로 받은 n1과 n2를 더해주는 함수로 만듭니다.
	// 물론 리턴값도 -1이면 안되겠죠??

	// CalMinus클래스를 만들어 Example클래스를 상속받으세요.
	// 오버라이딩을 이용하여 Example의 getResult()함수를
	// 인자로 받은 n1과 n2를 빼주는 함수로 만듭니다.

	// Main에서 실행하여 아래와 같은 결과가 나오면 성공
	// CalPlus : 30
	// CalMinus : 10

}
