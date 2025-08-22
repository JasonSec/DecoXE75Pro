package jcifs.internal.smb1.net;

import java.io.UnsupportedEncodingException;
import jcifs.internal.smb1.c;
import tl.g;

public class a extends jcifs.internal.smb1.trans.a {

    /* renamed from: q2  reason: collision with root package name */
    public static final int f91175q2 = -1;

    /* renamed from: r2  reason: collision with root package name */
    public static final int f91176r2 = Integer.MIN_VALUE;

    /* renamed from: s2  reason: collision with root package name */
    static final String[] f91177s2 = {"WrLehDO\u0000B16BBDz\u0000", "WrLehDz\u0000B16BBDz\u0000"};

    /* renamed from: n2  reason: collision with root package name */
    String f91178n2;

    /* renamed from: o2  reason: collision with root package name */
    String f91179o2 = null;

    /* renamed from: p2  reason: collision with root package name */
    int f91180p2;

    public a(g gVar, String str, int i10) {
        super(gVar, c.f91083b1, jcifs.internal.smb1.trans.a.f91198h2);
        this.f91178n2 = str;
        this.f91180p2 = i10;
        this.Q1 = "\\PIPE\\LANMAN";
        this.K1 = 8;
        this.L1 = 16384;
        this.M1 = 0;
        this.O1 = 0;
        this.N1 = 5000;
    }

    /* access modifiers changed from: protected */
    public int i1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int j1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int k1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    public void m1(int i10, String str) {
        super.reset();
        this.f91179o2 = str;
    }

    /* access modifiers changed from: protected */
    public int r1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int s1(byte[] bArr, int i10) {
        char c10 = g1() == 104 ? (char) 0 : 1;
        try {
            byte[] bytes = f91177s2[c10].getBytes("ASCII");
            wl.a.f((long) (g1() & 255), bArr, i10);
            int i11 = i10 + 2;
            System.arraycopy(bytes, 0, bArr, i11, bytes.length);
            int length = i11 + bytes.length;
            wl.a.f(1, bArr, length);
            int i12 = length + 2;
            wl.a.f((long) this.L1, bArr, i12);
            int i13 = i12 + 2;
            wl.a.g((long) this.f91180p2, bArr, i13);
            int i14 = i13 + 4;
            int e12 = i14 + e1(this.f91178n2.toUpperCase(), bArr, i14, false);
            if (c10 == 1) {
                e12 += e1(this.f91179o2.toUpperCase(), bArr, e12, false);
            }
            return e12 - i10;
        } catch (UnsupportedEncodingException unused) {
            return 0;
        }
    }

    /* access modifiers changed from: protected */
    public int t1(byte[] bArr, int i10) {
        return 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("NetServerEnum2[");
        sb2.append(super.toString());
        sb2.append(",name=");
        sb2.append(this.Q1);
        sb2.append(",serverTypes=");
        sb2.append(this.f91180p2 == -1 ? "SV_TYPE_ALL" : "SV_TYPE_DOMAIN_ENUM");
        sb2.append("]");
        return new String(sb2.toString());
    }
}
