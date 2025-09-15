// 이 클래스가 exercise 라는 패키지(폴더)에 속해 있음을 나타냅니다.
package exercise;

// 클래스의 인스턴스(객체) 생성 및 사용을 테스트하는 클래스입니다.
public class InstanceTest {

    // Java 애플리케이션의 시작점인 main 메서드입니다.
    public static void main(String[] args) {

        // --- 첫 번째 학생 객체 생성 ---
        // Student 클래스의 오버로딩된 생성자(모든 정보를 받는 생성자)를 사용하여 student1 객체를 생성하고 초기화합니다.
        Student student1 = new Student("school", 1, 3, 20, "Bob", "Male");

        // 주석 처리된 부분: 기본 생성자로 객체를 만들었을 때의 기본값을 확인하기 위한 코드입니다.
        // String의 기본값은 null, int의 기본값은 0이 출력됩니다.
//        System.out.println(student1.name);
//        System.out.println(student1.gender);
//        System.out.println(student1.studentNumber);

        // student1 객체의 이름, 성별, 학생 번호를 출력합니다.
        // 생성자에서 설정한 값("Bob", "Male", 20)이 출력됩니다.
        System.out.println(student1.name);
        System.out.println(student1.gender);
        System.out.println(student1.studentNumber);

        // --- 두 번째 학생 객체 생성 ---
        // Student 클래스의 기본 생성자(매개변수가 없는 생성자)를 사용하여 student2 객체를 생성합니다.
        Student student2 = new Student();
        // 객체 생성 후, 각 속성(멤버 변수)에 직접 값을 할당합니다.
        student2.name = "Alice";
        student2.gender = "Female";
        student2.schoolName = "school";
        student2.classYear = 1;
        student2.classroomNumbers = 3;
        student2.studentNumber = 15;

        // student2 객체의 이름, 성별, 학생 번호를 출력합니다.
        // 위에서 직접 할당한 값("Alice", "Female", 15)이 출력됩니다.
        System.out.println(student2.name);
        System.out.println(student2.gender);
        System.out.println(student2.studentNumber);

        // --- 세 번째 학생 객체 생성 ---
        // 기본 생성자로 student3 객체를 생성합니다.
        Student student3 = new Student();
        // name 속성에 아무런 값도 할당하지 않았으므로, String의 기본값인 null이 출력됩니다.
        System.out.println(student3.name);

        // --- 네 번째 학생 객체 생성 ---
        // 기본 생성자로 student4 객체를 생성만 하고 아무 작업도 하지 않습니다.
        Student student4 = new Student();

        // --- 선생님 객체 생성 ---
        // Teacher 클래스의 오버로딩된 생성자를 사용하여 teacher 객체를 생성하고 초기화합니다.
        // 이 생성자는 내부적으로 Subject 객체까지 생성하여 할당해줍니다.
        Teacher teacher = new Teacher("Tom", "Female", "Korean", "AB001");
        
        // 주석 처리된 부분: 생성자 오버로딩을 사용하기 전의 코드입니다.
        // 객체를 생성한 후 각 속성에 일일이 값을 할당해야 했습니다.
//        teacher.name = "Tom";
//        teacher.gender = "Female";
//        teacher.schoolName = "school";

        // 주석 처리된 부분: 기본 생성자로 객체를 만들었을 때의 기본값을 확인하기 위한 코드입니다.
        // name과 subject 모두 객체 타입이므로 기본값은 null이 됩니다.
//        System.out.println(teacher.name);
//        System.out.println(teacher.subject);

        // 주석 처리된 부분: Teacher 생성자가 Subject를 자동으로 만들지 않을 경우,
        // 별도로 Subject 객체를 생성하고, 그 객체를 teacher의 subject 속성에 직접 연결해주어야 했습니다.
//        Subject korean = new Subject();
//        korean.subjectName = "Korean";
//        korean.subjectCode = "AB001";
//
//        teacher.subject = korean;

        // teacher 객체의 이름과 성별을 출력합니다.
        System.out.println(teacher.name);
        System.out.println(teacher.gender);
        // teacher 객체가 가지고 있는 subject 객체의 과목명과 과목 코드를 출력합니다.
        // 이처럼 객체 내부의 다른 객체의 속성에 접근할 수 있습니다 (teacher.subject.subjectName).
        System.out.println(teacher.subject.subjectName);
        System.out.println(teacher.subject.subjectCode);
    }
}
