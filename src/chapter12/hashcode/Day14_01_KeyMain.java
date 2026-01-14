//#객체비교실습 #논리적동등성확인 #Day14
package chapter12.hashcode;

public class Day14_01_KeyMain {

    public static void main(String[] args) {

         Day14_01_Key hashkey1 = new Day14_01_Key(1);
         Day14_01_Key hashkey2 = new Day14_01_Key(1);
         Day14_01_Key hashkey3 = new Day14_01_Key("김자바");
         Day14_01_Key hashkey4 = new Day14_01_Key("김자바");
         
         // 1. 물리적 주소 출력 (hashCode)
         // 재정의 전: 16진수 주소값 (서로 다름)
         // 재정의 후: hashkey1, 2는 '1' 출력 (number가 1이니까)
         System.out.println("k1 hashCode: " + hashkey1.hashCode());
         System.out.println("k2 hashCode: " + hashkey2.hashCode());

         // 2. int number 비교 (equals)
         // 재정의 덕분에 "내용(number)이 같으면 true"가 됨
         if(hashkey1.equals(hashkey2)) {
             System.out.println("k1, k2: True (같은 열쇠 취급)");
         } else {
             System.out.println("k1, k2: False");
         }
         
         // 3. String name 비교
         // 주의! name에 대한 hashCode/equals 처리는 Key 클래스에 안 했음! (number만 했음)
         // 그래서 얘는 여전히 "주소 비교"가 됨 -> False 나올 확률 높음
         if(hashkey3.equals(hashkey4)) {
             System.out.println("k3, k4: True");
         } else {
             System.out.println("k3, k4: False (name에 대한 처리가 없어서)");
         }
         
    }//main
    

}
