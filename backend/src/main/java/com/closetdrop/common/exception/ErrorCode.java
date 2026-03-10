package com.closetdrop.common.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ErrorCode {

    // Common
    INVALID_INPUT(HttpStatus.BAD_REQUEST, "잘못된 입력입니다."),
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "서버 내부 오류가 발생했습니다."),
    UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "인증이 필요합니다."),
    FORBIDDEN(HttpStatus.FORBIDDEN, "접근 권한이 없습니다."),

    // Member
    MEMBER_NOT_FOUND(HttpStatus.NOT_FOUND, "회원을 찾을 수 없습니다."),
    DUPLICATE_EMAIL(HttpStatus.CONFLICT, "이미 사용 중인 이메일입니다."),

    // Product
    PRODUCT_NOT_FOUND(HttpStatus.NOT_FOUND, "상품을 찾을 수 없습니다."),

    // OpenSale
    SALE_NOT_ACTIVE(HttpStatus.BAD_REQUEST, "현재 진행 중인 세일이 아닙니다."),
    STOCK_EXHAUSTED(HttpStatus.CONFLICT, "재고가 소진되었습니다."),
    DUPLICATE_PURCHASE(HttpStatus.CONFLICT, "이미 구매한 상품입니다."),

    // Order
    ORDER_NOT_FOUND(HttpStatus.NOT_FOUND, "주문을 찾을 수 없습니다."),

    // Payment
    PAYMENT_FAILED(HttpStatus.BAD_GATEWAY, "결제 처리에 실패했습니다.");

    private final HttpStatus status;
    private final String message;
}
