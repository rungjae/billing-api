package com.study.billing_api;

import org.junit.jupiter.api.Test;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.assertEquals;

class BillingControllerTest {

    // 테스트 대상: 스프링 없이 그냥 객체로 만들어서 메서드 직접 호출 (빠르고 간단)
    private final BillingController controller = new BillingController();

    @Test   // 이 메서드가 테스트라는 표시 → gradlew build 시 자동 실행
    void 기본료만_부과() {
        Map<String, Object> result = controller.calc(50, 0);  // 사용량 50 (무료 구간), 할인 0%
        assertEquals(15000, result.get("amount"));           // 기본료 15,000원만
        assertEquals(16500, result.get("total"));            // + 부가세 1,500원
    }

    @Test
    void 초과_사용량_과금() {
        Map<String, Object> result = controller.calc(150, 0); // 100 초과분 50 × 50원 = 2,500원
        assertEquals(17500, result.get("amount"));            // 15,000 + 2,500
        assertEquals(19250, result.get("total"));             // + 부가세 1,750원
    }

    @Test
    void 할인_적용() {
        Map<String, Object> result = controller.calc(150, 10); // 10% 할인
        assertEquals(1750, result.get("discount"));            // 17,500 × 10%
        assertEquals(17325, result.get("total"));              // (17,500 - 1,750) × 1.1
    }
}