package hc;

import java.math.BigDecimal;

public class b {
    public static String a(float f10) {
        return new BigDecimal((double) f10).setScale(1, 5).toString();
    }
}
