package jcifs.netbios;

import com.alibaba.android.arouter.utils.b;
import java.net.InetAddress;
import java.net.UnknownHostException;
import tl.d;
import tl.p;
import tl.q;

public final class g implements p {

    /* renamed from: l  reason: collision with root package name */
    public static final String f91672l = "*\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000";

    /* renamed from: m  reason: collision with root package name */
    public static final String f91673m = "\u0001\u0002__MSBROWSE__\u0002";

    /* renamed from: n  reason: collision with root package name */
    public static final String f91674n = "*SMBSERVER     ";

    /* renamed from: o  reason: collision with root package name */
    public static final int f91675o = 0;

    /* renamed from: p  reason: collision with root package name */
    public static final int f91676p = 1;

    /* renamed from: q  reason: collision with root package name */
    public static final int f91677q = 2;

    /* renamed from: r  reason: collision with root package name */
    public static final int f91678r = 3;

    /* renamed from: s  reason: collision with root package name */
    public static final byte[] f91679s = {0, 0, 0, 0, 0, 0};

    /* renamed from: a  reason: collision with root package name */
    b f91680a;

    /* renamed from: b  reason: collision with root package name */
    int f91681b;

    /* renamed from: c  reason: collision with root package name */
    int f91682c;

    /* renamed from: d  reason: collision with root package name */
    boolean f91683d;

    /* renamed from: e  reason: collision with root package name */
    boolean f91684e;

    /* renamed from: f  reason: collision with root package name */
    boolean f91685f;

    /* renamed from: g  reason: collision with root package name */
    boolean f91686g;

    /* renamed from: h  reason: collision with root package name */
    boolean f91687h;

    /* renamed from: i  reason: collision with root package name */
    boolean f91688i;

    /* renamed from: j  reason: collision with root package name */
    byte[] f91689j;

    /* renamed from: k  reason: collision with root package name */
    String f91690k;

    g(b bVar, int i10, boolean z10, int i11) {
        this.f91680a = bVar;
        this.f91681b = i10;
        this.f91683d = z10;
        this.f91682c = i11;
    }

    g(b bVar, int i10, boolean z10, int i11, boolean z11, boolean z12, boolean z13, boolean z14, byte[] bArr) {
        this.f91680a = bVar;
        this.f91681b = i10;
        this.f91683d = z10;
        this.f91682c = i11;
        this.f91684e = z11;
        this.f91685f = z12;
        this.f91686g = z13;
        this.f91687h = z14;
        this.f91689j = bArr;
        this.f91688i = true;
    }

    public int a() {
        return this.f91680a.f91605c;
    }

    public boolean b(d dVar) throws UnknownHostException {
        o(dVar);
        return this.f91687h;
    }

    public int c(d dVar) throws UnknownHostException {
        n(dVar);
        return this.f91682c;
    }

    public boolean d(d dVar) throws UnknownHostException {
        o(dVar);
        return this.f91684e;
    }

    public InetAddress e() throws UnknownHostException {
        return q();
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof g) && ((g) obj).f91681b == this.f91681b;
    }

    public boolean f(d dVar) throws UnknownHostException {
        o(dVar);
        return this.f91686g;
    }

    public String g() {
        return ((this.f91681b >>> 24) & 255) + b.f17338h + ((this.f91681b >>> 16) & 255) + b.f17338h + ((this.f91681b >>> 8) & 255) + b.f17338h + ((this.f91681b >>> 0) & 255);
    }

    public q getName() {
        return this.f91680a;
    }

    public boolean h(d dVar) throws UnknownHostException {
        o(dVar);
        return this.f91685f;
    }

    public int hashCode() {
        return this.f91681b;
    }

    public String i() {
        return this.f91680a.c() ? g() : this.f91680a.f91603a;
    }

    public boolean j(d dVar) throws UnknownHostException {
        n(dVar);
        return this.f91683d;
    }

    public String k() {
        String str = this.f91680a.f91603a;
        this.f91690k = str;
        int i10 = 0;
        if (!Character.isDigit(str.charAt(0))) {
            switch (this.f91680a.f91605c) {
                case 27:
                case 28:
                case 29:
                    break;
            }
        } else {
            int length = this.f91690k.length();
            char[] charArray = this.f91690k.toCharArray();
            int i11 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                int i12 = i10 + 1;
                if (Character.isDigit(charArray[i10])) {
                    if (i12 == length && i11 == 3) {
                        break;
                    } else if (i12 >= length || charArray[i12] != '.') {
                        i10 = i12;
                    } else {
                        i11++;
                        i10 = i12 + 1;
                    }
                } else {
                    break;
                }
            }
        }
        this.f91690k = f91674n;
        return this.f91690k;
    }

    public String l(d dVar) {
        String str = this.f91690k;
        if (str == this.f91680a.f91603a) {
            this.f91690k = f91674n;
        } else {
            if (f91674n.equals(str)) {
                try {
                    p[] n10 = dVar.g().n(this);
                    if (a() == 29) {
                        for (int i10 = 0; i10 < n10.length; i10++) {
                            if (n10[i10].a() == 32) {
                                return n10[i10].i();
                            }
                        }
                        return null;
                    } else if (this.f91688i) {
                        this.f91690k = null;
                        return i();
                    }
                } catch (UnknownHostException unused) {
                }
            }
            this.f91690k = null;
        }
        return this.f91690k;
    }

    public byte[] m(d dVar) throws UnknownHostException {
        o(dVar);
        return this.f91689j;
    }

    /* access modifiers changed from: package-private */
    public void n(d dVar) throws UnknownHostException {
        if (this.f91680a.c()) {
            dVar.g().m(this);
        }
    }

    /* access modifiers changed from: package-private */
    public void o(d dVar) throws UnknownHostException {
        if (!this.f91688i) {
            dVar.g().m(this);
        }
    }

    public byte[] p() {
        int i10 = this.f91681b;
        return new byte[]{(byte) ((i10 >>> 24) & 255), (byte) ((i10 >>> 16) & 255), (byte) ((i10 >>> 8) & 255), (byte) (i10 & 255)};
    }

    public InetAddress q() throws UnknownHostException {
        return InetAddress.getByName(g());
    }

    public String toString() {
        return this.f91680a.toString() + com.tplink.tpm5.component.more.wan.b.K + g();
    }

    public <T extends tl.b> T unwrap(Class<T> cls) {
        if (cls.isAssignableFrom(g.class)) {
            return this;
        }
        return null;
    }
}
