//#라운드로빈 #순서대로배분 #Day13
package chapter10.Multinterface;

// Round Robin: 돌아가면서 한 명씩 순서대로
public class Day13_01_RoundRobin implements Day13_01_Scheduler {

	@Override
	public void getNextCall() {
		System.out.println("상담 전화를 순서대로 대기열에서 가져옵니다.");
	}

	@Override
	public void sendCallToAgent() {
		System.out.println("다음순서 상담원에게 배분합니다.");
	}

}
