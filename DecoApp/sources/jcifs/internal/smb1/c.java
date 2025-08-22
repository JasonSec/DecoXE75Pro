package jcifs.internal.smb1;

import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusInfoType;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import jcifs.RuntimeCIFSException;
import jcifs.internal.SMBProtocolDecodingException;
import jcifs.smb.SmbException;
import jcifs.util.e;
import jcifs.util.f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ul.b;
import ul.d;
import ul.g;
import ul.h;
import wl.a;

public abstract class c implements ul.c, d, g {
    private static final Logger P0 = LoggerFactory.getLogger((Class<?>) c.class);
    public static final byte Q0 = 0;
    public static final byte R0 = 1;
    public static final byte S0 = 4;
    public static final byte T0 = 6;
    public static final byte U0 = 7;
    public static final byte V0 = 8;
    public static final byte W0 = 9;
    public static final byte X0 = 11;
    public static final byte Y0 = 16;
    public static final byte Z0 = 18;

    /* renamed from: a1  reason: collision with root package name */
    public static final byte f91082a1 = 36;

    /* renamed from: b1  reason: collision with root package name */
    public static final byte f91083b1 = 37;

    /* renamed from: c1  reason: collision with root package name */
    public static final byte f91084c1 = 38;

    /* renamed from: d1  reason: collision with root package name */
    public static final byte f91085d1 = 42;

    /* renamed from: e1  reason: collision with root package name */
    public static final byte f91086e1 = 43;

    /* renamed from: f1  reason: collision with root package name */
    public static final byte f91087f1 = 45;

    /* renamed from: g1  reason: collision with root package name */
    public static final byte f91088g1 = 46;

    /* renamed from: h1  reason: collision with root package name */
    public static final byte f91089h1 = 47;

    /* renamed from: i1  reason: collision with root package name */
    public static final byte f91090i1 = 50;

    /* renamed from: j1  reason: collision with root package name */
    public static final byte f91091j1 = 52;

    /* renamed from: k1  reason: collision with root package name */
    public static final byte f91092k1 = 113;

    /* renamed from: l1  reason: collision with root package name */
    public static final byte f91093l1 = 114;

    /* renamed from: m1  reason: collision with root package name */
    public static final byte f91094m1 = 115;

    /* renamed from: n1  reason: collision with root package name */
    public static final byte f91095n1 = 116;

    /* renamed from: o1  reason: collision with root package name */
    public static final byte f91096o1 = 117;

    /* renamed from: p1  reason: collision with root package name */
    public static final byte f91097p1 = -96;

    /* renamed from: q1  reason: collision with root package name */
    public static final byte f91098q1 = -92;

    /* renamed from: r1  reason: collision with root package name */
    public static final byte f91099r1 = -95;

    /* renamed from: s1  reason: collision with root package name */
    public static final byte f91100s1 = -94;
    private int A0;
    private boolean B0;
    protected String C0;
    protected b D0;
    private c E0;
    private tl.g F0;
    private Long G0;
    private Exception H0;
    private boolean I0;
    private byte[] J0;
    private boolean K0;
    private String L0;
    private String M0;
    private String N0;
    private Integer O0;

    /* renamed from: j0  reason: collision with root package name */
    private byte f91101j0;

    /* renamed from: k0  reason: collision with root package name */
    private byte f91102k0;

    /* renamed from: l0  reason: collision with root package name */
    protected int f91103l0;

    /* renamed from: m0  reason: collision with root package name */
    protected int f91104m0;

    /* renamed from: n0  reason: collision with root package name */
    protected int f91105n0;

    /* renamed from: o0  reason: collision with root package name */
    protected int f91106o0;

    /* renamed from: p0  reason: collision with root package name */
    protected int f91107p0;

    /* renamed from: q0  reason: collision with root package name */
    protected int f91108q0;

    /* renamed from: r0  reason: collision with root package name */
    protected int f91109r0;

    /* renamed from: s0  reason: collision with root package name */
    protected int f91110s0;

    /* renamed from: t0  reason: collision with root package name */
    protected int f91111t0;

    /* renamed from: u0  reason: collision with root package name */
    protected int f91112u0;

    /* renamed from: v0  reason: collision with root package name */
    protected int f91113v0;

    /* renamed from: w0  reason: collision with root package name */
    private boolean f91114w0;

    /* renamed from: x0  reason: collision with root package name */
    private boolean f91115x0;

    /* renamed from: y0  reason: collision with root package name */
    private boolean f91116y0;

    /* renamed from: z0  reason: collision with root package name */
    private volatile boolean f91117z0;

    protected c(tl.g gVar) {
        this(gVar, (byte) 0);
    }

    protected c(tl.g gVar, byte b10) {
        this(gVar, b10, (String) null);
    }

    protected c(tl.g gVar, byte b10, String str) {
        this.f91113v0 = 65535;
        this.D0 = null;
        this.F0 = gVar;
        this.f91101j0 = b10;
        this.C0 = str;
        this.f91102k0 = BinaryMemcacheOpcodes.FLUSHQ;
        this.f91108q0 = gVar.a();
        this.f91105n0 = 0;
    }

    public final int A0() {
        return this.f91104m0;
    }

    public void B() {
        this.f91117z0 = true;
        synchronized (this) {
            notifyAll();
        }
    }

    /* renamed from: B0 */
    public c m() {
        return null;
    }

    public boolean C() {
        return this.B0;
    }

    public final int C0() {
        return this.f91108q0;
    }

    /* renamed from: D0 */
    public c f() {
        return this.E0;
    }

    public boolean E(ul.c cVar) {
        return false;
    }

    public int E0() {
        return this.A0;
    }

    public boolean F(byte[] bArr, int i10, int i11) {
        if (this.D0 == null || getErrorCode() != 0) {
            return true;
        }
        boolean a10 = this.D0.a(bArr, i10, i11, 0, this);
        this.B0 = a10;
        return !a10;
    }

    public final int F0() {
        return this.f91109r0;
    }

    public boolean G() {
        return this.K0;
    }

    public boolean G0() {
        return this.f91116y0;
    }

    public void H(boolean z10) {
        if (z10) {
            y(4096);
        } else {
            R0(4096);
        }
    }

    public boolean H0() {
        return this.f91115x0;
    }

    public boolean I() {
        return (y0() & 4096) == 4096;
    }

    /* access modifiers changed from: protected */
    public boolean I0() {
        return (this.f91102k0 & 128) == 128;
    }

    public final boolean J0() {
        return this.f91114w0;
    }

    public final void K(d dVar) {
        if (dVar instanceof c) {
            this.E0 = (c) dVar;
            return;
        }
        throw new IllegalArgumentException();
    }

    /* access modifiers changed from: protected */
    public abstract int K0(byte[] bArr, int i10) throws SMBProtocolDecodingException;

    public boolean L() {
        return this.I0;
    }

    /* access modifiers changed from: protected */
    public int L0(byte[] bArr, int i10) {
        this.f91101j0 = bArr[i10 + 4];
        this.f91106o0 = a.b(bArr, i10 + 5);
        int i11 = i10 + 9;
        this.f91102k0 = bArr[i11];
        this.f91107p0 = a.a(bArr, i11 + 1);
        int i12 = i10 + 24;
        this.f91113v0 = a.a(bArr, i12);
        this.f91108q0 = a.a(bArr, i12 + 2);
        this.f91109r0 = a.a(bArr, i12 + 4);
        this.f91110s0 = a.a(bArr, i12 + 6);
        return 32;
    }

    /* access modifiers changed from: protected */
    public abstract int M0(byte[] bArr, int i10);

    public String N() {
        return this.L0;
    }

    public String N0(byte[] bArr, int i10) {
        return P0(bArr, i10, 255, this.f91114w0);
    }

    public final void O(int i10) {
        this.f91109r0 = i10;
    }

    public String O0(byte[] bArr, int i10, int i11, int i12, boolean z10) {
        if (!z10) {
            return f.c(bArr, i10, f.a(bArr, i10, i12), w0());
        }
        if ((i10 - this.f91103l0) % 2 != 0) {
            i10++;
        }
        return f.d(bArr, i10, f.b(bArr, i10, i12));
    }

    public void P() {
        this.K0 = true;
    }

    public String P0(byte[] bArr, int i10, int i11, boolean z10) {
        if (!z10) {
            return f.c(bArr, i10, f.a(bArr, i10, i11), w0());
        }
        if ((i10 - this.f91103l0) % 2 != 0) {
            i10++;
        }
        return f.d(bArr, i10, f.b(bArr, i10, i11));
    }

    /* access modifiers changed from: protected */
    public int Q0(byte[] bArr, int i10, int i11) {
        int i12 = 0;
        while (bArr[i10 + i12] != 0) {
            int i13 = i12 + 1;
            if (i12 <= i11) {
                i12 = i13;
            } else {
                throw new RuntimeCIFSException("zero termination not found: " + this);
            }
        }
        return i12;
    }

    public void R(byte[] bArr) {
        this.J0 = bArr;
    }

    public final void R0(int i10) {
        this.f91107p0 = (~i10) & this.f91107p0;
    }

    public ul.c S() {
        return null;
    }

    public final void S0(int i10) {
        this.f91106o0 = i10;
    }

    public b T() {
        return this;
    }

    public final void T0(byte b10) {
        this.f91102k0 = b10;
    }

    public final void U0(int i10) {
        this.f91107p0 = i10;
    }

    public final void V0(Integer num) {
        this.O0 = num;
    }

    public byte[] W() {
        return this.J0;
    }

    public final void W0(int i10) {
        this.f91108q0 = i10;
    }

    public int X() {
        return 1;
    }

    public final void X0(int i10) {
        this.A0 = i10;
    }

    public final void Y(long j10) {
    }

    public final void Y0(boolean z10) {
        this.f91114w0 = z10;
    }

    public int Z0(String str, int i10) {
        int length = str.length() + 1;
        if (!this.f91114w0) {
            return length;
        }
        int length2 = (str.length() * 2) + 2;
        if (i10 % 2 != 0) {
            length2++;
        }
        return length2;
    }

    /* access modifiers changed from: protected */
    public abstract int a1(byte[] bArr, int i10);

    public String b() {
        return this.M0;
    }

    public final void b0(h hVar) {
        this.D0 = (b) hVar;
    }

    /* access modifiers changed from: protected */
    public int b1(byte[] bArr, int i10) {
        byte[] bArr2 = a.f98452a;
        System.arraycopy(bArr2, 0, bArr, i10, bArr2.length);
        bArr[i10 + 4] = this.f91101j0;
        int i11 = i10 + 9;
        bArr[i11] = this.f91102k0;
        a.f((long) this.f91107p0, bArr, i11 + 1);
        int i12 = i10 + 24;
        a.f((long) this.f91113v0, bArr, i12);
        a.f((long) this.f91108q0, bArr, i12 + 2);
        a.f((long) this.f91109r0, bArr, i12 + 4);
        a.f((long) this.f91110s0, bArr, i12 + 6);
        return 32;
    }

    public final int c0() {
        return this.f91101j0;
    }

    /* access modifiers changed from: protected */
    public abstract int c1(byte[] bArr, int i10);

    /* access modifiers changed from: protected */
    public int d1(String str, byte[] bArr, int i10) {
        return e1(str, bArr, i10, this.f91114w0);
    }

    public void e() {
        this.I0 = true;
        synchronized (this) {
            notifyAll();
        }
    }

    /* access modifiers changed from: protected */
    public int e1(String str, byte[] bArr, int i10, boolean z10) {
        int i11;
        int i12;
        if (z10) {
            if ((i10 - this.f91103l0) % 2 != 0) {
                i12 = i10 + 1;
                bArr[i10] = 0;
            } else {
                i12 = i10;
            }
            System.arraycopy(f.h(str), 0, bArr, i12, str.length() * 2);
            int length = i12 + (str.length() * 2);
            int i13 = length + 1;
            bArr[length] = 0;
            i11 = i13 + 1;
            bArr[i13] = 0;
        } else {
            byte[] g10 = f.g(str, w0());
            System.arraycopy(g10, 0, bArr, i10, g10.length);
            int length2 = g10.length + i10;
            i11 = length2 + 1;
            bArr[length2] = 0;
        }
        return i11 - i10;
    }

    public boolean equals(Object obj) {
        return (obj instanceof c) && ((c) obj).f91110s0 == this.f91110s0;
    }

    public boolean f0() {
        return false;
    }

    public Exception g() {
        return this.H0;
    }

    public final Integer g0() {
        return this.O0;
    }

    public String getDomain() {
        return this.N0;
    }

    public final int getErrorCode() {
        return this.f91106o0;
    }

    public final String getPath() {
        return this.C0;
    }

    public final long h() {
        return (long) this.f91110s0;
    }

    public final void h0(int i10) {
        this.f91113v0 = i10;
    }

    public int hashCode() {
        return this.f91110s0;
    }

    public final void j(long j10) {
        this.f91110s0 = (int) j10;
    }

    public final void j0() {
        this.f91117z0 = false;
    }

    public d k() {
        return null;
    }

    public void k0(Long l10) {
        this.G0 = l10;
    }

    public final void l0(int i10) {
        this.f91101j0 = (byte) i10;
    }

    public int m0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        this.f91103l0 = i10;
        int L02 = L0(bArr, i10) + i10;
        int i11 = L02 + 1;
        byte b10 = bArr[L02];
        this.f91111t0 = b10;
        if (b10 != 0) {
            int M02 = M0(bArr, i11);
            if (M02 != this.f91111t0 * 2) {
                Logger logger = P0;
                if (logger.isTraceEnabled()) {
                    logger.trace("wordCount * 2=" + (this.f91111t0 * 2) + " but readParameterWordsWireFormat returned " + M02);
                }
            }
            i11 += this.f91111t0 * 2;
        }
        int a10 = a.a(bArr, i11);
        this.f91112u0 = a10;
        int i12 = i11 + 2;
        if (a10 != 0) {
            int K02 = K0(bArr, i12);
            if (K02 != this.f91112u0) {
                Logger logger2 = P0;
                if (logger2.isTraceEnabled()) {
                    logger2.trace("byteCount=" + this.f91112u0 + " but readBytesWireFormat returned " + K02);
                }
            }
            i12 += this.f91112u0;
        }
        int i13 = i12 - i10;
        this.f91104m0 = i13;
        if (G()) {
            byte[] bArr2 = new byte[i13];
            System.arraycopy(bArr, 4, bArr2, 0, i13);
            R(bArr2);
        }
        if (F(bArr, 4, i13)) {
            return i13;
        }
        throw new SMBProtocolDecodingException("Signature verification failed for " + getClass().getName());
    }

    public void n0(ul.c cVar) {
    }

    public Long o() {
        return this.G0;
    }

    public int p(byte[] bArr, int i10) {
        this.f91103l0 = i10;
        int b12 = b1(bArr, i10) + i10;
        int i11 = b12 + 1;
        int c12 = c1(bArr, i11);
        this.f91111t0 = c12;
        bArr[b12] = (byte) ((c12 / 2) & 255);
        int i12 = i11 + c12;
        this.f91111t0 = c12 / 2;
        int a12 = a1(bArr, i12 + 2);
        this.f91112u0 = a12;
        int i13 = i12 + 1;
        bArr[i12] = (byte) (a12 & 255);
        bArr[i13] = (byte) ((a12 >> 8) & 255);
        int i14 = ((i13 + 1) + a12) - i10;
        this.f91104m0 = i14;
        b bVar = this.D0;
        if (bVar != null) {
            bVar.b(bArr, this.f91103l0, i14, this, this.E0);
        }
        return this.f91104m0;
    }

    public boolean p0() {
        return false;
    }

    public final int q0() {
        return this.f91113v0;
    }

    public void r(Exception exc) {
        this.H0 = exc;
        synchronized (this) {
            notifyAll();
        }
    }

    public ul.c r0() {
        return null;
    }

    public void reset() {
        this.f91102k0 = BinaryMemcacheOpcodes.FLUSHQ;
        this.f91107p0 = 0;
        this.f91106o0 = 0;
        this.f91117z0 = false;
        this.D0 = null;
        this.f91109r0 = 0;
        this.f91113v0 = 65535;
    }

    public int s() {
        return 1;
    }

    public final void setPath(String str) {
        this.C0 = str;
    }

    public int size() {
        return 0;
    }

    public String toString() {
        String str;
        byte b10 = this.f91101j0;
        if (b10 == 0) {
            str = "SMB_COM_CREATE_DIRECTORY";
        } else if (b10 == 1) {
            str = "SMB_COM_DELETE_DIRECTORY";
        } else if (b10 == 4) {
            str = "SMB_COM_CLOSE";
        } else if (b10 == 16) {
            str = "SMB_COM_CHECK_DIRECTORY";
        } else if (b10 == 50) {
            str = "SMB_COM_TRANSACTION2";
        } else if (b10 == 52) {
            str = "SMB_COM_FIND_CLOSE2";
        } else if (b10 == 6) {
            str = "SMB_COM_DELETE";
        } else if (b10 == 7) {
            str = "SMB_COM_RENAME";
        } else if (b10 == 8) {
            str = "SMB_COM_QUERY_INFORMATION";
        } else if (b10 == 42) {
            str = "SMB_COM_MOVE";
        } else if (b10 != 43) {
            switch (b10) {
                case -96:
                    str = "SMB_COM_NT_TRANSACT";
                    break;
                case -95:
                    str = "SMB_COM_NT_TRANSACT_SECONDARY";
                    break;
                case -94:
                    str = "SMB_COM_NT_CREATE_ANDX";
                    break;
                default:
                    switch (b10) {
                        case 36:
                            str = "SMB_COM_LOCKING_ANDX";
                            break;
                        case 37:
                            str = "SMB_COM_TRANSACTION";
                            break;
                        case 38:
                            str = "SMB_COM_TRANSACTION_SECONDARY";
                            break;
                        default:
                            switch (b10) {
                                case 45:
                                    str = "SMB_COM_OPEN_ANDX";
                                    break;
                                case 46:
                                    str = "SMB_COM_READ_ANDX";
                                    break;
                                case 47:
                                    str = "SMB_COM_WRITE_ANDX";
                                    break;
                                default:
                                    switch (b10) {
                                        case 113:
                                            str = "SMB_COM_TREE_DISCONNECT";
                                            break;
                                        case 114:
                                            str = "SMB_COM_NEGOTIATE";
                                            break;
                                        case 115:
                                            str = "SMB_COM_SESSION_SETUP_ANDX";
                                            break;
                                        case 116:
                                            str = "SMB_COM_LOGOFF_ANDX";
                                            break;
                                        case 117:
                                            str = "SMB_COM_TREE_CONNECT_ANDX";
                                            break;
                                        default:
                                            str = AntivirusInfoType.UNKNOWN;
                                            break;
                                    }
                            }
                    }
            }
        } else {
            str = "SMB_COM_ECHO";
        }
        int i10 = this.f91106o0;
        String messageByCode = i10 == 0 ? "0" : SmbException.getMessageByCode(i10);
        return new String("command=" + str + ",received=" + this.f91117z0 + ",errorCode=" + messageByCode + ",flags=0x" + e.c(this.f91102k0 & 255, 4) + ",flags2=0x" + e.c(this.f91107p0, 4) + ",signSeq=" + this.A0 + ",tid=" + this.f91113v0 + ",pid=" + this.f91108q0 + ",uid=" + this.f91109r0 + ",mid=" + this.f91110s0 + ",wordCount=" + this.f91111t0 + ",byteCount=" + this.f91112u0);
    }

    public boolean u() {
        return false;
    }

    public final boolean u0() {
        return this.f91117z0;
    }

    public final int v0() {
        return this.f91112u0;
    }

    public void w(String str, String str2, String str3) {
        this.N0 = str;
        this.M0 = str2;
        this.L0 = str3;
    }

    /* access modifiers changed from: protected */
    public final tl.g w0() {
        return this.F0;
    }

    public void x(int i10) {
    }

    /* renamed from: x0 */
    public final b c() {
        return this.D0;
    }

    public final void y(int i10) {
        this.f91107p0 = i10 | this.f91107p0;
    }

    public final byte y0() {
        return this.f91102k0;
    }

    public void z(boolean z10) {
        this.f91116y0 = z10;
    }

    public final int z0() {
        return this.f91107p0;
    }
}
