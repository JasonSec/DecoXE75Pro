package gn;

import org.bouncycastle.asn1.t;

public class w extends t {

    /* renamed from: f  reason: collision with root package name */
    public static final w f87761f = new w(0);

    /* renamed from: g  reason: collision with root package name */
    public static final w f87762g = new w(1);

    private w(int i10) {
        super((long) i10);
    }

    public static w n0(int i10) {
        if (i10 == 0) {
            return f87761f;
        }
        if (i10 == 1) {
            return f87762g;
        }
        throw new IllegalArgumentException("unknown value: " + i10);
    }
}
