package org.jsoup.parser;

import androidx.constraintlayout.core.motion.utils.v;
import io.netty.util.internal.StringUtil;
import java.util.Arrays;
import kotlin.text.y;
import org.apache.commons.codec.language.l;
import org.jsoup.helper.c;
import org.jsoup.nodes.Entities;
import org.jsoup.parser.Token;
import org.xbill.DNS.WKSRecord;

final class h {

    /* renamed from: r  reason: collision with root package name */
    static final char f103151r = '�';

    /* renamed from: s  reason: collision with root package name */
    private static final char[] f103152s;

    /* renamed from: t  reason: collision with root package name */
    static final int f103153t = 128;

    /* renamed from: u  reason: collision with root package name */
    static final int[] f103154u = {8364, 129, 8218, v.c.f6167c, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, WKSRecord.Service.EMFIS_CNTL, org.apache.commons.net.nntp.h.f95119s, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};

    /* renamed from: a  reason: collision with root package name */
    private final a f103155a;

    /* renamed from: b  reason: collision with root package name */
    private final ParseErrorList f103156b;

    /* renamed from: c  reason: collision with root package name */
    private TokeniserState f103157c = TokeniserState.Data;

    /* renamed from: d  reason: collision with root package name */
    private Token f103158d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f103159e = false;

    /* renamed from: f  reason: collision with root package name */
    private String f103160f = null;

    /* renamed from: g  reason: collision with root package name */
    private StringBuilder f103161g = new StringBuilder(1024);

    /* renamed from: h  reason: collision with root package name */
    StringBuilder f103162h = new StringBuilder(1024);

    /* renamed from: i  reason: collision with root package name */
    Token.i f103163i;

    /* renamed from: j  reason: collision with root package name */
    Token.h f103164j = new Token.h();

    /* renamed from: k  reason: collision with root package name */
    Token.g f103165k = new Token.g();

    /* renamed from: l  reason: collision with root package name */
    Token.c f103166l = new Token.c();

    /* renamed from: m  reason: collision with root package name */
    Token.e f103167m = new Token.e();

    /* renamed from: n  reason: collision with root package name */
    Token.d f103168n = new Token.d();

    /* renamed from: o  reason: collision with root package name */
    private String f103169o;

    /* renamed from: p  reason: collision with root package name */
    private final int[] f103170p = new int[1];

    /* renamed from: q  reason: collision with root package name */
    private final int[] f103171q = new int[2];

    static {
        char[] cArr = {9, 10, StringUtil.CARRIAGE_RETURN, 12, ' ', y.f92898e, y.f92897d};
        f103152s = cArr;
        Arrays.sort(cArr);
    }

    h(a aVar, ParseErrorList parseErrorList) {
        this.f103155a = aVar;
        this.f103156b = parseErrorList;
    }

    private void c(String str) {
        if (this.f103156b.canAddError()) {
            this.f103156b.add(new c(this.f103155a.G(), "Invalid character reference: %s", str));
        }
    }

    /* access modifiers changed from: package-private */
    public void a(TokeniserState tokeniserState) {
        this.f103155a.a();
        this.f103157c = tokeniserState;
    }

    /* access modifiers changed from: package-private */
    public String b() {
        return this.f103169o;
    }

    /* access modifiers changed from: package-private */
    public int[] d(Character ch2, boolean z10) {
        int i10;
        if (this.f103155a.s()) {
            return null;
        }
        if ((ch2 != null && ch2.charValue() == this.f103155a.q()) || this.f103155a.A(f103152s)) {
            return null;
        }
        int[] iArr = this.f103170p;
        this.f103155a.u();
        if (this.f103155a.v("#")) {
            boolean w10 = this.f103155a.w("X");
            a aVar = this.f103155a;
            String g10 = w10 ? aVar.g() : aVar.f();
            if (g10.length() == 0) {
                c("numeric reference with no numerals");
            } else {
                if (!this.f103155a.v(";")) {
                    c("missing semicolon");
                }
                try {
                    i10 = Integer.valueOf(g10, w10 ? 16 : 10).intValue();
                } catch (NumberFormatException unused) {
                    i10 = -1;
                }
                if (i10 == -1 || ((i10 >= 55296 && i10 <= 57343) || i10 > 1114111)) {
                    c("character outside of valid range");
                    iArr[0] = 65533;
                    return iArr;
                }
                if (i10 >= 128) {
                    int[] iArr2 = f103154u;
                    if (i10 < iArr2.length + 128) {
                        c("character is not a valid unicode code point");
                        i10 = iArr2[i10 - 128];
                    }
                }
                iArr[0] = i10;
                return iArr;
            }
        } else {
            String i11 = this.f103155a.i();
            boolean x10 = this.f103155a.x(';');
            if (!(Entities.j(i11) || (Entities.k(i11) && x10))) {
                this.f103155a.J();
                if (x10) {
                    c(String.format("invalid named reference '%s'", new Object[]{i11}));
                }
                return null;
            } else if (!z10 || (!this.f103155a.D() && !this.f103155a.B() && !this.f103155a.z('=', l.f94698d, '_'))) {
                if (!this.f103155a.v(";")) {
                    c("missing semicolon");
                }
                int d10 = Entities.d(i11, this.f103171q);
                if (d10 == 1) {
                    iArr[0] = this.f103171q[0];
                    return iArr;
                } else if (d10 == 2) {
                    return this.f103171q;
                } else {
                    c.a("Unexpected characters returned for " + i11);
                    return this.f103171q;
                }
            }
        }
        this.f103155a.J();
        return null;
    }

    /* access modifiers changed from: package-private */
    public void e() {
        this.f103168n.m();
    }

    /* access modifiers changed from: package-private */
    public void f() {
        this.f103167m.m();
    }

    /* access modifiers changed from: package-private */
    public Token.i g(boolean z10) {
        Token.i F = z10 ? this.f103164j.m() : this.f103165k.m();
        this.f103163i = F;
        return F;
    }

    /* access modifiers changed from: package-private */
    public void h() {
        Token.n(this.f103162h);
    }

    /* access modifiers changed from: package-private */
    public boolean i() {
        return true;
    }

    /* access modifiers changed from: package-private */
    public void j(char c10) {
        k(String.valueOf(c10));
    }

    /* access modifiers changed from: package-private */
    public void k(String str) {
        if (this.f103160f == null) {
            this.f103160f = str;
            return;
        }
        if (this.f103161g.length() == 0) {
            this.f103161g.append(this.f103160f);
        }
        this.f103161g.append(str);
    }

    /* access modifiers changed from: package-private */
    public void l(Token token) {
        c.c(this.f103159e, "There is an unread token pending!");
        this.f103158d = token;
        this.f103159e = true;
        Token.TokenType tokenType = token.f103066a;
        if (tokenType == Token.TokenType.StartTag) {
            this.f103169o = ((Token.h) token).f103075b;
        } else if (tokenType == Token.TokenType.EndTag && ((Token.g) token).f103083j != null) {
            s("Attributes incorrectly present on end tag");
        }
    }

    /* access modifiers changed from: package-private */
    public void m(char[] cArr) {
        k(String.valueOf(cArr));
    }

    /* access modifiers changed from: package-private */
    public void n(int[] iArr) {
        k(new String(iArr, 0, iArr.length));
    }

    /* access modifiers changed from: package-private */
    public void o() {
        l(this.f103168n);
    }

    /* access modifiers changed from: package-private */
    public void p() {
        l(this.f103167m);
    }

    /* access modifiers changed from: package-private */
    public void q() {
        this.f103163i.y();
        l(this.f103163i);
    }

    /* access modifiers changed from: package-private */
    public void r(TokeniserState tokeniserState) {
        if (this.f103156b.canAddError()) {
            this.f103156b.add(new c(this.f103155a.G(), "Unexpectedly reached end of file (EOF) in input state [%s]", tokeniserState));
        }
    }

    /* access modifiers changed from: package-private */
    public void s(String str) {
        if (this.f103156b.canAddError()) {
            this.f103156b.add(new c(this.f103155a.G(), str));
        }
    }

    /* access modifiers changed from: package-private */
    public void t(TokeniserState tokeniserState) {
        if (this.f103156b.canAddError()) {
            this.f103156b.add(new c(this.f103155a.G(), "Unexpected character '%s' in input state [%s]", Character.valueOf(this.f103155a.q()), tokeniserState));
        }
    }

    /* access modifiers changed from: package-private */
    public TokeniserState u() {
        return this.f103157c;
    }

    /* access modifiers changed from: package-private */
    public boolean v() {
        return this.f103169o != null && this.f103163i.B().equalsIgnoreCase(this.f103169o);
    }

    /* access modifiers changed from: package-private */
    public Token w() {
        while (!this.f103159e) {
            this.f103157c.m(this, this.f103155a);
        }
        if (this.f103161g.length() > 0) {
            String sb2 = this.f103161g.toString();
            StringBuilder sb3 = this.f103161g;
            sb3.delete(0, sb3.length());
            this.f103160f = null;
            return this.f103166l.p(sb2);
        }
        String str = this.f103160f;
        if (str != null) {
            Token.c p10 = this.f103166l.p(str);
            this.f103160f = null;
            return p10;
        }
        this.f103159e = false;
        return this.f103158d;
    }

    /* access modifiers changed from: package-private */
    public void x(TokeniserState tokeniserState) {
        this.f103157c = tokeniserState;
    }

    /* access modifiers changed from: package-private */
    public String y(boolean z10) {
        StringBuilder b10 = org.jsoup.internal.c.b();
        while (!this.f103155a.s()) {
            b10.append(this.f103155a.k(y.f92897d));
            if (this.f103155a.x(y.f92897d)) {
                this.f103155a.d();
                int[] d10 = d((Character) null, z10);
                if (d10 == null || d10.length == 0) {
                    b10.append(y.f92897d);
                } else {
                    b10.appendCodePoint(d10[0]);
                    if (d10.length == 2) {
                        b10.appendCodePoint(d10[1]);
                    }
                }
            }
        }
        return org.jsoup.internal.c.o(b10);
    }
}
