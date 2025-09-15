// 이 클래스가 exercise 라는 패키지(폴더)에 속해 있음을 나타냅니다.
package exercise;

// 메서드(함수)의 여러 사용 예시를 보여주는 클래스입니다.
public class MethodExamples {

    /**
     * 입력값(매개변수)과 출력값(반환값)이 각각 하나씩 있는 경우의 메서드입니다.
     * @param ch 유니코드 값으로 변환할 문자(char)
     * @return 문자에 해당하는 정수 유니코드 값
     */
    static int toUnicode(char ch) {
        // char 타입을 int 타입으로 형변환하면 해당 문자의 유니코드 값이 됩니다.
        return (int) ch;
    }

    /**
     * 입력값은 여러 개이고, 출력값은 하나인 경우의 메서드입니다.
     * (참고: Java 메서드는 항상 하나의 값 또는 객체만 반환할 수 있습니다.)
     * @param a 첫 번째 정수
     * @param b 두 번째 정수
     * @return (a + b) * 4 의 계산 결과
     */
    static int sumAndMultiplyFour(int a, int b) {
        // 두 수의 합에 4를 곱한 결과를 반환합니다.
        return (a + b) * 4;
    }

    /**
     * 입력값(인자)은 없고, 출력값은 있는 경우의 메서드입니다.
     * @return "Hello World!" 라는 고정된 문자열
     */
    static String sayHello() {
        return "Hello World!";
    }

    /**
     * 입력값은 있고, 출력값은 없는(void) 경우의 메서드입니다.
     * 이 메서드는 값을 반환하는 대신, 콘솔에 문자열을 출력하는 동작을 수행합니다.
     * @param str 콘솔에 출력할 문자열
     */
    static void printHello(String str) {
        // 전달받은 문자열을 포함하여 정해진 형식으로 콘솔에 출력합니다.
        System.out.printf("함수 안에서 실행합니다. %s\n", str);
    }

    /**
     * 입력값도 없고, 출력값도 없는(void) 경우의 메서드입니다.
     * 정해진 동작(콘솔에 "Hi" 출력)만을 수행합니다.
     */
    static void printHi() {
        System.out.println("Hi");
    }

    // Java 애플리케이션의 시작점인 main 메서드입니다.
    public static void main(String[] args) {

        // 1. 입력값과 출력값이 각각 하나인 메서드 호출 예시
        char ch = 'A'; // 'A'라는 문자
        // toUnicode 메서드에 'A'를 전달하여 반환된 유니코드 값(65)을 decode 변수에 저장합니다.
        int decode = toUnicode(ch);
        // 결과를 출력합니다. (출력: 65)
        System.out.println(decode);

        // 2. 입력값이 여러 개이고 출력값이 하나인 메서드 호출 예시
        int myInt1 = 10;
        int myInt2 = 5;
        // sumAndMultiplyFour 메서드에 10과 5를 전달하여 반환된 값((10+5)*4=60)을 result 변수에 저장합니다.
        int result = sumAndMultiplyFour(myInt1, myInt2);
        // 결과를 출력합니다. (출력: 60)
        System.out.println(result);

        // 3. 입력값은 없고 출력값은 있는 메서드 호출 예시
        // sayHello 메서드를 호출하여 반환된 문자열 "Hello World!"를 res 변수에 저장합니다.
        String res = sayHello();
        // 결과를 출력합니다. (출력: Hello World!)
        System.out.println(res);

        // 4. 입력값은 있고 출력값은 없는 메서드 호출 예시
        // printHello 메서드에 "printHello" 문자열을 전달하여 호출합니다.
        // 이 메서드는 반환값이 없으므로, 변수에 결과를 저장하지 않습니다.
        // (출력: 함수 안에서 실행합니다. printHello)
        printHello("printHello");

        // 5. 입력값도 없고 출력값도 없는 메서드 호출 예시
        // printHi 메서드를 호출합니다.
        // (출력: Hi)
        printHi();
    }
}
