//#SimpleDateFormat #Date
package chapter12.string;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Day14_04_DateMain {

    public static void main(String[] args) {
        
        Date now = new Date();
        System.out.println(now);
        String strNow1=now.toString();
        System.out.println("------------Date------------");
        System.out.println(strNow1);
        
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy년 MM월 dd일 hh시 mm분 ss초");
        String strNow2 = sdf.format(now);
        System.out.println("------------SimpleDate------------");
        System.out.println(strNow2);
                
    }
}

// import 어떻게 삽입?
// -> Ctrl + Shift + O를 누르면 필요한 import문을 자동으로 추가해줍니다.
//    Date처럼 같은 이름의 클래스가 여러 개 있을 때(java.util.Date, java.sql.Date)는
//    선택 팝업이 뜨는데, java.util.Date를 선택하면 됩니다.

// SimpleDateFormat이란?
// -> 날짜(Date 객체)를 원하는 형식의 문자열로 변환하는 클래스입니다.
//    format() 메서드에 Date 객체를 넣으면 지정한 패턴대로 문자열을 만들어줍니다.
//    주요 패턴:
//    yyyy = 년도 4자리
//    MM = 월 (01~12)
//    dd = 일 (01~31)
//    HH = 시간 24시간제 (00~23)
//    hh = 시간 12시간제 (01~12)
//    mm = 분 (00~59)
//    ss = 초 (00~59)

// 내일 배울 내용:
// -> 제네릭(Generics)과 컬렉션(Collection) 프레임워크
//    ArrayList, HashMap 같은 자료구조를 배웁니다.
//    오토박싱/언박싱 개념이 필수로 쓰입니다.
//    equals()를 제대로 이해하면 컬렉션에서 객체 비교할 때 하드코딩이 줄어듭니다.
