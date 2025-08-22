package org.bouncycastle.pqc.crypto.lms;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.y;
import org.xbill.DNS.WKSRecord;

public class LMOtsParameters {

    /* renamed from: h  reason: collision with root package name */
    public static final int f101423h = 0;

    /* renamed from: i  reason: collision with root package name */
    public static final LMOtsParameters f101424i;

    /* renamed from: j  reason: collision with root package name */
    public static final LMOtsParameters f101425j;

    /* renamed from: k  reason: collision with root package name */
    public static final LMOtsParameters f101426k;

    /* renamed from: l  reason: collision with root package name */
    public static final LMOtsParameters f101427l;

    /* renamed from: m  reason: collision with root package name */
    private static final Map<Object, LMOtsParameters> f101428m = new HashMap<Object, LMOtsParameters>() {
        {
            LMOtsParameters lMOtsParameters = LMOtsParameters.f101424i;
            put(Integer.valueOf(lMOtsParameters.f101429a), lMOtsParameters);
            LMOtsParameters lMOtsParameters2 = LMOtsParameters.f101425j;
            put(Integer.valueOf(lMOtsParameters2.f101429a), lMOtsParameters2);
            LMOtsParameters lMOtsParameters3 = LMOtsParameters.f101426k;
            put(Integer.valueOf(lMOtsParameters3.f101429a), lMOtsParameters3);
            LMOtsParameters lMOtsParameters4 = LMOtsParameters.f101427l;
            put(Integer.valueOf(lMOtsParameters4.f101429a), lMOtsParameters4);
        }
    };
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final int f101429a;

    /* renamed from: b  reason: collision with root package name */
    private final int f101430b;

    /* renamed from: c  reason: collision with root package name */
    private final int f101431c;

    /* renamed from: d  reason: collision with root package name */
    private final int f101432d;

    /* renamed from: e  reason: collision with root package name */
    private final int f101433e;

    /* renamed from: f  reason: collision with root package name */
    private final int f101434f;

    /* renamed from: g  reason: collision with root package name */
    private final y f101435g;

    static {
        y yVar = d.f96586c;
        f101424i = new LMOtsParameters(1, 32, 1, 265, 7, 8516, yVar);
        y yVar2 = yVar;
        f101425j = new LMOtsParameters(2, 32, 2, WKSRecord.Service.STATSRV, 6, 4292, yVar2);
        f101426k = new LMOtsParameters(3, 32, 4, 67, 4, 2180, yVar2);
        f101427l = new LMOtsParameters(4, 32, 8, 34, 0, 1124, yVar2);
    }

    protected LMOtsParameters(int i10, int i11, int i12, int i13, int i14, int i15, y yVar) {
        this.f101429a = i10;
        this.f101430b = i11;
        this.f101431c = i12;
        this.f101432d = i13;
        this.f101433e = i14;
        this.f101434f = i15;
        this.f101435g = yVar;
    }

    public static LMOtsParameters f(int i10) {
        return f101428m.get(Integer.valueOf(i10));
    }

    public y b() {
        return this.f101435g;
    }

    public int c() {
        return this.f101433e;
    }

    public int d() {
        return this.f101430b;
    }

    public int e() {
        return this.f101432d;
    }

    public int g() {
        return this.f101434f;
    }

    public int h() {
        return this.f101429a;
    }

    public int i() {
        return this.f101431c;
    }
}
