package jcifs.internal.smb2.create;

import java.util.LinkedList;
import jcifs.internal.SMBProtocolDecodingException;
import jcifs.internal.smb2.d;
import jcifs.util.e;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.g;
import ul.c;
import ul.i;
import wl.a;

public class f extends d implements i {
    private static final Logger A1 = LoggerFactory.getLogger((Class<?>) f.class);

    /* renamed from: n1  reason: collision with root package name */
    private byte f91344n1;

    /* renamed from: o1  reason: collision with root package name */
    private byte f91345o1;

    /* renamed from: p1  reason: collision with root package name */
    private int f91346p1;

    /* renamed from: q1  reason: collision with root package name */
    private long f91347q1;

    /* renamed from: r1  reason: collision with root package name */
    private long f91348r1;

    /* renamed from: s1  reason: collision with root package name */
    private long f91349s1;

    /* renamed from: t1  reason: collision with root package name */
    private long f91350t1;

    /* renamed from: u1  reason: collision with root package name */
    private long f91351u1;

    /* renamed from: v1  reason: collision with root package name */
    private long f91352v1;

    /* renamed from: w1  reason: collision with root package name */
    private int f91353w1;

    /* renamed from: x1  reason: collision with root package name */
    private byte[] f91354x1 = new byte[16];

    /* renamed from: y1  reason: collision with root package name */
    private b[] f91355y1;

    /* renamed from: z1  reason: collision with root package name */
    private final String f91356z1;

    public f(g gVar, String str) {
        super(gVar);
        this.f91356z1 = str;
    }

    private static b i1(byte[] bArr) {
        return null;
    }

    public final long A() {
        return this.f91348r1;
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        int b10;
        if (a.a(bArr, i10) == 89) {
            this.f91344n1 = bArr[i10 + 2];
            this.f91345o1 = bArr[i10 + 3];
            int i11 = i10 + 4;
            this.f91346p1 = a.b(bArr, i11);
            int i12 = i11 + 4;
            this.f91347q1 = a.d(bArr, i12);
            int i13 = i12 + 8;
            this.f91348r1 = a.d(bArr, i13);
            int i14 = i13 + 8;
            this.f91349s1 = a.d(bArr, i14);
            int i15 = i14 + 8;
            this.f91350t1 = a.d(bArr, i15);
            int i16 = i15 + 8;
            this.f91351u1 = a.c(bArr, i16);
            int i17 = i16 + 8;
            this.f91352v1 = a.c(bArr, i17);
            int i18 = i17 + 8;
            this.f91353w1 = a.b(bArr, i18);
            int i19 = i18 + 4 + 4;
            System.arraycopy(bArr, i19, this.f91354x1, 0, 16);
            int i20 = i19 + 16;
            int b11 = a.b(bArr, i20);
            int i21 = i20 + 4;
            int b12 = a.b(bArr, i21);
            int i22 = i21 + 4;
            if (b11 > 0 && b12 > 0) {
                LinkedList linkedList = new LinkedList();
                int H0 = H0() + b11;
                do {
                    b10 = a.b(bArr, H0);
                    int i23 = H0 + 4;
                    int a10 = a.a(bArr, i23);
                    int a11 = a.a(bArr, i23 + 2);
                    int i24 = i23 + 4;
                    int a12 = a.a(bArr, i24 + 2);
                    int i25 = i24 + 4;
                    int b13 = a.b(bArr, i25);
                    byte[] bArr2 = new byte[a11];
                    int i26 = a10 + H0;
                    System.arraycopy(bArr, i26, bArr2, 0, a11);
                    int max = Math.max(i25 + 4, i26 + a11);
                    b i110 = i1(bArr2);
                    if (i110 != null) {
                        i110.f(bArr, H0 + a12, b13);
                        linkedList.add(i110);
                    }
                    int max2 = Math.max(max, a12 + H0 + b13);
                    if (b10 > 0) {
                        H0 += b10;
                    }
                    i22 = Math.max(i22, max2);
                } while (b10 > 0);
                this.f91355y1 = (b[]) linkedList.toArray(new b[0]);
            }
            Logger logger = A1;
            if (logger.isDebugEnabled()) {
                logger.debug("Opened " + this.f91356z1 + kl.a.f87086c + e.e(this.f91354x1));
            }
            return i22 - i10;
        }
        throw new SMBProtocolDecodingException("Structure size is not 89");
    }

    public final long a() {
        return o1();
    }

    public final int d() {
        return p1();
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        return 0;
    }

    public final long e0() {
        return n1();
    }

    public final long j1() {
        return this.f91351u1;
    }

    public final long k1() {
        return this.f91350t1;
    }

    public final int l1() {
        return this.f91346p1;
    }

    public b[] m1() {
        return this.f91355y1;
    }

    public void n0(c cVar) {
        if (u0() && (cVar instanceof jcifs.internal.smb2.a)) {
            ((jcifs.internal.smb2.a) cVar).y(this.f91354x1);
        }
        super.n0(cVar);
    }

    public final long n1() {
        return this.f91347q1;
    }

    public final long o0() {
        return this.f91349s1;
    }

    public final long o1() {
        return this.f91352v1;
    }

    public final int p1() {
        return this.f91353w1;
    }

    public final byte[] q1() {
        return this.f91354x1;
    }

    public final String r1() {
        return this.f91356z1;
    }

    public final byte s1() {
        return this.f91345o1;
    }

    public final byte t1() {
        return this.f91344n1;
    }
}
