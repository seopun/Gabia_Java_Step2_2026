//#Scheduler인터페이스 #콜센터시스템 #Day13
package chapter10.Multinterface;

// 콜센터 스케줄러 시스템 - 전화 배분 방식 정의
public interface Day13_01_Scheduler {

	// 대기열에서 다음 고객 콜 가져오기
	public void getNextCall();

	// 상담원에게 콜 전달
	public void sendCallToAgent();

}
