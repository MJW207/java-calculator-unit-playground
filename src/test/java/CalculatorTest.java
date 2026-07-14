import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@DisplayName("초간단 계산기")
class CalculatorTest {

    /**
     * 2단계: JUnit5로 기능별 테스트를 자동화한다.
     * 4단계: 결과 검증은 AssertJ의 assertThat으로 리팩터링한다.
     */
    @Nested
    @DisplayName("사칙연산")
    class ArithmeticTest {

        @Test
        @DisplayName("두 수를 더한다")
        void addTwoNumbers() {
            // given: 테스트에 필요한 입력을 준비한다.
            int left = 2;
            int right = 3;

            // when: 검증하려는 기능을 한 번 실행한다.
            int actual = Calculator.add(left, right);

            // then: 실제 결과가 예상 결과와 같은지 확인한다.
            assertThat(actual).isEqualTo(5);
        }

        @Test
        @DisplayName("왼쪽 수에서 오른쪽 수를 뺀다")
        void subtractTwoNumbers() {
            int actual = Calculator.subtract(5, 3);

            assertThat(actual).isEqualTo(2);
        }

        @Test
        @DisplayName("두 수를 곱한다")
        void multiplyTwoNumbers() {
            int actual = Calculator.multiply(4, 3);

            assertThat(actual).isEqualTo(12);
        }

        @Test
        @DisplayName("왼쪽 수를 오른쪽 수로 나눈다")
        void divideTwoNumbers() {
            int actual = Calculator.divide(10, 2);

            assertThat(actual).isEqualTo(5);
        }

        @Test
        @DisplayName("0으로 나누면 예외가 발생한다")
        void throwExceptionWhenDividingByZero() {
            // 예외 테스트는 실행할 코드를 람다로 감싼다.
            assertThatThrownBy(() -> Calculator.divide(10, 0))
                    .isInstanceOf(ArithmeticException.class)
                    .hasMessage("/ by zero");
        }
    }
}
