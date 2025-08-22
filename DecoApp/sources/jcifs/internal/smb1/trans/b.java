package jcifs.internal.smb1.trans;

import java.util.Enumeration;
import jcifs.internal.SMBProtocolDecodingException;
import jcifs.internal.smb1.c;
import jcifs.smb.j;
import tl.g;
import wl.a;

public abstract class b extends c implements Enumeration<b> {
    static final int P1 = 61;
    static final int Q1 = 1;
    static final int R1 = 2;
    protected int A1;
    protected int B1;
    protected int C1;
    protected int D1;
    protected int E1;
    protected int F1;
    protected int G1;
    int H1;
    byte I1;
    volatile boolean J1 = true;
    volatile boolean K1 = true;
    byte[] L1;
    private int M1;
    private int N1;
    private j[] O1;

    /* renamed from: t1  reason: collision with root package name */
    private int f91211t1;

    /* renamed from: u1  reason: collision with root package name */
    private int f91212u1;

    /* renamed from: v1  reason: collision with root package name */
    private boolean f91213v1;

    /* renamed from: w1  reason: collision with root package name */
    private boolean f91214w1;

    /* renamed from: x1  reason: collision with root package name */
    protected int f91215x1;

    /* renamed from: y1  reason: collision with root package name */
    protected int f91216y1;

    /* renamed from: z1  reason: collision with root package name */
    protected int f91217z1;

    protected b(g gVar) {
        super(gVar);
    }

    protected b(g gVar, byte b10, byte b11) {
        super(gVar, b10);
        this.I1 = b11;
    }

    /* access modifiers changed from: protected */
    public int K0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        this.f91212u1 = 0;
        this.f91211t1 = 0;
        int i11 = this.f91217z1;
        if (i11 > 0) {
            int i12 = this.A1 - (i10 - this.f91103l0);
            this.f91211t1 = i12;
            int i13 = i10 + i12;
            System.arraycopy(bArr, i13, this.L1, this.F1 + this.B1, i11);
            i10 = i13 + this.f91217z1;
        }
        int i14 = this.H1;
        if (i14 > 0) {
            int i15 = this.C1 - (i10 - this.f91103l0);
            this.f91212u1 = i15;
            System.arraycopy(bArr, i10 + i15, this.L1, this.G1 + this.D1, i14);
        }
        if (!this.f91213v1 && this.B1 + this.f91217z1 == this.f91215x1) {
            this.f91213v1 = true;
        }
        if (!this.f91214w1 && this.D1 + this.H1 == this.f91216y1) {
            this.f91214w1 = true;
        }
        if (this.f91213v1 && this.f91214w1) {
            m1(this.L1, this.F1, this.f91215x1);
            l1(this.L1, this.G1, this.f91216y1);
            this.J1 = false;
        }
        return this.f91211t1 + this.f91217z1 + this.f91212u1 + this.H1;
    }

    /* access modifiers changed from: protected */
    public int M0(byte[] bArr, int i10) {
        int a10 = a.a(bArr, i10);
        this.f91215x1 = a10;
        if (this.G1 == 0) {
            this.G1 = a10;
        }
        int i11 = i10 + 2;
        this.f91216y1 = a.a(bArr, i11);
        int i12 = i11 + 4;
        this.f91217z1 = a.a(bArr, i12);
        int i13 = i12 + 2;
        this.A1 = a.a(bArr, i13);
        int i14 = i13 + 2;
        this.B1 = a.a(bArr, i14);
        int i15 = i14 + 2;
        this.H1 = a.a(bArr, i15);
        int i16 = i15 + 2;
        this.C1 = a.a(bArr, i16);
        int i17 = i16 + 2;
        this.D1 = a.a(bArr, i17);
        int i18 = i17 + 2;
        this.E1 = bArr[i18] & 255;
        return (i18 + 2) - i10;
    }

    /* access modifiers changed from: protected */
    public int a1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public final int f1() {
        return this.H1;
    }

    public final int g1() {
        return this.N1;
    }

    public final j[] h1() {
        return this.O1;
    }

    public boolean hasMoreElements() {
        return this.f91106o0 == 0 && this.J1;
    }

    public final int i1() {
        return this.M1;
    }

    public final byte j1() {
        return this.I1;
    }

    /* renamed from: k1 */
    public b nextElement() {
        if (this.K1) {
            this.K1 = false;
        }
        return this;
    }

    /* access modifiers changed from: protected */
    public abstract int l1(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException;

    public int m0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        int m02 = super.m0(bArr, i10);
        if (this.f91112u0 == 0) {
            K0(bArr, i10 + m02);
        }
        nextElement();
        return m02;
    }

    /* access modifiers changed from: protected */
    public abstract int m1(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException;

    /* access modifiers changed from: protected */
    public abstract int n1(byte[] bArr, int i10, int i11);

    public byte[] o1() {
        byte[] bArr = this.L1;
        this.L1 = null;
        return bArr;
    }

    public void p1(byte[] bArr) {
        this.L1 = bArr;
    }

    public final void q1(int i10) {
        this.H1 = i10;
    }

    /* access modifiers changed from: protected */
    public final void r1(int i10) {
        this.N1 = i10;
    }

    public void reset() {
        super.reset();
        this.G1 = 0;
        this.J1 = true;
        this.K1 = true;
        this.f91214w1 = false;
        this.f91213v1 = false;
    }

    /* access modifiers changed from: protected */
    public final void s1(j[] jVarArr) {
        this.O1 = jVarArr;
    }

    /* access modifiers changed from: protected */
    public final void t1(int i10) {
        this.M1 = i10;
    }

    public String toString() {
        return new String(super.toString() + ",totalParameterCount=" + this.f91215x1 + ",totalDataCount=" + this.f91216y1 + ",parameterCount=" + this.f91217z1 + ",parameterOffset=" + this.A1 + ",parameterDisplacement=" + this.B1 + ",dataCount=" + this.H1 + ",dataOffset=" + this.C1 + ",dataDisplacement=" + this.D1 + ",setupCount=" + this.E1 + ",pad=" + this.f91211t1 + ",pad1=" + this.f91212u1);
    }

    public final void u1(byte b10) {
        this.I1 = b10;
    }

    /* access modifiers changed from: protected */
    public abstract int v1(byte[] bArr, int i10);

    /* access modifiers changed from: protected */
    public abstract int w1(byte[] bArr, int i10);

    /* access modifiers changed from: protected */
    public abstract int x1(byte[] bArr, int i10);
}
