package com.tplink.tmp.v1;

import com.tplink.tmp.tmp.TMPLayerException;
import com.tplink.tmp.tmp.h0;
import io.reactivex.a;
import io.reactivex.annotations.NonNull;

public class c extends h0 {
    public static final byte A = 16;
    public static final byte B = 17;

    /* renamed from: p  reason: collision with root package name */
    public static final byte f58105p = 1;

    /* renamed from: q  reason: collision with root package name */
    public static final byte f58106q = 1;

    /* renamed from: r  reason: collision with root package name */
    public static final byte f58107r = 0;

    /* renamed from: s  reason: collision with root package name */
    public static final byte f58108s = 1;

    /* renamed from: t  reason: collision with root package name */
    public static final byte f58109t = 2;

    /* renamed from: u  reason: collision with root package name */
    public static final byte f58110u = 3;

    /* renamed from: v  reason: collision with root package name */
    public static final byte f58111v = 4;

    /* renamed from: w  reason: collision with root package name */
    public static final byte f58112w = 5;

    /* renamed from: x  reason: collision with root package name */
    public static final byte f58113x = 6;

    /* renamed from: y  reason: collision with root package name */
    public static final byte f58114y = 7;

    /* renamed from: z  reason: collision with root package name */
    public static final byte f58115z = 8;

    protected c(@NonNull h0.b bVar) {
        super((byte) 1, (byte) 1, bVar);
    }

    private TMPLayerException M0(byte b10) {
        if (b10 == 0) {
            return new TMPLayerV1Exception(-2200);
        }
        if (b10 == 16) {
            return new TMPLayerV1Exception(-2209);
        }
        if (b10 == 17) {
            return new TMPLayerV1Exception(-2210);
        }
        switch (b10) {
            case 2:
                return new TMPLayerV1Exception(-2202);
            case 3:
                return new TMPLayerV1Exception(-2203);
            case 4:
                return new TMPLayerV1Exception(-2204);
            case 5:
                return new TMPLayerV1Exception(-2205);
            case 6:
                return new TMPLayerV1Exception(-2206);
            case 7:
                return new TMPLayerV1Exception(-2207);
            case 8:
                return new TMPLayerV1Exception(-2208);
            default:
                return new TMPLayerV1Exception(-2201);
        }
    }

    /* access modifiers changed from: protected */
    public a F() {
        return a.w();
    }

    /* access modifiers changed from: protected */
    public int K(byte b10) throws TMPLayerException {
        if (b10 == 4 || b10 == 6) {
            return 4;
        }
        return super.K(b10);
    }

    /* access modifiers changed from: protected */
    public af.c n0(byte b10, byte[] bArr) {
        if (b10 == 4 || b10 == 6) {
            bArr = null;
        }
        return super.n0(b10, bArr);
    }

    /* access modifiers changed from: protected */
    public void v0(af.c cVar) throws TMPLayerException {
        TMPLayerException M0 = M0(cVar.b().c());
        u0(M0);
        throw M0;
    }
}
