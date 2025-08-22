package jcifs.internal.smb2.ioctl;

import jcifs.internal.SMBProtocolDecodingException;
import jcifs.internal.smb2.d;
import jcifs.smb.SmbException;
import tl.g;
import tl.i;
import wl.a;

public class b extends d {

    /* renamed from: n1  reason: collision with root package name */
    private final byte[] f91473n1;

    /* renamed from: o1  reason: collision with root package name */
    private int f91474o1;

    /* renamed from: p1  reason: collision with root package name */
    private byte[] f91475p1;

    /* renamed from: q1  reason: collision with root package name */
    private int f91476q1;

    /* renamed from: r1  reason: collision with root package name */
    private i f91477r1;

    /* renamed from: s1  reason: collision with root package name */
    private i f91478s1;

    /* renamed from: t1  reason: collision with root package name */
    private int f91479t1;

    public b(g gVar) {
        super(gVar);
        this.f91473n1 = null;
    }

    public b(g gVar, byte[] bArr) {
        super(gVar);
        this.f91473n1 = bArr;
    }

    public b(g gVar, byte[] bArr, int i10) {
        super(gVar);
        this.f91473n1 = bArr;
        this.f91474o1 = i10;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000b, code lost:
        r1 = r3.f91474o1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001c, code lost:
        r0 = r3.f91474o1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean Q0() {
        /*
            r3 = this;
            int r0 = r3.N0()
            r1 = -1073741811(0xffffffffc000000d, float:-2.000003)
            if (r0 == r1) goto L_0x0035
            if (r0 != r1) goto L_0x0017
            int r1 = r3.f91474o1
            r2 = 1327346(0x1440f2, float:1.860008E-39)
            if (r1 == r2) goto L_0x0035
            r2 = 1343730(0x1480f2, float:1.882967E-39)
            if (r1 == r2) goto L_0x0035
        L_0x0017:
            r1 = -2147483643(0xffffffff80000005, float:-7.0E-45)
            if (r0 != r1) goto L_0x002d
            int r0 = r3.f91474o1
            r1 = 1163287(0x11c017, float:1.630112E-39)
            if (r0 == r1) goto L_0x0035
            r1 = 1130508(0x11400c, float:1.584179E-39)
            if (r0 == r1) goto L_0x0035
            r1 = 393620(0x60194, float:5.51579E-40)
            if (r0 == r1) goto L_0x0035
        L_0x002d:
            boolean r0 = super.Q0()
            if (r0 == 0) goto L_0x0035
            r0 = 1
            goto L_0x0036
        L_0x0035:
            r0 = 0
        L_0x0036:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.internal.smb2.ioctl.b.Q0():boolean");
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        int a10 = a.a(bArr, i10);
        if (a10 == 9) {
            return super.U0(bArr, i10);
        }
        if (a10 == 49) {
            int i11 = i10 + 4;
            this.f91474o1 = a.b(bArr, i11);
            int i12 = i11 + 4;
            byte[] bArr2 = new byte[16];
            this.f91475p1 = bArr2;
            System.arraycopy(bArr, i12, bArr2, 0, 16);
            int i13 = i12 + 16;
            int b10 = a.b(bArr, i13) + H0();
            int i14 = i13 + 4;
            int b11 = a.b(bArr, i14);
            int i15 = i14 + 4;
            int b12 = a.b(bArr, i15) + H0();
            int i16 = i15 + 4;
            int b13 = a.b(bArr, i16);
            int i17 = i16 + 4;
            this.f91476q1 = a.b(bArr, i17);
            int i18 = i17 + 4 + 4;
            this.f91478s1 = i1();
            this.f91477r1 = this.f91473n1 == null ? j1() : null;
            i iVar = this.f91478s1;
            if (iVar != null) {
                iVar.f(bArr, b10, b11);
            }
            int max = Math.max(b10 + b11, i18);
            byte[] bArr3 = this.f91473n1;
            if (bArr3 == null) {
                i iVar2 = this.f91477r1;
                if (iVar2 != null) {
                    iVar2.f(bArr, b12, b13);
                }
            } else if (b13 <= bArr3.length) {
                System.arraycopy(bArr, b12, bArr3, 0, b13);
            } else {
                throw new SMBProtocolDecodingException("Output length exceeds buffer size");
            }
            this.f91479t1 = b13;
            return Math.max(b12 + b13, max) - i10;
        }
        throw new SMBProtocolDecodingException("Expected structureSize = 49");
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public i i1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public i j1() {
        switch (this.f91474o1) {
            case a.f91456r1 /*393620*/:
                return new jcifs.internal.dfs.d();
            case a.f91457s1 /*1130508*/:
                return new f();
            case a.f91462x1 /*1310840*/:
                return new g();
            case a.F1 /*1311236*/:
                return new i();
            case a.f91460v1 /*1327346*/:
            case a.f91464z1 /*1343730*/:
                return new c();
            default:
                return null;
        }
    }

    public int k1() {
        return this.f91474o1;
    }

    public byte[] l1() {
        return this.f91475p1;
    }

    public i m1() {
        return this.f91478s1;
    }

    public int n1() {
        return this.f91476q1;
    }

    public i o1() {
        return this.f91477r1;
    }

    public <T extends i> T p1(Class<T> cls) throws SmbException {
        T o12 = o1();
        if (o12 == null) {
            throw new SmbException("Failed to decode output data");
        } else if (cls.isAssignableFrom(o12.getClass())) {
            return o12;
        } else {
            throw new SmbException("Incompatible response data " + o12.getClass());
        }
    }

    public int q1() {
        return this.f91479t1;
    }
}
