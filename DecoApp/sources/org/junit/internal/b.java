package org.junit.internal;

import java.lang.reflect.Array;
import java.util.Arrays;
import org.junit.a;

public abstract class b {
    private int b(Object obj, Object obj2, String str) {
        if (obj == null) {
            a.d0(str + "expected array was null");
        }
        if (obj2 == null) {
            a.d0(str + "actual array was null");
        }
        int length = Array.getLength(obj2);
        int length2 = Array.getLength(obj);
        if (length != length2) {
            a.d0(str + "array lengths differed, expected.length=" + length2 + " actual.length=" + length);
        }
        return length2;
    }

    private boolean d(Object obj) {
        return obj != null && obj.getClass().isArray();
    }

    public void a(String str, Object obj, Object obj2) throws ArrayComparisonFailure {
        String str2;
        if (obj != obj2) {
            if (!Arrays.deepEquals(new Object[]{obj}, new Object[]{obj2})) {
                if (str == null) {
                    str2 = "";
                } else {
                    str2 = str + kl.a.f87086c;
                }
                int b10 = b(obj, obj2, str2);
                for (int i10 = 0; i10 < b10; i10++) {
                    Object obj3 = Array.get(obj, i10);
                    Object obj4 = Array.get(obj2, i10);
                    if (!d(obj3) || !d(obj4)) {
                        try {
                            c(obj3, obj4);
                        } catch (AssertionError e10) {
                            throw new ArrayComparisonFailure(str2, e10, i10);
                        }
                    } else {
                        try {
                            a(str, obj3, obj4);
                        } catch (ArrayComparisonFailure e11) {
                            e11.addDimension(i10);
                            throw e11;
                        }
                    }
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public abstract void c(Object obj, Object obj2);
}
