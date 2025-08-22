package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.PasswordConverter;
import org.bouncycastle.crypto.i;

public class b {

    /* renamed from: j  reason: collision with root package name */
    public static final int f50941j = 0;

    /* renamed from: k  reason: collision with root package name */
    public static final int f50942k = 1;

    /* renamed from: l  reason: collision with root package name */
    public static final int f50943l = 2;

    /* renamed from: m  reason: collision with root package name */
    public static final int f50944m = 16;

    /* renamed from: n  reason: collision with root package name */
    public static final int f50945n = 19;

    /* renamed from: o  reason: collision with root package name */
    private static final int f50946o = 3;

    /* renamed from: p  reason: collision with root package name */
    private static final int f50947p = 12;

    /* renamed from: q  reason: collision with root package name */
    private static final int f50948q = 1;

    /* renamed from: r  reason: collision with root package name */
    private static final int f50949r = 1;

    /* renamed from: s  reason: collision with root package name */
    private static final int f50950s = 19;

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f50951a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f50952b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f50953c;

    /* renamed from: d  reason: collision with root package name */
    private final int f50954d;

    /* renamed from: e  reason: collision with root package name */
    private final int f50955e;

    /* renamed from: f  reason: collision with root package name */
    private final int f50956f;

    /* renamed from: g  reason: collision with root package name */
    private final int f50957g;

    /* renamed from: h  reason: collision with root package name */
    private final int f50958h;

    /* renamed from: i  reason: collision with root package name */
    private final i f50959i;

    /* renamed from: org.bouncycastle.crypto.params.b$b  reason: collision with other inner class name */
    public static class C0419b {

        /* renamed from: a  reason: collision with root package name */
        private byte[] f50960a;

        /* renamed from: b  reason: collision with root package name */
        private byte[] f50961b;

        /* renamed from: c  reason: collision with root package name */
        private byte[] f50962c;

        /* renamed from: d  reason: collision with root package name */
        private int f50963d;

        /* renamed from: e  reason: collision with root package name */
        private int f50964e;

        /* renamed from: f  reason: collision with root package name */
        private int f50965f;

        /* renamed from: g  reason: collision with root package name */
        private int f50966g;

        /* renamed from: h  reason: collision with root package name */
        private final int f50967h;

        /* renamed from: i  reason: collision with root package name */
        private i f50968i;

        public C0419b() {
            this(1);
        }

        public C0419b(int i10) {
            this.f50968i = PasswordConverter.UTF8;
            this.f50967h = i10;
            this.f50965f = 1;
            this.f50964e = 4096;
            this.f50963d = 3;
            this.f50966g = 19;
        }

        public b a() {
            return new b(this.f50967h, this.f50960a, this.f50961b, this.f50962c, this.f50963d, this.f50964e, this.f50965f, this.f50966g, this.f50968i);
        }

        public void b() {
            org.bouncycastle.util.a.n(this.f50960a);
            org.bouncycastle.util.a.n(this.f50961b);
            org.bouncycastle.util.a.n(this.f50962c);
        }

        public C0419b c(byte[] bArr) {
            this.f50962c = org.bouncycastle.util.a.p(bArr);
            return this;
        }

        public C0419b d(i iVar) {
            this.f50968i = iVar;
            return this;
        }

        public C0419b e(int i10) {
            this.f50963d = i10;
            return this;
        }

        public C0419b f(int i10) {
            this.f50964e = i10;
            return this;
        }

        public C0419b g(int i10) {
            this.f50964e = 1 << i10;
            return this;
        }

        public C0419b h(int i10) {
            this.f50965f = i10;
            return this;
        }

        public C0419b i(byte[] bArr) {
            this.f50960a = org.bouncycastle.util.a.p(bArr);
            return this;
        }

        public C0419b j(byte[] bArr) {
            this.f50961b = org.bouncycastle.util.a.p(bArr);
            return this;
        }

        public C0419b k(int i10) {
            this.f50966g = i10;
            return this;
        }
    }

    private b(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, int i11, int i12, int i13, int i14, i iVar) {
        this.f50951a = org.bouncycastle.util.a.p(bArr);
        this.f50952b = org.bouncycastle.util.a.p(bArr2);
        this.f50953c = org.bouncycastle.util.a.p(bArr3);
        this.f50954d = i11;
        this.f50955e = i12;
        this.f50956f = i13;
        this.f50957g = i14;
        this.f50958h = i10;
        this.f50959i = iVar;
    }

    public void a() {
        org.bouncycastle.util.a.n(this.f50951a);
        org.bouncycastle.util.a.n(this.f50952b);
        org.bouncycastle.util.a.n(this.f50953c);
    }

    public byte[] b() {
        return org.bouncycastle.util.a.p(this.f50953c);
    }

    public i c() {
        return this.f50959i;
    }

    public int d() {
        return this.f50954d;
    }

    public int e() {
        return this.f50956f;
    }

    public int f() {
        return this.f50955e;
    }

    public byte[] g() {
        return org.bouncycastle.util.a.p(this.f50951a);
    }

    public byte[] h() {
        return org.bouncycastle.util.a.p(this.f50952b);
    }

    public int i() {
        return this.f50958h;
    }

    public int j() {
        return this.f50957g;
    }
}
