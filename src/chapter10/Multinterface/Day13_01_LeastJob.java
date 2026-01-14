//#최소업무량 #효율적배분 #Day13
package chapter10.Multinterface;

// Least Job: 쉬고 있거나 대기가 적은 상담원에게 우선
public class Day13_01_LeastJob implements Day13_01_Scheduler {

	@Override
	public void getNextCall() {
		System.out.println("상담 전화를 순서대로 대기열에서 가져옵니다.");
	}

	@Override
	public void sendCallToAgent() {
		System.out.println("현재 상담업무가 없거나 상담대기 시간이 가장 작은 상담원에게 배분합니다.");
	}

}
