//#
package chapter18.lambda;

@FunctionalInterface
public interface Day19_04_StringConcat {
	
	public void makeString(String x, String y);
	
}
// concat1.makeString(s1, s2);는 반환값이 없으니까 void