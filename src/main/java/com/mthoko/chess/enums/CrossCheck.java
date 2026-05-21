package com.mthoko.chess.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.data.geo.Point;

@Getter
@AllArgsConstructor
public enum CrossCheck {
    TRAFFIC_REGISTER_NO(new Point(205, 485)),
    RSA_ID(new Point(261, 485)),
    FOREIGN_ID(new Point(307, 485)),
    PROXY_TRAFFIC_REGISTER_NO(new Point(234, 308)),
    PROXY_RSA_ID(new Point(293, 308)),
    PROXY_FOREIGN_ID(new Point(345, 308)),
    BUSINESS_REGISTER_NO(new Point(370, 485));

    private final Point point;
}
