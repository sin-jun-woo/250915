package mission;

import java.util.Arrays;

// Mission 클래스 정의
public class Mission {
    // Java 애플리케이션의 시작점인 main 메서드
    public static void main(String[] args){
        // 테스트 케이스 1: 길이가 6인 배열
        int[] arr1 = {1, 2, 3, 4, 5, 6};
        // extendArrayAsPowerOfTwo 메서드를 호출하여 배열 길이를 2의 거듭제곱(8)으로 만듭니다.
        int[] result1 = extendArrayAsPowerOfTwo(arr1);
        // 결과를 출력합니다. 예상 출력: [1, 2, 3, 4, 5, 6, 0, 0]
        System.out.println(Arrays.toString(result1));

        // 테스트 케이스 2: 길이가 4인 배열 (이미 2의 거듭제곱)
        int[] arr2 = {58, 172, 746, 89};
        // 메서드를 호출하면, 길이가 이미 2의 거듭제곱이므로 원본 배열이 그대로 반환됩니다.
        int[] result2 = extendArrayAsPowerOfTwo(arr2);
        // 결과를 출력합니다. 예상 출력: [58, 172, 746, 89]
        System.out.println(Arrays.toString(result2));

        // 테스트 케이스 3: 길이가 3인 배열
        int[] arr3 = {9, 8, 7};
        // 메서드를 호출하여 배열 길이를 2의 거듭제곱(4)으로 만듭니다.
        int[] result3 = extendArrayAsPowerOfTwo(arr3);
        // 결과를 출력합니다. 예상 출력: [9, 8, 7, 0]
        System.out.println(Arrays.toString(result3));

        // 테스트 케이스 4: 길이가 25인 배열
        int[] arr4 = {11, 22, 33, 44, 55, 66, 77, 88,99, 1111,2222,333, 4444, 2222,333, 4444 ,2222,333, 4444, 2222,333, 4444, 2222,333, 4444};
        // 메서드를 호출하여 배열 길이를 2의 거듭제곱(32)으로 만듭니다.
        int[] result4 = extendArrayAsPowerOfTwo(arr4);
        // 결과를 출력합니다. 
        // 참고: 코드에 있던 주석의 예상 결과는 잘못되었습니다. 실제로는 길이가 32인 배열이 생성되고, 25개의 원본 요소 뒤에 7개의 0이 채워집니다.
        System.out.println(Arrays.toString(result4));

    }

    /**
     * 주어진 정수 배열의 길이를 2의 거듭제곱이 되도록 늘리는 메서드.
     * 만약 배열의 길이가 이미 2의 거듭제곱이라면, 원본 배열을 그대로 반환합니다.
     * 그렇지 않다면, 원래 길이보다 크거나 같은 가장 작은 2의 거듭제곱 길이를 가진 새 배열을 생성하고,
     * 남는 공간은 0으로 채웁니다.
     * @param arr 길이를 조정할 정수 배열
     * @return 길이가 2의 거듭제곱으로 조정된 새 배열 또는 원본 배열
     */
    public static int[] extendArrayAsPowerOfTwo(int[] arr) {
        // 입력받은 배열의 길이를 변수 length에 저장합니다.
        int length = arr.length;

        // 비트 연산을 사용하여 배열의 길이가 2의 정수 거듭제곱인지 확인합니다.
        // (예: 4(100) & 3(011) = 0, 8(1000) & 7(0111) = 0)
        // 2의 거듭제곱인 수는 이진수로 표현했을 때 1이 하나만 존재하기 때문에 이 조건이 성립합니다.
        if ((length & (length - 1)) == 0) {
            // 길이가 이미 2의 거듭제곱이라면, 원본 배열을 그대로 반환합니다.
            return arr;
        }

        // 목표로 할 배열의 길이를 계산합니다. (원본 배열 길이보다 큰 가장 작은 2의 거듭제곱)
        int targetLength = 1;
        // targetLength가 원본 배열 길이(length)보다 작을 동안 계속 2를 곱합니다.
        while (targetLength < length) {
            targetLength *= 2;
        }
        // 예: length가 6이면, targetLength는 1 -> 2 -> 4 -> 8 이 되어 8이 됩니다.

        // targetLength만큼의 크기를 가진 새로운 정수 배열 result를 생성합니다.
        // Java에서 정수 배열은 생성 시 모든 요소가 0으로 자동 초기화됩니다.
        int[] result = new int[targetLength];
        
        // 원본 배열(arr)의 요소들을 새로운 배열(result)로 복사합니다.
        for(int i=0; i < length; i++){
            result[i] = arr[i];
        }
        // 이 반복문이 끝나면 result 배열은 [arr[0], arr[1], ..., 0, 0, ...] 형태가 됩니다.

        // 최종적으로 완성된 배열을 반환합니다.
        return result;
    }
}
