package jcifs.internal.smb2.nego;

import java.util.Date;
import jcifs.DialectVersion;
import jcifs.internal.SMBProtocolDecodingException;
import jcifs.internal.smb2.d;
import jcifs.util.e;
import jcifs.util.transport.c;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.g;
import ul.b;
import ul.k;
import ul.l;
import wl.a;

public class f extends d implements l {
    private static final Logger D1 = LoggerFactory.getLogger((Class<?>) f.class);
    private boolean A1;
    private int B1 = -1;
    private int C1 = -1;

    /* renamed from: n1  reason: collision with root package name */
    private int f91541n1;

    /* renamed from: o1  reason: collision with root package name */
    private int f91542o1;

    /* renamed from: p1  reason: collision with root package name */
    private byte[] f91543p1 = new byte[16];

    /* renamed from: q1  reason: collision with root package name */
    private int f91544q1;

    /* renamed from: r1  reason: collision with root package name */
    private int f91545r1;

    /* renamed from: s1  reason: collision with root package name */
    private int f91546s1;

    /* renamed from: t1  reason: collision with root package name */
    private int f91547t1;

    /* renamed from: u1  reason: collision with root package name */
    private int f91548u1;

    /* renamed from: v1  reason: collision with root package name */
    private long f91549v1;

    /* renamed from: w1  reason: collision with root package name */
    private long f91550w1;

    /* renamed from: x1  reason: collision with root package name */
    private c[] f91551x1;

    /* renamed from: y1  reason: collision with root package name */
    private byte[] f91552y1;

    /* renamed from: z1  reason: collision with root package name */
    private DialectVersion f91553z1;

    public f(g gVar) {
        super(gVar);
    }

    private static boolean i1(e eVar, a aVar) {
        Logger logger;
        String str;
        if (aVar.a() == null || aVar.a().length != 1) {
            logger = D1;
            str = "Server returned no cipher selection";
        } else {
            a aVar2 = null;
            for (b bVar : eVar.p1()) {
                if (bVar instanceof a) {
                    aVar2 = (a) bVar;
                }
            }
            if (aVar2 == null) {
                return false;
            }
            boolean z10 = false;
            for (int i10 : aVar2.a()) {
                if (i10 == aVar.a()[0]) {
                    z10 = true;
                }
            }
            if (z10) {
                return true;
            }
            logger = D1;
            str = "Server returned invalid cipher selection";
        }
        logger.error(str);
        return false;
    }

    private boolean j1(e eVar, int i10) {
        Logger logger;
        String str;
        c[] cVarArr = this.f91551x1;
        if (cVarArr == null || cVarArr.length == 0) {
            logger = D1;
            str = "Response lacks negotiate contexts";
        } else {
            int length = cVarArr.length;
            int i11 = 0;
            boolean z10 = false;
            boolean z11 = false;
            while (true) {
                if (i11 < length) {
                    c cVar = cVarArr[i11];
                    if (cVar != null) {
                        if (!z11 && cVar.b() == 2) {
                            a aVar = (a) cVar;
                            if (!i1(eVar, aVar)) {
                                return false;
                            }
                            this.B1 = aVar.a()[0];
                            this.A1 = true;
                            z11 = true;
                        } else if (cVar.b() == 2) {
                            logger = D1;
                            str = "Multiple encryption negotiate contexts";
                            break;
                        } else if (!z10 && cVar.b() == 1) {
                            d dVar = (d) cVar;
                            if (!k1(eVar, dVar)) {
                                return false;
                            }
                            this.C1 = dVar.a()[0];
                            z10 = true;
                        } else if (cVar.b() == 1) {
                            logger = D1;
                            str = "Multiple preauth negotiate contexts";
                            break;
                        }
                    }
                    i11++;
                } else if (!z10) {
                    logger = D1;
                    str = "Missing preauth negotiate context";
                } else if (z11 || (i10 & 64) == 0) {
                    if (!z11) {
                        D1.debug("No encryption support");
                    }
                    return true;
                } else {
                    logger = D1;
                    str = "Missing encryption negotiate context";
                }
            }
        }
        logger.error(str);
        return false;
    }

    private static boolean k1(e eVar, d dVar) {
        Logger logger;
        String str;
        if (dVar.a() == null || dVar.a().length != 1) {
            logger = D1;
            str = "Server returned no hash selection";
        } else {
            d dVar2 = null;
            for (b bVar : eVar.p1()) {
                if (bVar instanceof d) {
                    dVar2 = (d) bVar;
                }
            }
            if (dVar2 == null) {
                return false;
            }
            boolean z10 = false;
            for (int i10 : dVar2.a()) {
                if (i10 == dVar.a()[0]) {
                    z10 = true;
                }
            }
            if (z10) {
                return true;
            }
            logger = D1;
            str = "Server returned invalid hash selection";
        }
        logger.error(str);
        return false;
    }

    protected static c l1(int i10) {
        if (i10 == 1) {
            return new d();
        }
        if (i10 != 2) {
            return null;
        }
        return new a();
    }

    public boolean J() {
        return (this.f91541n1 & 2) != 0;
    }

    public void Q(b bVar) {
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        if (a.a(bArr, i10) == 65) {
            this.f91541n1 = a.a(bArr, i10 + 2);
            int i11 = i10 + 4;
            this.f91542o1 = a.a(bArr, i11);
            int a10 = a.a(bArr, i11 + 2);
            int i12 = i11 + 4;
            System.arraycopy(bArr, i12, this.f91543p1, 0, 16);
            int i13 = i12 + 16;
            this.f91544q1 = a.b(bArr, i13);
            int i14 = i13 + 4;
            this.f91546s1 = a.b(bArr, i14);
            int i15 = i14 + 4;
            this.f91547t1 = a.b(bArr, i15);
            int i16 = i15 + 4;
            this.f91548u1 = a.b(bArr, i16);
            int i17 = i16 + 4;
            this.f91549v1 = a.d(bArr, i17);
            int i18 = i17 + 8;
            this.f91550w1 = a.d(bArr, i18);
            int i19 = i18 + 8;
            int a11 = a.a(bArr, i19);
            int a12 = a.a(bArr, i19 + 2);
            int i20 = i19 + 4;
            int b10 = a.b(bArr, i20);
            int i21 = i20 + 4;
            int H0 = H0();
            int i22 = a11 + H0;
            if (i22 + a12 < bArr.length) {
                byte[] bArr2 = new byte[a12];
                this.f91552y1 = bArr2;
                System.arraycopy(bArr, i22, bArr2, 0, a12);
                i21 += a12;
            }
            int i23 = i21 + ((i21 - H0) % 8);
            int H02 = H0() + b10;
            if (!(b10 == 0 || a10 == 0)) {
                c[] cVarArr = new c[a10];
                for (int i24 = 0; i24 < a10; i24++) {
                    int a13 = a.a(bArr, H02);
                    int a14 = a.a(bArr, H02 + 2);
                    int i25 = H02 + 4 + 4;
                    c l12 = l1(a13);
                    if (l12 != null) {
                        l12.f(bArr, i25, a14);
                        cVarArr[i24] = l12;
                    }
                    H02 = i25 + a14;
                    if (i24 != a10 - 1) {
                        H02 += S0(H02);
                    }
                }
                this.f91551x1 = cVarArr;
            }
            return Math.max(i23, H02) - i10;
        }
        throw new SMBProtocolDecodingException("Structure size is not 65");
    }

    public int U() {
        return B0();
    }

    public boolean Z() {
        return J();
    }

    public boolean a0(int i10) {
        return (this.f91545r1 & i10) == i10;
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        return 0;
    }

    public int getReceiveBufferSize() {
        return this.f91547t1;
    }

    public int getSendBufferSize() {
        return this.f91548u1;
    }

    public boolean l() {
        return (this.f91541n1 & 1) != 0;
    }

    public final int m1() {
        return this.f91544q1;
    }

    public int n() {
        return p1();
    }

    public final int n1() {
        return this.f91545r1;
    }

    public int o1() {
        return this.f91542o1;
    }

    public int p1() {
        return this.f91546s1;
    }

    public boolean q(tl.d dVar, k kVar) {
        Logger logger;
        String format;
        if (!u0() || N0() != 0) {
            return false;
        }
        if (kVar.i() && !l()) {
            logger = D1;
            format = "Signing is enforced but server does not allow it";
        } else if (o1() == 767) {
            logger = D1;
            format = "Server returned ANY dialect";
        } else {
            e eVar = (e) kVar;
            DialectVersion dialectVersion = null;
            for (DialectVersion dialectVersion2 : DialectVersion.values()) {
                if (dialectVersion2.isSMB2() && dialectVersion2.getDialect() == o1()) {
                    dialectVersion = dialectVersion2;
                }
            }
            if (dialectVersion == null) {
                logger = D1;
                format = "Server returned an unknown dialect";
            } else if (!dialectVersion.atLeast(A0().p()) || !dialectVersion.atMost(A0().p0())) {
                logger = D1;
                format = String.format("Server selected an disallowed dialect version %s (min: %s max: %s)", new Object[]{dialectVersion, A0().p(), A0().p0()});
            } else {
                this.f91553z1 = dialectVersion;
                int m12 = eVar.m1() & this.f91544q1;
                this.f91545r1 = m12;
                if ((m12 & 64) != 0) {
                    this.A1 = dVar.b().v();
                }
                if (this.f91553z1.atLeast(DialectVersion.SMB311) && !j1(eVar, this.f91545r1)) {
                    return false;
                }
                int n10 = dVar.b().n();
                this.f91547t1 = Math.min(n10 - 80, Math.min(dVar.b().getReceiveBufferSize(), this.f91547t1)) & -8;
                this.f91548u1 = Math.min(n10 - 112, Math.min(dVar.b().getSendBufferSize(), this.f91548u1)) & -8;
                this.f91546s1 = Math.min(n10 - 512, this.f91546s1) & -8;
                return true;
            }
        }
        logger.error(format);
        return false;
    }

    public c[] q1() {
        return this.f91551x1;
    }

    public byte[] r1() {
        return this.f91552y1;
    }

    public boolean s0(tl.d dVar, boolean z10) {
        return A0().equals(dVar.b());
    }

    public int s1() {
        return this.f91541n1;
    }

    public void t(c cVar) {
    }

    public boolean t0() {
        return !A0().r0() && a0(1);
    }

    public int t1() {
        return this.B1;
    }

    public String toString() {
        return new String("Smb2NegotiateResponse[" + super.toString() + ",dialectRevision=" + this.f91542o1 + ",securityMode=0x" + e.c(this.f91541n1, 1) + ",capabilities=0x" + e.c(this.f91544q1, 8) + ",serverTime=" + new Date(this.f91549v1));
    }

    public int u1() {
        return this.C1;
    }

    public DialectVersion v() {
        return this.f91553z1;
    }

    public byte[] v1() {
        return this.f91543p1;
    }

    public long w1() {
        return this.f91550w1;
    }

    public boolean x1() {
        return this.A1;
    }
}
