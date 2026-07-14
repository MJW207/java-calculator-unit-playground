import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("문자열 계산기")
class StringCalculatorTest {

    @Nested
    @DisplayName("빈 입력")
    class EmptyExpressionTest {

        @ParameterizedTest(name = "[{index}] 입력값: {0}")
        @NullAndEmptySource
        @ValueSource(strings = {" ", "   "})
        @DisplayName("null 또는 빈 문자열은 0을 반환한다")
        void returnZeroForEmptyExpression(String expression) {
            int actual = StringCalculator.add(expression);

            assertThat(actual).isZero();
        }
    }

    @Nested
    @DisplayName("기본 구분자")
    class DefaultDelimiterTest {

        /** 같은 규칙의 입력/결과 조합은 매개변수 테스트 한 개로 표현할 수 있다. */
        @ParameterizedTest(name = "[{index}] {0}의 합은 {1}")
        @CsvSource(value = {
                "1       | 1",
                "1,2     | 3",
                "1,2,3   | 6",
                "1,2:3   | 6"
        }, delimiter = '|')
        @DisplayName("쉼표 또는 콜론으로 분리한 숫자를 더한다")
        void addNumbersSeparatedByDefaultDelimiter(String expression, int expected) {
            int actual = StringCalculator.add(expression);

            assertThat(actual).isEqualTo(expected);
        }
    }

    @Nested
    @DisplayName("커스텀 구분자")
    class CustomDelimiterTest {

        @Test
        @DisplayName("//와 줄바꿈 사이의 문자를 구분자로 사용한다")
        void addNumbersSeparatedByCustomDelimiter() {
            int actual = StringCalculator.add("//;\n1;2;3");

            assertThat(actual).isEqualTo(6);
        }

        @Test
        @DisplayName("정규식 특수문자도 커스텀 구분자로 사용할 수 있다")
        void useRegexCharacterAsCustomDelimiter() {
            int actual = StringCalculator.add("//.\n1.2.3");

            assertThat(actual).isEqualTo(6);
        }
    }

    @Nested
    @DisplayName("잘못된 입력")
    class InvalidExpressionTest {

        @ParameterizedTest(name = "[{index}] 잘못된 입력: {0}")
        @ValueSource(strings = {"-1,2", "1,a", "1,,2", "//;1;2"})
        @DisplayName("음수, 숫자가 아닌 값, 잘못된 형식은 예외를 발생시킨다")
        void throwExceptionForInvalidExpression(String expression) {
            assertThatThrownBy(() -> StringCalculator.add(expression))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("음수 예외에는 원인이 된 숫자가 표시된다")
        void includeNegativeNumberInExceptionMessage() {
            assertThatThrownBy(() -> StringCalculator.add("1,-2:3"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("-2");
        }
    }
}
