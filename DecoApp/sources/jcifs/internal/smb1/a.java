package jcifs.internal.smb1;

import jcifs.RuntimeCIFSException;
import jcifs.internal.SMBProtocolDecodingException;
import jcifs.internal.smb1.com.l;
import jcifs.util.e;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.g;

public abstract class a extends c {

    /* renamed from: w1  reason: collision with root package name */
    private static final Logger f91069w1 = LoggerFactory.getLogger((Class<?>) a.class);

    /* renamed from: x1  reason: collision with root package name */
    private static final int f91070x1 = 1;

    /* renamed from: y1  reason: collision with root package name */
    private static final int f91071y1 = 2;

    /* renamed from: z1  reason: collision with root package name */
    private static final int f91072z1 = 3;

    /* renamed from: t1  reason: collision with root package name */
    private byte f91073t1;

    /* renamed from: u1  reason: collision with root package name */
    private int f91074u1;

    /* renamed from: v1  reason: collision with root package name */
    private c f91075v1;

    protected a(g gVar) {
        this(gVar, (c) null);
    }

    protected a(g gVar, byte b10) {
        this(gVar, b10, (c) null);
    }

    protected a(g gVar, byte b10, String str, c cVar) {
        super(gVar, b10, str);
        this.f91073t1 = -1;
        this.f91074u1 = 0;
        this.f91075v1 = cVar;
        if (cVar != null) {
            this.f91073t1 = (byte) cVar.c0();
        }
    }

    protected a(g gVar, byte b10, c cVar) {
        super(gVar, b10);
        this.f91073t1 = -1;
        this.f91074u1 = 0;
        this.f91075v1 = cVar;
        if (cVar != null) {
            this.f91073t1 = (byte) cVar.c0();
        }
    }

    protected a(g gVar, c cVar) {
        super(gVar);
        this.f91073t1 = -1;
        this.f91074u1 = 0;
        this.f91075v1 = cVar;
        if (cVar != null) {
            this.f91073t1 = (byte) cVar.c0();
        }
    }

    /* renamed from: B0 */
    public c m() {
        return this.f91075v1;
    }

    public final c f1() {
        return this.f91075v1;
    }

    /* access modifiers changed from: protected */
    public int g1(g gVar, byte b10) {
        return 0;
    }

    /* renamed from: h1 */
    public c k() {
        return this.f91075v1;
    }

    /* access modifiers changed from: protected */
    public int i1(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        int i11;
        byte b10;
        int i12 = i10 + 1;
        byte b11 = bArr[i10];
        this.f91111t0 = b11;
        if (b11 != 0) {
            this.f91073t1 = bArr[i12];
            int a10 = wl.a.a(bArr, i12 + 2);
            this.f91074u1 = a10;
            if (a10 == 0) {
                this.f91073t1 = -1;
            }
            if (this.f91111t0 > 2) {
                M0(bArr, i12 + 4);
                if (c0() == -94) {
                    l lVar = (l) this;
                    if (lVar.t1() && lVar.r1() != 1) {
                        this.f91111t0 += 8;
                    }
                }
            }
            i12 += this.f91111t0 * 2;
        }
        int a11 = wl.a.a(bArr, i12);
        this.f91112u0 = a11;
        int i13 = i12 + 2;
        if (a11 != 0) {
            int K0 = K0(bArr, i13);
            if (K0 != this.f91112u0) {
                Logger logger = f91069w1;
                if (logger.isTraceEnabled()) {
                    logger.trace("Short read, have " + K0 + ", want " + this.f91112u0);
                }
            }
            i13 += this.f91112u0;
        }
        if (this.f91106o0 != 0 || (b10 = this.f91073t1) == -1) {
            this.f91073t1 = -1;
            this.f91075v1 = null;
        } else {
            c cVar = this.f91075v1;
            if (cVar != null) {
                int i14 = this.f91103l0;
                int i15 = this.f91074u1 + i14;
                cVar.f91103l0 = i14;
                cVar.l0(b10);
                this.f91075v1.S0(getErrorCode());
                this.f91075v1.T0(y0());
                this.f91075v1.U0(z0());
                this.f91075v1.h0(q0());
                this.f91075v1.W0(C0());
                this.f91075v1.O(F0());
                this.f91075v1.j(h());
                this.f91075v1.Y0(J0());
                c cVar2 = this.f91075v1;
                if (cVar2 instanceof a) {
                    i11 = i15 + ((a) cVar2).i1(bArr, i15);
                } else {
                    int i16 = i15 + 1;
                    int i17 = cVar2.f91111t0;
                    bArr[i15] = (byte) (i17 & 255);
                    if (i17 != 0 && i17 > 2) {
                        i16 += cVar2.M0(bArr, i16);
                    }
                    this.f91075v1.f91112u0 = wl.a.a(bArr, i16);
                    int i18 = i16 + 2;
                    c cVar3 = this.f91075v1;
                    if (cVar3.f91112u0 != 0) {
                        cVar3.K0(bArr, i18);
                        i18 += this.f91075v1.f91112u0;
                    }
                    i11 = i18;
                }
                this.f91075v1.B();
            } else {
                this.f91073t1 = -1;
                throw new RuntimeCIFSException("no andx command supplied with response");
            }
        }
        return i11 - i10;
    }

    /* access modifiers changed from: protected */
    public int j1(byte[] bArr, int i10) {
        int i11;
        int i12 = i10 + 3;
        int c12 = c1(bArr, i12 + 2) + 4;
        this.f91111t0 = c12;
        int i13 = c12 + 1 + i10;
        int i14 = c12 / 2;
        this.f91111t0 = i14;
        bArr[i10] = (byte) (i14 & 255);
        int a12 = a1(bArr, i13 + 2);
        this.f91112u0 = a12;
        int i15 = i13 + 1;
        bArr[i13] = (byte) (a12 & 255);
        bArr[i15] = (byte) ((a12 >> 8) & 255);
        int i16 = i15 + 1 + a12;
        if (this.f91075v1 == null || w0().J() || this.f91105n0 >= g1(w0(), (byte) this.f91075v1.c0())) {
            this.f91073t1 = -1;
            this.f91075v1 = null;
            bArr[i10 + 1] = -1;
            bArr[i10 + 2] = 0;
            bArr[i12] = -34;
            bArr[i12 + 1] = -34;
            return i16 - i10;
        }
        this.f91075v1.f91105n0 = this.f91105n0 + 1;
        bArr[i10 + 1] = this.f91073t1;
        bArr[i10 + 2] = 0;
        int i17 = i16 - this.f91103l0;
        this.f91074u1 = i17;
        wl.a.f((long) i17, bArr, i12);
        this.f91075v1.Y0(J0());
        c cVar = this.f91075v1;
        if (cVar instanceof a) {
            cVar.f91109r0 = this.f91109r0;
            i11 = i16 + ((a) cVar).j1(bArr, i16);
        } else {
            cVar.f91111t0 = cVar.c1(bArr, i16);
            c cVar2 = this.f91075v1;
            int i18 = cVar2.f91111t0;
            int i19 = i18 + 1 + i16;
            int i20 = i18 / 2;
            cVar2.f91111t0 = i20;
            bArr[i16] = (byte) (i20 & 255);
            cVar2.f91112u0 = cVar2.a1(bArr, i19 + 2);
            int i21 = i19 + 1;
            int i22 = this.f91075v1.f91112u0;
            bArr[i19] = (byte) (i22 & 255);
            bArr[i21] = (byte) ((i22 >> 8) & 255);
            i11 = i21 + 1 + i22;
        }
        return i11 - i10;
    }

    public int m0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        this.f91103l0 = i10;
        int L0 = L0(bArr, i10) + i10;
        int i12 = (L0 + i1(bArr, L0)) - i10;
        this.f91104m0 = i12;
        if (G()) {
            byte[] bArr2 = new byte[i12];
            System.arraycopy(bArr, 4, bArr2, 0, i12);
            R(bArr2);
        }
        if (F(bArr, 4, i12)) {
            return i12;
        }
        throw new SMBProtocolDecodingException("Signature verification failed for " + getClass().getName());
    }

    public int p(byte[] bArr, int i10) {
        this.f91103l0 = i10;
        int b12 = b1(bArr, i10) + i10;
        int j12 = (b12 + j1(bArr, b12)) - i10;
        this.f91104m0 = j12;
        b bVar = this.D0;
        if (bVar != null) {
            bVar.b(bArr, this.f91103l0, j12, this, f());
        }
        return this.f91104m0;
    }

    public String toString() {
        return new String(super.toString() + ",andxCommand=0x" + e.c(this.f91073t1, 2) + ",andxOffset=" + this.f91074u1);
    }
}
