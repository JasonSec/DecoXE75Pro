package org.bouncycastle.oer.its;

import java.math.BigInteger;
import org.bouncycastle.asn1.k;

public class h extends k {

    /* renamed from: e  reason: collision with root package name */
    public static final h f100684e = new h(0);

    /* renamed from: f  reason: collision with root package name */
    public static final h f100685f = new h(1);

    protected h(int i10) {
        super(i10);
    }

    public static h f0(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        BigInteger b02 = k.Z(obj).b0();
        int intValue = b02.intValue();
        if (intValue == 0) {
            return f100684e;
        }
        if (intValue == 1) {
            return f100685f;
        }
        throw new IllegalArgumentException("unaccounted enum value " + b02);
    }
}
