# java-calculator

계산기 미션 저장소

## 구현 단계

1. `Calculator`에 두 정수를 받는 사칙연산 메서드 4개를 구현한다.
2. JUnit5 테스트로 각 연산이 예상대로 동작하는지 자동 검증한다.
3. 기본/커스텀 구분자를 지원하고 잘못된 입력을 거부하는 `StringCalculator`를 구현한다.
4. 구현을 작은 메서드로 리팩터링하고 테스트 검증문을 AssertJ로 변경한다.

교육 페이지의 요구사항에 따라 `main` 메서드는 만들지 않았다.

## 테스트 케이스를 만드는 방법

테스트 하나는 원칙적으로 동작 하나만 설명한다.

1. `given`: 입력과 객체를 준비한다.
2. `when`: 검증할 기능을 실행한다.
3. `then`: 실제 결과를 AssertJ로 검증한다.

같은 동작을 여러 입력으로 확인할 때는 `@ParameterizedTest`를 사용한다.
정상 결과는 `assertThat`, 예외는 `assertThatThrownBy`로 검증한다.

```bash
./gradlew test
```
