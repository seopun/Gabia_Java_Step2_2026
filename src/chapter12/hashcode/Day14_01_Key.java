//#hashCode재정의 #equals재정의 #논리적동등 #Day14
package chapter12.hashcode;

public class Day14_01_Key {

	//멤버변수
    public int number;
    public String name;
    
    //생성자
    public Day14_01_Key(int number) {
        this.number = number;
    }
    
    public Day14_01_Key(String name) {
        this.name = name;
    }
    
    /* [수업 흐름 2단계: hashCode 재정의]
     * Q: 이거 왜 함?
     * A: equals만 고치면 '논리적'으로는 같아지지만, 
     *    HashMap 같은 곳에서는 '해시값(주소 기반)'을 먼저 봐서 다른 놈 취급함.
     *    "문자를 똑같이 넣어도 해시가 다르면 다른 놈"이라는 문제 해결용!
     */
    @Override
    public int hashCode() {
        // return super.hashCode(); // <- 이거 쓰면 안 됨 (메모리 주소 반환)
        return number; // 내 번호를 ID로 쓰겠다! (번호 같으면 해시값도 통일)
    }

    /* [수업 흐름 1단계: equals 재정의]
     * Q: 이거 안 하면?
     * A: Object의 기본 equals는 '주소 비교(==)'만 함.
     *    new를 두 번 하면 무조건 주소가 다르니까 false 나옴.
     *    "번호(number)가 같으면 같은 열쇠로 쳐줘!"라고 가르치는 과정.
     * 
     * [equals 재정의 3단계 공식]
     */
    @Override
    public boolean equals(Object obj) {
        // 1단계: 신분 검사 (instanceof)
        // "너 Key 가문의 사람 맞니?" (안전벨트 역할)
        if (obj instanceof Day14_01_Key) {
            
            // 2단계: 형변환 (Downcasting)
            // "Object 껍데기 벗고 Key로서 대화하자"
            // (부모 타입으로는 자식의 number 변수를 못 건드니까)
            Day14_01_Key compareKey = (Day14_01_Key) obj; 
            
            // 3단계: 핵심 내용 비교
            // "내 번호(this.number)랑 네 번호(compareKey.number)가 같니?"
            if(this.number == compareKey.number) { 
                return true; // 같다!
            }
        }
        return false; // 다르다!
    }
    
    /* [제네릭(Generic) 예습]
     * - 정의: 타입을 미리 정하지 않고, 쓸 때 정하는 것 (<T>)
     * - 비유: '투명 상자'. 안에 뭐가 들었는지 밖에서 보임.
     * - 장점: 꺼낼 때마다 형변환 안 해도 됨.
     */

}
