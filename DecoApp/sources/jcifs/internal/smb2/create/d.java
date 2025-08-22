package jcifs.internal.smb2.create;

import jcifs.internal.SMBProtocolDecodingException;
import jcifs.util.e;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.g;
import ul.i;
import wl.a;

public class d extends jcifs.internal.smb2.d implements i {

    /* renamed from: x1  reason: collision with root package name */
    private static final Logger f91303x1 = LoggerFactory.getLogger((Class<?>) d.class);

    /* renamed from: y1  reason: collision with root package name */
    public static final int f91304y1 = 1;

    /* renamed from: n1  reason: collision with root package name */
    private final byte[] f91305n1;

    /* renamed from: o1  reason: collision with root package name */
    private final String f91306o1;

    /* renamed from: p1  reason: collision with root package name */
    private int f91307p1;

    /* renamed from: q1  reason: collision with root package name */
    private long f91308q1;

    /* renamed from: r1  reason: collision with root package name */
    private long f91309r1;

    /* renamed from: s1  reason: collision with root package name */
    private long f91310s1;

    /* renamed from: t1  reason: collision with root package name */
    private long f91311t1;

    /* renamed from: u1  reason: collision with root package name */
    private long f91312u1;

    /* renamed from: v1  reason: collision with root package name */
    private long f91313v1;

    /* renamed from: w1  reason: collision with root package name */
    private int f91314w1;

    public d(g gVar, byte[] bArr, String str) {
        super(gVar);
        this.f91305n1 = bArr;
        this.f91306o1 = str;
    }

    public final long A() {
        return this.f91309r1;
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        if (a.a(bArr, i10) == 60) {
            this.f91307p1 = a.a(bArr, i10 + 2);
            int i11 = i10 + 4 + 4;
            this.f91308q1 = a.d(bArr, i11);
            int i12 = i11 + 8;
            this.f91309r1 = a.d(bArr, i12);
            int i13 = i12 + 8;
            this.f91310s1 = a.d(bArr, i13);
            int i14 = i13 + 8;
            this.f91311t1 = a.d(bArr, i14);
            int i15 = i14 + 8;
            this.f91312u1 = a.c(bArr, i15);
            int i16 = i15 + 8;
            this.f91313v1 = a.c(bArr, i16);
            int i17 = i16 + 8;
            this.f91314w1 = a.b(bArr, i17);
            int i18 = i17 + 4;
            Logger logger = f91303x1;
            if (logger.isDebugEnabled()) {
                logger.debug(String.format("Closed %s (%s)", new Object[]{e.e(this.f91305n1), this.f91306o1}));
            }
            return i18 - i10;
        }
        throw new SMBProtocolDecodingException("Expected structureSize = 60");
    }

    public long a() {
        return m1();
    }

    public int d() {
        return n1();
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        return 0;
    }

    public final long e0() {
        return l1();
    }

    public final long i1() {
        return this.f91312u1;
    }

    public final long j1() {
        return this.f91311t1;
    }

    public final int k1() {
        return this.f91307p1;
    }

    public final long l1() {
        return this.f91308q1;
    }

    public final long m1() {
        return this.f91313v1;
    }

    public int n1() {
        return this.f91314w1;
    }

    public final long o0() {
        return this.f91310s1;
    }

    public byte[] o1() {
        return this.f91305n1;
    }

    public String p1() {
        return this.f91306o1;
    }
}
