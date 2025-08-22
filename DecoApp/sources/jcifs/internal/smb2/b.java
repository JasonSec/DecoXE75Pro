package jcifs.internal.smb2;

import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusInfoType;
import jcifs.internal.SMBProtocolDecodingException;
import jcifs.smb.SmbException;
import jcifs.util.e;
import tl.g;
import ul.d;
import ul.h;
import wl.a;

public abstract class b implements ul.b {
    protected static final short H0 = 0;
    protected static final short I0 = 1;
    protected static final short J0 = 2;
    protected static final short K0 = 3;
    protected static final short L0 = 4;
    protected static final short M0 = 5;
    protected static final short N0 = 6;
    protected static final short O0 = 7;
    protected static final short P0 = 8;
    protected static final short Q0 = 9;
    protected static final short R0 = 10;
    protected static final short S0 = 11;
    protected static final short T0 = 12;
    protected static final short U0 = 13;
    protected static final short V0 = 14;
    protected static final short W0 = 15;
    protected static final short X0 = 16;
    protected static final short Y0 = 17;
    protected static final short Z0 = 18;

    /* renamed from: a1  reason: collision with root package name */
    public static final int f91273a1 = 1;

    /* renamed from: b1  reason: collision with root package name */
    public static final int f91274b1 = 2;

    /* renamed from: c1  reason: collision with root package name */
    public static final int f91275c1 = 4;

    /* renamed from: d1  reason: collision with root package name */
    public static final int f91276d1 = 8;

    /* renamed from: e1  reason: collision with root package name */
    public static final int f91277e1 = 112;

    /* renamed from: f1  reason: collision with root package name */
    public static final int f91278f1 = 268435456;

    /* renamed from: g1  reason: collision with root package name */
    public static final int f91279g1 = 536870912;
    private long A0;
    private long B0;
    private byte C0;
    private byte[] D0;
    private boolean E0;
    private byte[] F0;
    private b G0;

    /* renamed from: j0  reason: collision with root package name */
    private int f91280j0;

    /* renamed from: k0  reason: collision with root package name */
    private int f91281k0;

    /* renamed from: l0  reason: collision with root package name */
    private int f91282l0;

    /* renamed from: m0  reason: collision with root package name */
    private int f91283m0;

    /* renamed from: n0  reason: collision with root package name */
    private int f91284n0;

    /* renamed from: o0  reason: collision with root package name */
    private int f91285o0;

    /* renamed from: p0  reason: collision with root package name */
    private byte[] f91286p0 = new byte[16];

    /* renamed from: q0  reason: collision with root package name */
    private i f91287q0 = null;

    /* renamed from: r0  reason: collision with root package name */
    private g f91288r0;

    /* renamed from: s0  reason: collision with root package name */
    private int f91289s0;

    /* renamed from: t0  reason: collision with root package name */
    private int f91290t0;

    /* renamed from: u0  reason: collision with root package name */
    private int f91291u0;

    /* renamed from: v0  reason: collision with root package name */
    private int f91292v0;

    /* renamed from: w0  reason: collision with root package name */
    private int f91293w0;

    /* renamed from: x0  reason: collision with root package name */
    private boolean f91294x0;

    /* renamed from: y0  reason: collision with root package name */
    private int f91295y0;

    /* renamed from: z0  reason: collision with root package name */
    private long f91296z0;

    protected b(g gVar) {
        this.f91288r0 = gVar;
    }

    protected b(g gVar, int i10) {
        this.f91288r0 = gVar;
        this.f91280j0 = i10;
    }

    protected static final int b1(int i10) {
        return c1(i10, 0);
    }

    protected static final int c1(int i10, int i11) {
        int i12 = (i10 % 8) - i11;
        if (i12 == 0) {
            return i10;
        }
        if (i12 < 0) {
            i12 += 8;
        }
        return (i10 + 8) - i12;
    }

    /* access modifiers changed from: protected */
    public g A0() {
        return this.f91288r0;
    }

    public final int B0() {
        return this.f91291u0;
    }

    public final int C0() {
        return this.f91289s0;
    }

    /* renamed from: D0 */
    public i c() {
        return this.f91287q0;
    }

    public final byte E0() {
        return this.C0;
    }

    public final byte[] F0() {
        return this.D0;
    }

    public boolean G() {
        return this.E0;
    }

    public final int G0() {
        return this.f91281k0;
    }

    public final int H0() {
        return this.f91283m0;
    }

    public final int I0() {
        return this.f91282l0;
    }

    /* access modifiers changed from: protected */
    public b J0() {
        return this.G0;
    }

    public void K(d dVar) {
    }

    public final int K0() {
        return this.f91292v0;
    }

    /* renamed from: L0 */
    public d f() {
        return null;
    }

    public long M0() {
        return this.B0;
    }

    public final int N0() {
        return this.f91290t0;
    }

    public void O(int i10) {
    }

    public final int O0() {
        return this.f91295y0;
    }

    public void P() {
        this.E0 = true;
    }

    /* access modifiers changed from: protected */
    public void P0(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        return N0() != 0;
    }

    public void R(byte[] bArr) {
        this.F0 = bArr;
    }

    /* access modifiers changed from: package-private */
    public boolean R0() {
        return (this.f91281k0 & 1) == 1;
    }

    /* access modifiers changed from: protected */
    public final int S0(int i10) {
        int i11 = (i10 - this.f91283m0) % 8;
        if (i11 == 0) {
            return 0;
        }
        return 8 - i11;
    }

    /* access modifiers changed from: protected */
    public abstract int T0(byte[] bArr, int i10) throws SMBProtocolDecodingException;

    /* access modifiers changed from: protected */
    public int U0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        if (a.a(bArr, i10) == 9) {
            this.C0 = bArr[i10 + 2];
            int i11 = i10 + 4;
            int b10 = a.b(bArr, i11);
            int i12 = i11 + 4;
            if (b10 > 0) {
                byte[] bArr2 = new byte[b10];
                this.D0 = bArr2;
                System.arraycopy(bArr, i12, bArr2, 0, b10);
                i12 += b10;
            }
            return i12 - i10;
        }
        throw new SMBProtocolDecodingException("Error structureSize should be 9");
    }

    /* access modifiers changed from: protected */
    public int V0(byte[] bArr, int i10) {
        a.b(bArr, i10);
        int i11 = i10 + 4;
        a.a(bArr, i11);
        this.f91289s0 = a.a(bArr, i11 + 2);
        int i12 = i11 + 4;
        this.f91290t0 = a.b(bArr, i12);
        int i13 = i12 + 4;
        this.f91280j0 = a.a(bArr, i13);
        this.f91291u0 = a.a(bArr, i13 + 2);
        int i14 = i13 + 4;
        this.f91281k0 = a.b(bArr, i14);
        int i15 = i14 + 4;
        this.f91292v0 = a.b(bArr, i15);
        int i16 = i15 + 4;
        this.f91296z0 = a.c(bArr, i16);
        int i17 = i16 + 8;
        if ((this.f91281k0 & 2) == 2) {
            this.f91294x0 = true;
            this.A0 = a.c(bArr, i17);
            int i18 = i17 + 8;
            this.B0 = a.c(bArr, i18);
            System.arraycopy(bArr, i18 + 8, this.f91286p0, 0, 16);
            return 64;
        }
        this.f91294x0 = false;
        int i19 = i17 + 4;
        this.f91295y0 = a.b(bArr, i19);
        int i20 = i19 + 4;
        this.B0 = a.c(bArr, i20);
        System.arraycopy(bArr, i20 + 8, this.f91286p0, 0, 16);
        return 64;
    }

    public byte[] W() {
        return this.F0;
    }

    public final void W0(long j10) {
        this.A0 = j10;
    }

    public final void X0(int i10) {
        this.f91291u0 = i10;
    }

    public final void Y(long j10) {
        this.B0 = j10;
        b bVar = this.G0;
        if (bVar != null) {
            bVar.Y(j10);
        }
    }

    /* access modifiers changed from: protected */
    public void Y0(b bVar) {
        this.G0 = bVar;
    }

    public void Z0(int i10) {
        this.f91293w0 = i10;
    }

    public final void a1(int i10) {
        this.f91295y0 = i10;
        b bVar = this.G0;
        if (bVar != null) {
            bVar.a1(i10);
        }
    }

    public void b0(h hVar) {
        this.f91287q0 = (i) hVar;
        b bVar = this.G0;
        if (bVar != null) {
            bVar.b0(hVar);
        }
    }

    public final int c0() {
        return this.f91280j0;
    }

    /* access modifiers changed from: protected */
    public abstract int d1(byte[] bArr, int i10);

    /* access modifiers changed from: protected */
    public int e1(byte[] bArr, int i10) {
        byte[] bArr2 = a.f98453b;
        System.arraycopy(bArr2, 0, bArr, i10, bArr2.length);
        a.f((long) this.f91289s0, bArr, i10 + 6);
        a.f((long) this.f91280j0, bArr, i10 + 12);
        a.f((long) this.f91291u0, bArr, i10 + 14);
        a.g((long) this.f91281k0, bArr, i10 + 16);
        a.g((long) this.f91292v0, bArr, i10 + 20);
        a.h(this.f91296z0, bArr, i10 + 24);
        if (this.f91294x0) {
            a.h(this.A0, bArr, i10 + 32);
        } else {
            a.g((long) this.f91295y0, bArr, i10 + 36);
        }
        a.h(this.B0, bArr, i10 + 40);
        return 64;
    }

    public boolean equals(Object obj) {
        return (obj instanceof b) && ((b) obj).f91296z0 == this.f91296z0;
    }

    public final long h() {
        return this.f91296z0;
    }

    public int hashCode() {
        return (int) this.f91296z0;
    }

    public final void j(long j10) {
        this.f91296z0 = j10;
    }

    public final void l0(int i10) {
        this.f91280j0 = i10;
    }

    public int m0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        return y0(bArr, i10, false);
    }

    public int p(byte[] bArr, int i10) {
        this.f91283m0 = i10;
        int e12 = e1(bArr, i10) + i10;
        int d12 = d1(bArr, e12);
        this.f91285o0 = d12;
        int i11 = e12 + d12;
        int S02 = i11 + S0(i11);
        int i12 = S02 - i10;
        this.f91282l0 = i12;
        b bVar = this.G0;
        if (bVar != null) {
            a.g((long) i12, bArr, i10 + 20);
            i12 += (bVar.p(bArr, S02) + S02) - S02;
        }
        i iVar = this.f91287q0;
        if (iVar != null) {
            iVar.b(bArr, this.f91283m0, this.f91282l0, this, f());
        }
        if (G()) {
            byte[] bArr2 = new byte[i12];
            this.F0 = bArr2;
            System.arraycopy(bArr, i10, bArr2, 0, i12);
        }
        return i12;
    }

    public boolean p0() {
        return this.f91294x0;
    }

    public void reset() {
        this.f91281k0 = 0;
        this.f91287q0 = null;
        this.B0 = 0;
        this.f91295y0 = 0;
    }

    public String toString() {
        String str;
        switch (this.f91280j0) {
            case 0:
                str = "SMB2_NEGOTIATE";
                break;
            case 1:
                str = "SMB2_SESSION_SETUP";
                break;
            case 2:
                str = "SMB2_LOGOFF";
                break;
            case 3:
                str = "SMB2_TREE_CONNECT";
                break;
            case 4:
                str = "SMB2_TREE_DISCONNECT";
                break;
            case 5:
                str = "SMB2_CREATE";
                break;
            case 6:
                str = "SMB2_CLOSE";
                break;
            case 7:
                str = "SMB2_FLUSH";
                break;
            case 8:
                str = "SMB2_READ";
                break;
            case 9:
                str = "SMB2_WRITE";
                break;
            case 10:
                str = "SMB2_LOCK";
                break;
            case 11:
                str = "SMB2_IOCTL";
                break;
            case 12:
                str = "SMB2_CANCEL";
                break;
            case 13:
                str = "SMB2_ECHO";
                break;
            case 14:
                str = "SMB2_QUERY_DIRECTORY";
                break;
            case 15:
                str = "SMB2_CHANGE_NOTIFY";
                break;
            case 16:
                str = "SMB2_QUERY_INFO";
                break;
            case 17:
                str = "SMB2_SET_INFO";
                break;
            case 18:
                str = "SMB2_OPLOCK_BREAK";
                break;
            default:
                str = AntivirusInfoType.UNKNOWN;
                break;
        }
        int i10 = this.f91290t0;
        String messageByCode = i10 == 0 ? "0" : SmbException.getMessageByCode(i10);
        return new String("command=" + str + ",status=" + messageByCode + ",flags=0x" + e.c(this.f91281k0, 4) + ",mid=" + this.f91296z0 + ",wordCount=" + this.f91284n0 + ",byteCount=" + this.f91285o0);
    }

    public final void v0(int i10) {
        this.f91281k0 = i10 | this.f91281k0;
    }

    public boolean w0(b bVar) {
        b bVar2 = this.G0;
        if (bVar2 != null) {
            return bVar2.w0(bVar);
        }
        bVar.v0(4);
        this.G0 = bVar;
        return true;
    }

    public final void x0(int i10) {
        this.f91281k0 = (~i10) & this.f91281k0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0047 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int y0(byte[] r4, int r5, boolean r6) throws jcifs.internal.SMBProtocolDecodingException {
        /*
            r3 = this;
            r3.f91283m0 = r5
            int r0 = r3.V0(r4, r5)
            int r0 = r0 + r5
            boolean r1 = r3.Q0()
            if (r1 == 0) goto L_0x0012
            int r1 = r3.U0(r4, r0)
            goto L_0x0016
        L_0x0012:
            int r1 = r3.T0(r4, r0)
        L_0x0016:
            int r0 = r0 + r1
            int r1 = r0 - r5
            r3.f91282l0 = r1
            int r2 = r3.f91292v0
            if (r2 == 0) goto L_0x0025
            int r6 = r3.S0(r0)
        L_0x0023:
            int r1 = r1 + r6
            goto L_0x002f
        L_0x0025:
            if (r6 == 0) goto L_0x002f
            if (r2 != 0) goto L_0x002f
            int r6 = r3.f91293w0
            if (r6 <= 0) goto L_0x002f
            int r6 = r6 - r1
            goto L_0x0023
        L_0x002f:
            r3.P0(r4, r5, r1)
            int r4 = r3.f91292v0
            if (r4 == 0) goto L_0x0047
            jcifs.internal.smb2.b r5 = r3.G0
            if (r5 == 0) goto L_0x0047
            int r4 = r4 % 8
            if (r4 != 0) goto L_0x003f
            goto L_0x0047
        L_0x003f:
            jcifs.internal.SMBProtocolDecodingException r4 = new jcifs.internal.SMBProtocolDecodingException
            java.lang.String r5 = "Chained command is not aligned"
            r4.<init>((java.lang.String) r5)
            throw r4
        L_0x0047:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.internal.smb2.b.y0(byte[], int, boolean):int");
    }

    public void z(boolean z10) {
    }

    public final long z0() {
        return this.A0;
    }
}
