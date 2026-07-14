import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 3단계에서 구현하고 4단계에서 작은 책임 단위로 리팩터링한 문자열 계산기.
 */
public class StringCalculator {

    private static final Pattern DEFAULT_DELIMITER = Pattern.compile("[,:]");
    private static final Pattern CUSTOM_DELIMITER_EXPRESSION =
            Pattern.compile("^//(.+?)\\n(.*)$", Pattern.DOTALL);

    /**
     * 전달받은 문자열 안의 숫자를 모두 더한다.
     *
     * @param expression 기본 또는 커스텀 구분자를 포함한 문자열
     * @return 분리한 숫자의 합. 빈 값은 0
     * @throws IllegalArgumentException 숫자가 아닌 값이나 음수가 포함된 경우
     */
    public static int add(String expression) {
        if (expression == null || expression.isBlank()) {
            return 0;
        }

        ParsedExpression parsedExpression = parseExpression(expression);
        return Arrays.stream(split(parsedExpression))
                .mapToInt(StringCalculator::parsePositiveNumber)
                .sum();
    }

    /**
     * 커스텀 구분자가 있으면 구분자와 계산할 숫자 영역을 분리한다.
     * 예: "//;\n1;2;3" -> 구분자 ";", 숫자 영역 "1;2;3"
     */
    private static ParsedExpression parseExpression(String expression) {
        if (!expression.startsWith("//")) {
            return new ParsedExpression(DEFAULT_DELIMITER, expression);
        }

        Matcher matcher = CUSTOM_DELIMITER_EXPRESSION.matcher(expression);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다.");
        }

        // Pattern.quote를 사용하면 *, | 같은 정규식 특수문자도 구분자로 쓸 수 있다.
        Pattern customDelimiter = Pattern.compile(Pattern.quote(matcher.group(1)));
        return new ParsedExpression(customDelimiter, matcher.group(2));
    }

    private static String[] split(ParsedExpression parsedExpression) {
        if (parsedExpression.numbers().isBlank()) {
            return new String[0];
        }

        // limit을 -1로 두어 "1,,2"의 빈 토큰도 버리지 않고 잘못된 입력으로 검사한다.
        return parsedExpression.delimiter().split(parsedExpression.numbers(), -1);
    }

    private static int parsePositiveNumber(String token) {
        try {
            int number = Integer.parseInt(token.trim());
            if (number < 0) {
                throw new IllegalArgumentException("음수는 사용할 수 없습니다: " + number);
            }
            return number;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + token, exception);
        }
    }

    /** 구분자와 실제 숫자 영역을 함께 전달하기 위한 작은 값 객체다. */
    private record ParsedExpression(Pattern delimiter, String numbers) {
    }
}
