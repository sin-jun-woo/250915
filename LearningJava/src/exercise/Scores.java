// 이 클래스가 exercise 라는 패키지(폴더)에 속해 있음을 나타냅니다.
package exercise;

// 'Scores' 라는 이름의 public 클래스를 정의합니다.
public class Scores {
    // Java 애플리케이션의 시작점인 main 메서드입니다.
    public static void main(String[] args) {
        // A 학급 학생들의 점수를 각각의 정수 변수에 저장합니다.
        int studentAClass1 = 50;
        int studentAClass2 = 30;
        int studentAClass3 = 45;

        // B 학급 학생들의 점수를 각각의 정수 변수에 저장합니다.
        int studentBClass1 = 60;
        int studentBClass2 = 65;
        int studentBClass3 = 66;

        // 주석 처리된 부분: 함수를 사용하지 않고 평균을 계산하는 방법입니다.
        // Average(함수 사용 X)
//        int sumAClass = studentAClass1 + studentAClass2 + studentAClass3;
//        double averageAClass = sumAClass / (double) 3;
//
//        int sumBClass = studentBClass1 + studentBClass2 + studentBClass3;
//        double averageBClass = sumBClass / (double) 3;

        // 함수를 사용하여 평균을 계산하는 방법입니다.
        // Average(함수 사용 O)
        
        // calculateAverage 함수를 호출하여 A 학급의 평균 점수를 계산하고, 결과를 averageAClass 변수에 저장합니다.
        double averageAClass = calculateAverage(studentAClass1, studentAClass2, studentAClass3);

        // calculateAverage 함수를 호출하여 B 학급의 평균 점수를 계산하고, 결과를 averageBClass 변수에 저장합니다.
        double averageBClass = calculateAverage(studentBClass1, studentBClass2, studentBClass3);

        // 계산된 두 학급의 평균 점수를 형식에 맞춰 소수점 둘째 자리까지 출력합니다.
        System.out.printf("A 학급의 평균 점수는 %.2f, B 학급의 평균 점수는 %.2f\n", averageAClass, averageBClass);
    }

    /**
     * 세 학생의 점수를 입력받아 평균을 계산하여 반환하는 정적(static) 메서드입니다.
     * @param studentScore1 첫 번째 학생 점수
     * @param studentScore2 두 번째 학생 점수
     * @param studentScore3 세 번째 학생 점수
     * @return 세 점수의 평균값 (double 타입)
     */
    static double calculateAverage(int studentScore1, int studentScore2, int studentScore3) {
        // 세 점수의 합을 계산하여 sum 변수에 저장합니다.
        int sum = studentScore1 + studentScore2 + studentScore3;
        // 합계를 3.0으로 나누어 평균을 계산합니다. (정수 나눗셈이 아닌 실수 나눗셈을 위해 3을 double로 형변환)
        return sum / (double) 3;
    }
}
