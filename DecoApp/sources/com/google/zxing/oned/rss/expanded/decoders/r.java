package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.a;
import i.c;
import io.netty.util.internal.StringUtil;
import jcifs.smb.e1;
import kotlin.text.y;
import org.apache.commons.codec.language.l;
import org.apache.commons.net.telnet.f;

final class r {

    /* renamed from: a  reason: collision with root package name */
    private final a f27362a;

    /* renamed from: b  reason: collision with root package name */
    private final CurrentParsingState f27363b = new CurrentParsingState();

    /* renamed from: c  reason: collision with root package name */
    private final StringBuilder f27364c = new StringBuilder();

    r(a aVar) {
        this.f27362a = aVar;
    }

    private m b(int i10) {
        char c10;
        int f10 = f(i10, 5);
        if (f10 == 15) {
            return new m(i10 + 5, '$');
        }
        if (f10 >= 5 && f10 < 15) {
            return new m(i10 + 5, (char) ((f10 + 48) - 5));
        }
        int f11 = f(i10, 6);
        if (f11 >= 32 && f11 < 58) {
            return new m(i10 + 6, (char) (f11 + 33));
        }
        switch (f11) {
            case 58:
                c10 = '*';
                break;
            case 59:
                c10 = StringUtil.COMMA;
                break;
            case 60:
                c10 = l.f94698d;
                break;
            case 61:
                c10 = '.';
                break;
            case 62:
                c10 = c.f16177b;
                break;
            default:
                throw new IllegalStateException("Decoding invalid alphanumeric value: ".concat(String.valueOf(f11)));
        }
        return new m(i10 + 6, c10);
    }

    private m d(int i10) throws FormatException {
        char c10;
        int f10 = f(i10, 5);
        if (f10 == 15) {
            return new m(i10 + 5, '$');
        }
        if (f10 >= 5 && f10 < 15) {
            return new m(i10 + 5, (char) ((f10 + 48) - 5));
        }
        int f11 = f(i10, 7);
        if (f11 >= 64 && f11 < 90) {
            return new m(i10 + 7, (char) (f11 + 1));
        }
        if (f11 >= 90 && f11 < 116) {
            return new m(i10 + 7, (char) (f11 + 7));
        }
        switch (f(i10, 8)) {
            case e1.Y2 /*232*/:
                c10 = '!';
                break;
            case e1.Z2 /*233*/:
                c10 = '\"';
                break;
            case 234:
                c10 = '%';
                break;
            case 235:
                c10 = y.f92897d;
                break;
            case f.f95304u /*236*/:
                c10 = '\'';
                break;
            case f.f95303t /*237*/:
                c10 = '(';
                break;
            case f.f95302s /*238*/:
                c10 = ')';
                break;
            case f.f95301r /*239*/:
                c10 = '*';
                break;
            case 240:
                c10 = '+';
                break;
            case 241:
                c10 = StringUtil.COMMA;
                break;
            case 242:
                c10 = l.f94698d;
                break;
            case 243:
                c10 = '.';
                break;
            case f.f95296m /*244*/:
                c10 = c.f16177b;
                break;
            case 245:
                c10 = ':';
                break;
            case f.f95294k /*246*/:
                c10 = ';';
                break;
            case f.f95293j /*247*/:
                c10 = y.f92898e;
                break;
            case f.f95292i /*248*/:
                c10 = '=';
                break;
            case 249:
                c10 = y.f92899f;
                break;
            case 250:
                c10 = '?';
                break;
            case 251:
                c10 = '_';
                break;
            case 252:
                c10 = ' ';
                break;
            default:
                throw FormatException.getFormatInstance();
        }
        return new m(i10 + 8, c10);
    }

    private o e(int i10) throws FormatException {
        int i11 = i10 + 7;
        if (i11 > this.f27362a.n()) {
            int f10 = f(i10, 4);
            return f10 == 0 ? new o(this.f27362a.n(), 10, 10) : new o(this.f27362a.n(), f10 - 1, 10);
        }
        int f11 = f(i10, 7) - 8;
        return new o(i11, f11 / 11, f11 % 11);
    }

    static int g(a aVar, int i10, int i11) {
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            if (aVar.i(i10 + i13)) {
                i12 |= 1 << ((i11 - i13) - 1);
            }
        }
        return i12;
    }

    private boolean h(int i10) {
        int i11 = i10 + 3;
        if (i11 > this.f27362a.n()) {
            return false;
        }
        while (i10 < i11) {
            if (this.f27362a.i(i10)) {
                return false;
            }
            i10++;
        }
        return true;
    }

    private boolean i(int i10) {
        int i11;
        if (i10 + 1 > this.f27362a.n()) {
            return false;
        }
        int i12 = 0;
        while (i12 < 5 && (i11 = i12 + i10) < this.f27362a.n()) {
            if (i12 == 2) {
                if (!this.f27362a.i(i10 + 2)) {
                    return false;
                }
            } else if (this.f27362a.i(i11)) {
                return false;
            }
            i12++;
        }
        return true;
    }

    private boolean j(int i10) {
        int i11;
        if (i10 + 1 > this.f27362a.n()) {
            return false;
        }
        int i12 = 0;
        while (i12 < 4 && (i11 = i12 + i10) < this.f27362a.n()) {
            if (this.f27362a.i(i11)) {
                return false;
            }
            i12++;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0024, code lost:
        r6 = f(r6, 6);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean k(int r6) {
        /*
            r5 = this;
            int r0 = r6 + 5
            com.google.zxing.common.a r1 = r5.f27362a
            int r1 = r1.n()
            r2 = 0
            if (r0 <= r1) goto L_0x000c
            return r2
        L_0x000c:
            r0 = 5
            int r1 = r5.f(r6, r0)
            r3 = 1
            r4 = 16
            if (r1 < r0) goto L_0x0019
            if (r1 >= r4) goto L_0x0019
            return r3
        L_0x0019:
            int r0 = r6 + 6
            com.google.zxing.common.a r1 = r5.f27362a
            int r1 = r1.n()
            if (r0 <= r1) goto L_0x0024
            return r2
        L_0x0024:
            r0 = 6
            int r6 = r5.f(r6, r0)
            if (r6 < r4) goto L_0x0030
            r0 = 63
            if (r6 >= r0) goto L_0x0030
            return r3
        L_0x0030:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.r.k(int):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003d, code lost:
        r5 = f(r5, 8);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean l(int r5) {
        /*
            r4 = this;
            int r0 = r5 + 5
            com.google.zxing.common.a r1 = r4.f27362a
            int r1 = r1.n()
            r2 = 0
            if (r0 <= r1) goto L_0x000c
            return r2
        L_0x000c:
            r0 = 5
            int r1 = r4.f(r5, r0)
            r3 = 1
            if (r1 < r0) goto L_0x0019
            r0 = 16
            if (r1 >= r0) goto L_0x0019
            return r3
        L_0x0019:
            int r0 = r5 + 7
            com.google.zxing.common.a r1 = r4.f27362a
            int r1 = r1.n()
            if (r0 <= r1) goto L_0x0024
            return r2
        L_0x0024:
            r0 = 7
            int r0 = r4.f(r5, r0)
            r1 = 64
            if (r0 < r1) goto L_0x0032
            r1 = 116(0x74, float:1.63E-43)
            if (r0 >= r1) goto L_0x0032
            return r3
        L_0x0032:
            int r0 = r5 + 8
            com.google.zxing.common.a r1 = r4.f27362a
            int r1 = r1.n()
            if (r0 <= r1) goto L_0x003d
            return r2
        L_0x003d:
            r0 = 8
            int r5 = r4.f(r5, r0)
            r0 = 232(0xe8, float:3.25E-43)
            if (r5 < r0) goto L_0x004c
            r0 = 253(0xfd, float:3.55E-43)
            if (r5 >= r0) goto L_0x004c
            return r3
        L_0x004c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.decoders.r.l(int):boolean");
    }

    private boolean m(int i10) {
        if (i10 + 7 > this.f27362a.n()) {
            return i10 + 4 <= this.f27362a.n();
        }
        int i11 = i10;
        while (true) {
            int i12 = i10 + 3;
            if (i11 >= i12) {
                return this.f27362a.i(i12);
            }
            if (this.f27362a.i(i11)) {
                return true;
            }
            i11++;
        }
    }

    private l n() {
        while (k(this.f27363b.a())) {
            m b10 = b(this.f27363b.a());
            this.f27363b.i(b10.a());
            if (b10.c()) {
                return new l(new n(this.f27363b.a(), this.f27364c.toString()), true);
            }
            this.f27364c.append(b10.b());
        }
        if (h(this.f27363b.a())) {
            this.f27363b.b(3);
            this.f27363b.h();
        } else if (i(this.f27363b.a())) {
            if (this.f27363b.a() + 5 < this.f27362a.n()) {
                this.f27363b.b(5);
            } else {
                this.f27363b.i(this.f27362a.n());
            }
            this.f27363b.g();
        }
        return new l(false);
    }

    private n o() throws FormatException {
        l n10;
        boolean b10;
        do {
            int a10 = this.f27363b.a();
            n10 = this.f27363b.c() ? n() : this.f27363b.d() ? p() : q();
            b10 = n10.b();
            if (!(a10 != this.f27363b.a()) && !b10) {
                break;
            }
        } while (!b10);
        return n10.a();
    }

    private l p() throws FormatException {
        while (l(this.f27363b.a())) {
            m d10 = d(this.f27363b.a());
            this.f27363b.i(d10.a());
            if (d10.c()) {
                return new l(new n(this.f27363b.a(), this.f27364c.toString()), true);
            }
            this.f27364c.append(d10.b());
        }
        if (h(this.f27363b.a())) {
            this.f27363b.b(3);
            this.f27363b.h();
        } else if (i(this.f27363b.a())) {
            if (this.f27363b.a() + 5 < this.f27362a.n()) {
                this.f27363b.b(5);
            } else {
                this.f27363b.i(this.f27362a.n());
            }
            this.f27363b.f();
        }
        return new l(false);
    }

    private l q() throws FormatException {
        while (m(this.f27363b.a())) {
            o e10 = e(this.f27363b.a());
            this.f27363b.i(e10.a());
            if (e10.f()) {
                return new l(e10.g() ? new n(this.f27363b.a(), this.f27364c.toString()) : new n(this.f27363b.a(), this.f27364c.toString(), e10.c()), true);
            }
            this.f27364c.append(e10.b());
            if (e10.g()) {
                return new l(new n(this.f27363b.a(), this.f27364c.toString()), true);
            }
            this.f27364c.append(e10.c());
        }
        if (j(this.f27363b.a())) {
            this.f27363b.f();
            this.f27363b.b(4);
        }
        return new l(false);
    }

    /* access modifiers changed from: package-private */
    public String a(StringBuilder sb2, int i10) throws NotFoundException, FormatException {
        String str = null;
        while (true) {
            n c10 = c(i10, str);
            String a10 = q.a(c10.b());
            if (a10 != null) {
                sb2.append(a10);
            }
            String valueOf = c10.d() ? String.valueOf(c10.c()) : null;
            if (i10 == c10.a()) {
                return sb2.toString();
            }
            i10 = c10.a();
            str = valueOf;
        }
    }

    /* access modifiers changed from: package-private */
    public n c(int i10, String str) throws FormatException {
        this.f27364c.setLength(0);
        if (str != null) {
            this.f27364c.append(str);
        }
        this.f27363b.i(i10);
        n o10 = o();
        return (o10 == null || !o10.d()) ? new n(this.f27363b.a(), this.f27364c.toString()) : new n(this.f27363b.a(), this.f27364c.toString(), o10.c());
    }

    /* access modifiers changed from: package-private */
    public int f(int i10, int i11) {
        return g(this.f27362a, i10, i11);
    }
}
