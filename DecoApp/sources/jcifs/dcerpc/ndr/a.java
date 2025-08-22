package jcifs.dcerpc.ndr;

import java.util.HashMap;
import java.util.Map;
import jcifs.util.c;
import jcifs.util.f;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private int f90957a;

    /* renamed from: b  reason: collision with root package name */
    private Map<Object, C0567a> f90958b;

    /* renamed from: c  reason: collision with root package name */
    public byte[] f90959c;

    /* renamed from: d  reason: collision with root package name */
    public int f90960d;

    /* renamed from: e  reason: collision with root package name */
    public int f90961e;

    /* renamed from: f  reason: collision with root package name */
    public int f90962f = 0;

    /* renamed from: g  reason: collision with root package name */
    public a f90963g = this;

    /* renamed from: jcifs.dcerpc.ndr.a$a  reason: collision with other inner class name */
    private static class C0567a {

        /* renamed from: a  reason: collision with root package name */
        final int f90964a;

        /* renamed from: b  reason: collision with root package name */
        private final Object f90965b;

        public C0567a(int i10, Object obj) {
            this.f90964a = i10;
            this.f90965b = obj;
        }
    }

    public a(byte[] bArr, int i10) {
        this.f90959c = bArr;
        this.f90961e = i10;
        this.f90960d = i10;
    }

    private int r(Object obj) {
        if (this.f90958b == null) {
            this.f90958b = new HashMap();
            this.f90957a = 1;
        }
        C0567a aVar = this.f90958b.get(obj);
        if (aVar == null) {
            int i10 = this.f90957a;
            this.f90957a = i10 + 1;
            aVar = new C0567a(i10, obj);
            this.f90958b.put(obj, aVar);
        }
        return aVar.f90964a;
    }

    public void a(int i10) {
        int i11 = this.f90961e + i10;
        this.f90961e = i11;
        int i12 = this.f90960d;
        int i13 = i11 - i12;
        a aVar = this.f90963g;
        if (i13 > aVar.f90962f) {
            aVar.f90962f = i11 - i12;
        }
    }

    public int b(int i10) {
        int i11 = i10 - 1;
        int i12 = this.f90961e - this.f90960d;
        int i13 = ((~i11) & (i12 + i11)) - i12;
        a(i13);
        return i13;
    }

    public int c(int i10, byte b10) {
        int b11 = b(i10);
        for (int i11 = b11; i11 > 0; i11--) {
            this.f90959c[this.f90961e - i11] = b10;
        }
        return b11;
    }

    public long d() {
        b(8);
        long l10 = c.l(this.f90959c, this.f90961e);
        a(8);
        return l10;
    }

    public int e() {
        b(4);
        int j10 = c.j(this.f90959c, this.f90961e);
        a(4);
        return j10;
    }

    public int f() {
        b(2);
        short h10 = c.h(this.f90959c, this.f90961e);
        a(2);
        return h10;
    }

    public int g() {
        byte b10 = this.f90959c[this.f90961e] & 255;
        a(1);
        return b10;
    }

    public String h() throws NdrException {
        String str;
        b(4);
        int i10 = this.f90961e;
        int j10 = c.j(this.f90959c, i10);
        int i11 = i10 + 12;
        if (j10 != 0) {
            int i12 = (j10 - 1) * 2;
            if (i12 < 0 || i12 > 65535) {
                throw new NdrException(NdrException.INVALID_CONFORMANCE);
            }
            str = f.d(this.f90959c, i11, i12);
            i11 += i12 + 2;
        } else {
            str = null;
        }
        a(i11 - this.f90961e);
        return str;
    }

    public a i(int i10) {
        a aVar = new a(this.f90959c, this.f90960d);
        aVar.f90961e = i10;
        aVar.f90963g = this.f90963g;
        return aVar;
    }

    public void j(long j10) {
        b(8);
        c.x(j10, this.f90959c, this.f90961e);
        a(8);
    }

    public void k(int i10) {
        b(4);
        c.v(i10, this.f90959c, this.f90961e);
        a(4);
    }

    public void l(Object obj, int i10) {
        int identityHashCode;
        if (obj == null) {
            identityHashCode = 0;
        } else {
            if (i10 != 1) {
                if (i10 == 2) {
                    identityHashCode = r(obj);
                } else if (i10 != 3) {
                    return;
                }
            }
            identityHashCode = System.identityHashCode(obj);
        }
        k(identityHashCode);
    }

    public void m(int i10) {
        b(2);
        c.t((short) i10, this.f90959c, this.f90961e);
        a(2);
    }

    public void n(int i10) {
        this.f90959c[this.f90961e] = (byte) (i10 & 255);
        a(1);
    }

    public void o(String str) {
        b(4);
        int i10 = this.f90961e;
        int length = str.length();
        int i11 = length + 1;
        c.v(i11, this.f90959c, i10);
        int i12 = i10 + 4;
        c.v(0, this.f90959c, i12);
        int i13 = i12 + 4;
        c.v(i11, this.f90959c, i13);
        int i14 = i13 + 4;
        int i15 = length * 2;
        System.arraycopy(f.h(str), 0, this.f90959c, i14, i15);
        int i16 = i14 + i15;
        byte[] bArr = this.f90959c;
        int i17 = i16 + 1;
        bArr[i16] = 0;
        bArr[i17] = 0;
        a((i17 + 1) - this.f90961e);
    }

    public byte[] p() {
        return this.f90959c;
    }

    public int q() {
        return this.f90959c.length - this.f90960d;
    }

    public int s() {
        return this.f90961e;
    }

    public int t() {
        return this.f90963g.f90962f;
    }

    public String toString() {
        return "start=" + this.f90960d + ",index=" + this.f90961e + ",length=" + t();
    }

    public int u() {
        return this.f90959c.length - this.f90961e;
    }

    public void v(byte[] bArr, int i10, int i11) {
        System.arraycopy(this.f90959c, this.f90961e, bArr, i10, i11);
        a(i11);
    }

    public void w() {
        this.f90961e = this.f90960d;
        this.f90962f = 0;
        this.f90963g = this;
    }

    public void x(int i10) {
        this.f90961e = i10;
    }

    public void y(int i10) {
        this.f90963g.f90962f = i10;
    }

    public void z(byte[] bArr, int i10, int i11) {
        System.arraycopy(bArr, i10, this.f90959c, this.f90961e, i11);
        a(i11);
    }
}
