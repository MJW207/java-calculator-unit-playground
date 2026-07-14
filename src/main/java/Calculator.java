/**
 * 1단계: 두 정수를 받아 사칙연산을 수행하는 초간단 계산기.
 *
 * <p>교육 페이지의 요구사항에 따라 실행용 main 메서드는 만들지 않는다.
 * 계산 결과는 테스트 코드에서 각 메서드를 직접 호출해 검증한다.</p>
 */
public class Calculator {

    public static int add(int left, int right) {
        return left + right;
    }

    public static int subtract(int left, int right) {
        return left - right;
    }

    public static int multiply(int left, int right) {
        return left * right;
    }

    public static int divide(int left, int right) {
        // 0으로 나누면 Java가 ArithmeticException을 발생시킨다.
        return left / right;
    }
}
