package org.bouncycastle.pqc.crypto.lms;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.y;

public class LMSigParameters {

    /* renamed from: e  reason: collision with root package name */
    public static final LMSigParameters f101436e;

    /* renamed from: f  reason: collision with root package name */
    public static final LMSigParameters f101437f;

    /* renamed from: g  reason: collision with root package name */
    public static final LMSigParameters f101438g;

    /* renamed from: h  reason: collision with root package name */
    public static final LMSigParameters f101439h;

    /* renamed from: i  reason: collision with root package name */
    public static final LMSigParameters f101440i;

    /* renamed from: j  reason: collision with root package name */
    private static Map<Object, LMSigParameters> f101441j = new HashMap<Object, LMSigParameters>() {
        {
            LMSigParameters lMSigParameters = LMSigParameters.f101436e;
            put(Integer.valueOf(lMSigParameters.f101442a), lMSigParameters);
            LMSigParameters lMSigParameters2 = LMSigParameters.f101437f;
            put(Integer.valueOf(lMSigParameters2.f101442a), lMSigParameters2);
            LMSigParameters lMSigParameters3 = LMSigParameters.f101438g;
            put(Integer.valueOf(lMSigParameters3.f101442a), lMSigParameters3);
            LMSigParameters lMSigParameters4 = LMSigParameters.f101439h;
            put(Integer.valueOf(lMSigParameters4.f101442a), lMSigParameters4);
            LMSigParameters lMSigParameters5 = LMSigParameters.f101440i;
            put(Integer.valueOf(lMSigParameters5.f101442a), lMSigParameters5);
        }
    };
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final int f101442a;

    /* renamed from: b  reason: collision with root package name */
    private final int f101443b;

    /* renamed from: c  reason: collision with root package name */
    private final int f101444c;

    /* renamed from: d  reason: collision with root package name */
    private final y f101445d;

    static {
        y yVar = d.f96586c;
        f101436e = new LMSigParameters(5, 32, 5, yVar);
        f101437f = new LMSigParameters(6, 32, 10, yVar);
        f101438g = new LMSigParameters(7, 32, 15, yVar);
        f101439h = new LMSigParameters(8, 32, 20, yVar);
        f101440i = new LMSigParameters(9, 32, 25, yVar);
    }

    protected LMSigParameters(int i10, int i11, int i12, y yVar) {
        this.f101442a = i10;
        this.f101443b = i11;
        this.f101444c = i12;
        this.f101445d = yVar;
    }

    static LMSigParameters e(int i10) {
        return f101441j.get(Integer.valueOf(i10));
    }

    public y b() {
        return this.f101445d;
    }

    public int c() {
        return this.f101444c;
    }

    public int d() {
        return this.f101443b;
    }

    public int f() {
        return this.f101442a;
    }
}
