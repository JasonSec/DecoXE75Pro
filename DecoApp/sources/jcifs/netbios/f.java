package jcifs.netbios;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.net.InetAddress;
import jcifs.util.e;
import tl.g;

abstract class f {
    static final int A = 0;
    static final int B = 7;
    static final int C = 1;
    static final int D = 2;
    static final int E = 4;
    static final int F = 5;
    static final int G = 6;
    static final int H = 7;
    static final int I = 2097153;
    static final int J = 2162689;
    static final int K = 32;
    static final int L = 33;
    static final int M = 1;
    static final int N = 1;
    static final int O = 2;
    static final int P = 10;
    static final int Q = 12;
    static final int R = 2;
    static final int S = 4;
    static final int T = 6;
    static final int U = 8;
    static final int V = 10;

    /* renamed from: a  reason: collision with root package name */
    int f91646a;

    /* renamed from: b  reason: collision with root package name */
    g[] f91647b;

    /* renamed from: c  reason: collision with root package name */
    int f91648c;

    /* renamed from: d  reason: collision with root package name */
    int f91649d;

    /* renamed from: e  reason: collision with root package name */
    int f91650e;

    /* renamed from: f  reason: collision with root package name */
    int f91651f = 1;

    /* renamed from: g  reason: collision with root package name */
    int f91652g;

    /* renamed from: h  reason: collision with root package name */
    int f91653h;

    /* renamed from: i  reason: collision with root package name */
    int f91654i;

    /* renamed from: j  reason: collision with root package name */
    boolean f91655j;

    /* renamed from: k  reason: collision with root package name */
    boolean f91656k;

    /* renamed from: l  reason: collision with root package name */
    boolean f91657l;

    /* renamed from: m  reason: collision with root package name */
    boolean f91658m;

    /* renamed from: n  reason: collision with root package name */
    boolean f91659n = true;

    /* renamed from: o  reason: collision with root package name */
    boolean f91660o;

    /* renamed from: p  reason: collision with root package name */
    boolean f91661p = true;

    /* renamed from: q  reason: collision with root package name */
    b f91662q;

    /* renamed from: r  reason: collision with root package name */
    b f91663r;

    /* renamed from: s  reason: collision with root package name */
    int f91664s;

    /* renamed from: t  reason: collision with root package name */
    int f91665t = 1;

    /* renamed from: u  reason: collision with root package name */
    int f91666u;

    /* renamed from: v  reason: collision with root package name */
    int f91667v;

    /* renamed from: w  reason: collision with root package name */
    int f91668w;

    /* renamed from: x  reason: collision with root package name */
    int f91669x;

    /* renamed from: y  reason: collision with root package name */
    InetAddress f91670y;

    /* renamed from: z  reason: collision with root package name */
    protected g f91671z;

    f(g gVar) {
        this.f91671z = gVar;
    }

    static int c(byte[] bArr, int i10) {
        return ((bArr[i10] & 255) << 8) + (bArr[i10 + 1] & 255);
    }

    static int d(byte[] bArr, int i10) {
        return ((bArr[i10] & 255) << BinaryMemcacheOpcodes.FLUSHQ) + ((bArr[i10 + 1] & 255) << 16) + ((bArr[i10 + 2] & 255) << 8) + (bArr[i10 + 3] & 255);
    }

    static int e(byte[] bArr, int i10) {
        return c(bArr, i10);
    }

    static void l(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) ((i10 >> 8) & 255);
        bArr[i11 + 1] = (byte) (i10 & 255);
    }

    static void m(int i10, byte[] bArr, int i11) {
        int i12 = i11 + 1;
        bArr[i11] = (byte) ((i10 >> 24) & 255);
        int i13 = i12 + 1;
        bArr[i12] = (byte) ((i10 >> 16) & 255);
        bArr[i13] = (byte) ((i10 >> 8) & 255);
        bArr[i13 + 1] = (byte) (i10 & 255);
    }

    /* access modifiers changed from: package-private */
    public abstract int a(byte[] bArr, int i10);

    /* access modifiers changed from: package-private */
    public int b(byte[] bArr, int i10) {
        this.f91648c = c(bArr, i10);
        int i11 = i10 + 2;
        byte b10 = bArr[i11];
        boolean z10 = false;
        this.f91656k = (b10 & 128) != 0;
        this.f91649d = (b10 & 120) >> 3;
        this.f91657l = (b10 & 4) != 0;
        this.f91658m = (b10 & 2) != 0;
        this.f91659n = (b10 & 1) != 0;
        byte b11 = bArr[i11 + 1];
        this.f91660o = (b11 & 128) != 0;
        if ((b11 & 16) != 0) {
            z10 = true;
        }
        this.f91661p = z10;
        this.f91650e = b11 & BinaryMemcacheOpcodes.PREPEND;
        this.f91651f = c(bArr, i10 + 4);
        this.f91652g = c(bArr, i10 + 6);
        this.f91653h = c(bArr, i10 + 8);
        this.f91654i = c(bArr, i10 + 10);
        return 12;
    }

    /* access modifiers changed from: package-private */
    public int f(byte[] bArr, int i10) {
        int e10 = this.f91662q.e(bArr, i10) + i10;
        this.f91664s = c(bArr, e10);
        int i11 = e10 + 2;
        this.f91665t = c(bArr, i11);
        return (i11 + 2) - i10;
    }

    /* access modifiers changed from: package-private */
    public abstract int g(byte[] bArr, int i10);

    /* access modifiers changed from: package-private */
    public int h(byte[] bArr, int i10) {
        int i11;
        if ((bArr[i10] & 192) == 192) {
            this.f91663r = this.f91662q;
            i11 = i10 + 2;
        } else {
            i11 = this.f91663r.e(bArr, i10) + i10;
        }
        this.f91666u = c(bArr, i11);
        int i12 = i11 + 2;
        this.f91667v = c(bArr, i12);
        int i13 = i12 + 2;
        this.f91668w = d(bArr, i13);
        int i14 = i13 + 4;
        int c10 = c(bArr, i14);
        this.f91669x = c10;
        int i15 = i14 + 2;
        this.f91647b = new g[(c10 / 6)];
        int i16 = c10 + i15;
        int i17 = 0;
        while (true) {
            this.f91646a = i17;
            if (i15 >= i16) {
                return i15 - i10;
            }
            i15 += g(bArr, i15);
            i17 = this.f91646a + 1;
        }
    }

    /* access modifiers changed from: package-private */
    public int i(byte[] bArr, int i10) {
        int b10 = b(bArr, i10) + i10;
        return (b10 + a(bArr, b10)) - i10;
    }

    /* access modifiers changed from: package-private */
    public abstract int j(byte[] bArr, int i10);

    /* access modifiers changed from: package-private */
    public int k(byte[] bArr, int i10) {
        l(this.f91648c, bArr, i10);
        int i11 = i10 + 2;
        int i12 = 128;
        int i13 = 0;
        bArr[i11] = (byte) ((this.f91656k ? 128 : 0) + ((this.f91649d << 3) & 120) + (this.f91657l ? 4 : 0) + (this.f91658m ? 2 : 0) + (this.f91659n ? 1 : 0));
        int i14 = i11 + 1;
        if (!this.f91660o) {
            i12 = 0;
        }
        if (this.f91661p) {
            i13 = 16;
        }
        bArr[i14] = (byte) (i12 + i13 + (this.f91650e & 15));
        l(this.f91651f, bArr, i10 + 4);
        l(this.f91652g, bArr, i10 + 6);
        l(this.f91653h, bArr, i10 + 8);
        l(this.f91654i, bArr, i10 + 10);
        return 12;
    }

    /* access modifiers changed from: package-private */
    public int n(byte[] bArr, int i10) {
        int g10 = this.f91662q.g(bArr, i10) + i10;
        l(this.f91664s, bArr, g10);
        int i11 = g10 + 2;
        l(this.f91665t, bArr, i11);
        return (i11 + 2) - i10;
    }

    /* access modifiers changed from: package-private */
    public abstract int o(byte[] bArr, int i10);

    /* access modifiers changed from: package-private */
    public int p(byte[] bArr, int i10) {
        int i11;
        b bVar = this.f91663r;
        if (bVar == this.f91662q) {
            int i12 = i10 + 1;
            bArr[i10] = -64;
            i11 = i12 + 1;
            bArr[i12] = 12;
        } else {
            i11 = i10 + bVar.g(bArr, i10);
        }
        l(this.f91666u, bArr, i11);
        int i13 = i11 + 2;
        l(this.f91667v, bArr, i13);
        int i14 = i13 + 2;
        m(this.f91668w, bArr, i14);
        int i15 = i14 + 4;
        int o10 = o(bArr, i15 + 2);
        this.f91669x = o10;
        l(o10, bArr, i15);
        return (i15 + (this.f91669x + 2)) - i10;
    }

    /* access modifiers changed from: package-private */
    public int q(byte[] bArr, int i10) {
        int k10 = k(bArr, i10) + i10;
        return (k10 + j(bArr, k10)) - i10;
    }

    public String toString() {
        String str;
        String str2;
        String str3;
        int i10 = this.f91649d;
        String num = i10 != 0 ? i10 != 7 ? Integer.toString(i10) : "WACK" : "QUERY";
        int i11 = this.f91650e;
        if (i11 == 1) {
            str = "FMT_ERR";
        } else if (i11 == 2) {
            str = "SRV_ERR";
        } else if (i11 == 4) {
            str = "IMP_ERR";
        } else if (i11 == 5) {
            str = "RFS_ERR";
        } else if (i11 == 6) {
            str = "ACT_ERR";
        } else if (i11 != 7) {
            str = "0x" + e.c(this.f91650e, 1);
        } else {
            str = "CFT_ERR";
        }
        int i12 = this.f91664s;
        String str4 = "NBSTAT";
        if (i12 == 32) {
            str2 = "NB";
        } else if (i12 != 33) {
            str2 = "0x" + e.c(this.f91664s, 4);
        } else {
            str2 = str4;
        }
        int i13 = this.f91666u;
        if (i13 == 1) {
            str4 = "A";
        } else if (i13 == 2) {
            str4 = "NS";
        } else if (i13 == 10) {
            str4 = "NULL";
        } else if (i13 == 32) {
            str4 = "NB";
        } else if (i13 != 33) {
            str4 = "0x" + e.c(this.f91666u, 4);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("nameTrnId=");
        sb2.append(this.f91648c);
        sb2.append(",isResponse=");
        sb2.append(this.f91656k);
        sb2.append(",opCode=");
        sb2.append(num);
        sb2.append(",isAuthAnswer=");
        sb2.append(this.f91657l);
        sb2.append(",isTruncated=");
        sb2.append(this.f91658m);
        sb2.append(",isRecurAvailable=");
        sb2.append(this.f91660o);
        sb2.append(",isRecurDesired=");
        sb2.append(this.f91659n);
        sb2.append(",isBroadcast=");
        sb2.append(this.f91661p);
        sb2.append(",resultCode=");
        sb2.append(str);
        sb2.append(",questionCount=");
        sb2.append(this.f91651f);
        sb2.append(",answerCount=");
        sb2.append(this.f91652g);
        sb2.append(",authorityCount=");
        sb2.append(this.f91653h);
        sb2.append(",additionalCount=");
        sb2.append(this.f91654i);
        sb2.append(",questionName=");
        sb2.append(this.f91662q);
        sb2.append(",questionType=");
        sb2.append(str2);
        sb2.append(",questionClass=");
        String str5 = "IN";
        if (this.f91665t == 1) {
            str3 = str5;
        } else {
            str3 = "0x" + e.c(this.f91665t, 4);
        }
        sb2.append(str3);
        sb2.append(",recordName=");
        sb2.append(this.f91663r);
        sb2.append(",recordType=");
        sb2.append(str4);
        sb2.append(",recordClass=");
        if (this.f91667v != 1) {
            str5 = "0x" + e.c(this.f91667v, 4);
        }
        sb2.append(str5);
        sb2.append(",ttl=");
        sb2.append(this.f91668w);
        sb2.append(",rDataLength=");
        sb2.append(this.f91669x);
        return new String(sb2.toString());
    }
}
