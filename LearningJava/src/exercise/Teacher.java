// 이 클래스가 exercise 라는 패키지(폴더)에 속해 있음을 나타냅니다.
package exercise;

// 'Teacher' 라는 이름의 public 클래스를 정의합니다.
// public 이므로 다른 패키지에서도 이 클래스를 사용할 수 있습니다.
public class Teacher {

    // --- 속성 (멤버 변수 또는 필드) ---
    // 이 클래스의 객체가 가질 데이터들을 정의하는 부분입니다.

    // 선생님이 소속된 학교의 이름을 저장하기 위한 String 타입의 변수입니다.
    String schoolName;

    // 선생님이 담당하는 과목 정보를 저장하기 위한 변수입니다.
    // 'Subject'는 별도로 정의된 클래스이며, 과목명과 과목 코드를 가집니다.
    Subject subject;

    // 선생님의 이름을 저장하기 위한 String 타입의 변수입니다.
    String name;
    // 선생님의 성별을 저장하기 위한 String 타입의 변수입니다.
    String gender;

    // --- 행위 (메서드) ---
    // 이 클래스의 객체가 수행할 수 있는 동작(기능)을 정의하는 부분입니다.

    /**
     * 학생을 가르치는 행위를 표현하는 메서드입니다.
     * @param student 가르칠 학생 객체
     * @param subjectName 가르칠 과목의 이름
     */
    void teach(Student student, String subjectName) {
        // 매개변수로 받은 student 객체에서 학생의 이름을 가져옵니다.
        String studentName = student.name;
        // 정해진 형식에 따라 "선생 : [학생이름] 학생에게 [과목명] 과목을 가르치고 있습니다." 라는 문장을 출력합니다.
        System.out.printf("선생 : %s 학생에게 %s 과목을 가르치고 있습니다.\n", studentName, subjectName);
    }


    // --- 생성자 (Constructor) ---
    // 이 클래스의 객체를 생성할 때 호출되는 특별한 메서드입니다.
    // 주로 객체의 초기 상태를 설정하는 데 사용됩니다.

    /**
     * 기본 생성자입니다.
     * 매개변수 없이 객체를 생성할 수 있게 해줍니다.
     * 이 경우, 멤버 변수들은 각 타입의 기본값(String, Subject는 null)으로 초기화됩니다.
     */
    Teacher() {

    }

    /**
     * 여러 정보를 받아 Teacher 객체를 생성하는 오버로딩된 생성자입니다.
     * @param pName 선생님의 이름
     * @param pGender 선생님의 성별
     * @param pSubjectName 담당 과목의 이름
     * @param pSubjectCode 담당 과목의 코드
     */
    Teacher(String pName, String pGender, String pSubjectName, String pSubjectCode) {
        // 매개변수로 받은 이름(pName)을 name 멤버 변수에 할당합니다.
        name = pName;
        // 매개변수로 받은 성별(pGender)을 gender 멤버 변수에 할당합니다.
        gender = pGender;

        // 새로운 Subject 객체를 생성합니다.
        Subject newSubject = new Subject();
        // 매개변수로 받은 과목명(pSubjectName)을 newSubject 객체의 subjectName에 할당합니다.
        newSubject.subjectName = pSubjectName;
        // 매개변수로 받은 과목코드(pSubjectCode)를 newSubject 객체의 subjectCode에 할당합니다.
        newSubject.subjectCode = pSubjectCode;

        // 위에서 완성된 newSubject 객체를 이 Teacher 객체의 subject 멤버 변수에 할당합니다.
        subject = newSubject;
    }
}
