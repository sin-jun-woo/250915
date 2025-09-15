// 이 클래스가 exercise 라는 패키지(폴더)에 속해 있음을 나타냅니다.
package exercise;

// 'Fish' 라는 이름의 public 클래스를 정의합니다.
public class Fish {

    // --- 속성 (멤버 변수 또는 필드) ---
    // 이 클래스의 객체가 가질 데이터들을 정의하는 부분입니다.

    String sex;   // 성별을 저장하기 위한 String 타입의 변수. 예: "Male", "Female"
    boolean havingPoison;   // 독의 유무를 저장하기 위한 boolean 타입의 변수. true(독이 있음), false(독이 없음)
    String startSpawningDate;   // 산란 시작 날짜를 저장하기 위한 String 타입의 변수
    String endSpawningDate;    // 산란 종료 날짜를 저장하기 위한 String 타입의 변수
    String leavingSea;  // 사는 바다(서식지)를 저장하기 위한 String 타입의 변수

    // --- 행위 (메서드) ---
    // 이 클래스의 객체가 수행할 수 있는 동작(기능)을 정의하는 부분입니다.

    /**
     * 먹는 행위를 표현하는 메서드입니다.
     * @param food 먹이의 종류를 나타내는 문자열
     */
    void eat(String food) {
        // "나, 물고기는 [food]를 먹고 있습니다." 라는 문장을 형식에 맞춰 출력합니다.
        System.out.printf("나, 물고기는 %s를 먹고 있습니다.\n", food);
    }

    /**
     * 수영하는 행위를 표현하는 메서드입니다.
     * @param meter 수영한 거리를 나타내는 정수
     */
    void swim(int meter) {
        // "나는 헤엄칩니다. 미터 : [meter]" 라는 문장을 출력합니다.
        System.out.println("나는 헤엄칩니다. 미터 : " + meter);
    }

    /**
     * 다른 물고기와 무리 짓는 행위를 표현하는 메서드입니다.
     * @param otherfish 함께 무리 지을 다른 Fish 객체
     */
    void makeCrowd(Fish otherfish) {
        // "나는 다른 물고기와 무리짓습니다." 라는 문장을 출력합니다.
        System.out.println("나는 다른 물고기와 무리짓습니다.");
    }

    /**
     * 자는 행위를 표현하는 메서드입니다.
     * 현재는 아무런 동작도 정의되어 있지 않습니다 (내용이 비어 있음).
     */
    void sleep(){}


}
