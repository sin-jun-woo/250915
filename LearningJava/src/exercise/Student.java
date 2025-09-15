// 이 클래스가 exercise 라는 패키지(폴더)에 속해 있음을 나타냅니다.
package exercise;

// 'Student' 라는 이름의 public 클래스를 정의합니다.
// public 이므로 다른 패키지에서도 이 클래스를 사용할 수 있습니다.
public class Student {

    // --- 속성 (멤버 변수 또는 필드) ---
    // 이 클래스의 객체가 가질 데이터들을 정의하는 부분입니다.

    String schoolName;      // 학교 이름을 저장하기 위한 String 타입의 변수
    int classYear;          // 학년을 저장하기 위한 int 타입의 변수
    int classroomNumbers;   // 반 번호를 저장하기 위한 int 타입의 변수
    int studentNumber;      // 학생 번호를 저장하기 위한 int 타입의 변수

    // 학생의 기본 정보를 저장하기 위한 변수들
    String name;    // 학생의 이름을 저장하기 위한 String 타입의 변수
    String gender;  // 학생의 성별을 저장하기 위한 String 타입의 변수

    // --- 행위 (메서드) ---
    // 이 클래스의 객체가 수행할 수 있는 동작(기능)을 정의하는 부분입니다.

    /**
     * 학생이 공부하는 행위를 표현하는 메서드입니다.
     * @param teacher 가르치는 선생님 객체
     * @param subjectName 배우는 과목의 이름
     */
    void study(Teacher teacher, String subjectName) {
        // 매개변수로 받은 teacher 객체에서 선생님의 이름을 가져옵니다.
        String teacherName = teacher.name;
        // 정해진 형식에 따라 "학생 : 저는 [선생님이름] 선생님에게 [과목명] 과목을 배웁니다" 라는 문장을 출력합니다.
        System.out.printf("학생 : 저는 %s 선생님에게 %s 과목을 배웁니다\n", teacherName, subjectName);
    }

    // --- 생성자 (Constructor) ---
    // 이 클래스의 객체를 생성할 때 호출되는 특별한 메서드입니다.
    // 주로 객체의 초기 상태(속성값)를 설정하는 데 사용됩니다.

    /**
     * 기본 생성자입니다.
     * 매개변수 없이 객체를 생성할 수 있게 해줍니다.
     * 이 경우, 멤버 변수들은 각 타입의 기본값(String은 null, int는 0)으로 초기화됩니다.
     */
    Student() {

    }

    /**
     * 이름과 성별을 받아 Student 객체를 생성하는 오버로딩된 생성자입니다.
     * @param pName 학생의 이름
     * @param pGender 학생의 성별
     */
    Student(String pName, String pGender) {
        // 매개변수로 받은 이름(pName)을 name 멤버 변수에 할당합니다.
        name = pName;
        // 매개변수로 받은 성별(pGender)을 gender 멤버 변수에 할당합니다.
        gender = pGender;
    }

    /**
     * 모든 정보를 받아 Student 객체를 생성하는 오버로딩된 생성자입니다.
     * @param pSchoolName 학교 이름
     * @param pClassYear 학년
     * @param pClassroomNumbers 반 번호
     * @param pStudentNumber 학생 번호
     * @param pName 학생 이름
     * @param pGender 학생 성별
     */
    Student(String pSchoolName, int pClassYear, int pClassroomNumbers, int pStudentNumber, String pName, String pGender) {
        // 매개변수로 받은 값들을 각각의 멤버 변수에 할당(초기화)합니다.
        schoolName = pSchoolName;
        classYear = pClassYear;
        classroomNumbers = pClassroomNumbers;
        studentNumber = pStudentNumber;
        name = pName;
        gender = pGender;
    }
}
