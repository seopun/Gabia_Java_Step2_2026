//#
package chapter18.lambda;

public class Day19_04_StringConCatImple implements Day19_04_StringConcat{

	@Override
	public void makeString(String x, String y) {

		System.out.println(x+", "+y);
	}
	

}
// 아, 인터페이스로는 인터페이스 상속 못 받지? 바보 짓하고 있었네.