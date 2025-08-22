package jcifs.internal.smb1.trans2;

import jcifs.internal.SMBProtocolDecodingException;
import jcifs.internal.smb1.c;
import tl.g;
import wl.a;

public class b extends jcifs.internal.smb1.trans.b {
    static final int Z1 = 1;

    /* renamed from: a2  reason: collision with root package name */
    static final int f91255a2 = 2;

    /* renamed from: b2  reason: collision with root package name */
    static final int f91256b2 = 3;

    /* renamed from: c2  reason: collision with root package name */
    static final int f91257c2 = 257;

    /* renamed from: d2  reason: collision with root package name */
    static final int f91258d2 = 258;

    /* renamed from: e2  reason: collision with root package name */
    static final int f91259e2 = 259;

    /* renamed from: f2  reason: collision with root package name */
    static final int f91260f2 = 260;
    private int S1;
    private boolean T1;
    private int U1;
    private int V1;
    private int W1;
    private String X1;
    private int Y1;

    public b(g gVar) {
        super(gVar, c.f91090i1, (byte) 1);
    }

    public final int A1() {
        return this.S1;
    }

    public final boolean B1() {
        return this.T1;
    }

    /* access modifiers changed from: protected */
    public int l1(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
        this.W1 = this.V1 + i10;
        vl.c[] cVarArr = new vl.c[g1()];
        for (int i12 = 0; i12 < g1(); i12++) {
            vl.c cVar = new vl.c(w0(), J0());
            cVarArr[i12] = cVar;
            cVar.f(bArr, i10, i11);
            if (this.W1 >= i10 && (cVar.g() == 0 || this.W1 < cVar.g() + i10)) {
                this.X1 = cVar.a();
                this.Y1 = cVar.T();
            }
            i10 += cVar.g();
        }
        s1(cVarArr);
        return f1();
    }

    /* access modifiers changed from: protected */
    public int m1(byte[] bArr, int i10, int i11) {
        int i12;
        boolean z10 = true;
        if (j1() == 1) {
            this.S1 = a.a(bArr, i10);
            i12 = i10 + 2;
        } else {
            i12 = i10;
        }
        r1(a.a(bArr, i12));
        int i13 = i12 + 2;
        if ((bArr[i13] & 1) != 1) {
            z10 = false;
        }
        this.T1 = z10;
        int i14 = i13 + 2;
        this.U1 = a.a(bArr, i14);
        int i15 = i14 + 2;
        this.V1 = a.a(bArr, i15);
        return (i15 + 2) - i10;
    }

    /* access modifiers changed from: protected */
    public int n1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    public String toString() {
        String str = j1() == 1 ? "Trans2FindFirst2Response[" : "Trans2FindNext2Response[";
        return new String(str + super.toString() + ",sid=" + this.S1 + ",searchCount=" + g1() + ",isEndOfSearch=" + this.T1 + ",eaErrorOffset=" + this.U1 + ",lastNameOffset=" + this.V1 + ",lastName=" + this.X1 + "]");
    }

    /* access modifiers changed from: protected */
    public int v1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int w1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int x1(byte[] bArr, int i10) {
        return 0;
    }

    public final String y1() {
        return this.X1;
    }

    public final int z1() {
        return this.Y1;
    }
}
