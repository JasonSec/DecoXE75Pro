package org.bouncycastle.oer.its;

import java.math.BigInteger;
import org.bouncycastle.asn1.k;

public class a2 extends k {

    /* renamed from: e  reason: collision with root package name */
    public static a2 f100578e = new a2(0);

    public a2(int i10) {
        super(i10);
        if (i10 != 0) {
            throw new IllegalArgumentException("ordinal can only be zero");
        }
    }

    public static a2 f0(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof a2) {
            return (a2) obj;
        }
        BigInteger b02 = k.Z(obj).b0();
        if (b02.intValue() == 0) {
            return f100578e;
        }
        throw new IllegalArgumentException("unaccounted enum value " + b02);
    }
}
