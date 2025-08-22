package org.jsoup.parser;

import java.io.Reader;
import java.io.StringReader;
import java.util.List;
import org.jsoup.helper.c;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.b;
import org.jsoup.nodes.d;
import org.jsoup.nodes.g;
import org.jsoup.nodes.k;
import org.jsoup.nodes.n;
import org.jsoup.parser.Token;

public class j extends i {

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f103182a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                org.jsoup.parser.Token$TokenType[] r0 = org.jsoup.parser.Token.TokenType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f103182a = r0
                org.jsoup.parser.Token$TokenType r1 = org.jsoup.parser.Token.TokenType.StartTag     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f103182a     // Catch:{ NoSuchFieldError -> 0x001d }
                org.jsoup.parser.Token$TokenType r1 = org.jsoup.parser.Token.TokenType.EndTag     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f103182a     // Catch:{ NoSuchFieldError -> 0x0028 }
                org.jsoup.parser.Token$TokenType r1 = org.jsoup.parser.Token.TokenType.Comment     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f103182a     // Catch:{ NoSuchFieldError -> 0x0033 }
                org.jsoup.parser.Token$TokenType r1 = org.jsoup.parser.Token.TokenType.Character     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f103182a     // Catch:{ NoSuchFieldError -> 0x003e }
                org.jsoup.parser.Token$TokenType r1 = org.jsoup.parser.Token.TokenType.Doctype     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f103182a     // Catch:{ NoSuchFieldError -> 0x0049 }
                org.jsoup.parser.Token$TokenType r1 = org.jsoup.parser.Token.TokenType.EOF     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.j.a.<clinit>():void");
        }
    }

    private void o(k kVar) {
        a().r0(kVar);
    }

    private void s(Token.g gVar) {
        Element element;
        String c10 = this.f103179h.c(gVar.f103075b);
        int size = this.f103176e.size() - 1;
        while (true) {
            if (size < 0) {
                element = null;
                break;
            }
            element = this.f103176e.get(size);
            if (element.H().equals(c10)) {
                break;
            }
            size--;
        }
        if (element != null) {
            int size2 = this.f103176e.size() - 1;
            while (size2 >= 0) {
                Element element2 = this.f103176e.get(size2);
                this.f103176e.remove(size2);
                if (element2 != element) {
                    size2--;
                } else {
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public d b() {
        return d.f103124d;
    }

    /* access modifiers changed from: protected */
    public void c(Reader reader, String str, e eVar) {
        super.c(reader, str, eVar);
        this.f103176e.add(this.f103175d);
        this.f103175d.z2().r(Document.OutputSettings.Syntax.xml);
    }

    /* access modifiers changed from: package-private */
    public List<k> e(String str, Element element, String str2, e eVar) {
        return r(str, str2, eVar);
    }

    /* access modifiers changed from: protected */
    public boolean f(Token token) {
        switch (a.f103182a[token.f103066a.ordinal()]) {
            case 1:
                k(token.e());
                return true;
            case 2:
                s(token.d());
                return true;
            case 3:
                m(token.b());
                return true;
            case 4:
                l(token.a());
                return true;
            case 5:
                n(token.c());
                return true;
            case 6:
                return true;
            default:
                c.a("Unexpected token type: " + token.f103066a);
                return true;
        }
    }

    public /* bridge */ /* synthetic */ boolean i(String str, b bVar) {
        return super.i(str, bVar);
    }

    /* access modifiers changed from: package-private */
    public Element k(Token.h hVar) {
        f r10 = f.r(hVar.B(), this.f103179h);
        Element element = new Element(r10, this.f103177f, this.f103179h.b(hVar.f103083j));
        o(element);
        if (!hVar.A()) {
            this.f103176e.add(element);
        } else if (!r10.j()) {
            r10.p();
        }
        return element;
    }

    /* access modifiers changed from: package-private */
    public void l(Token.c cVar) {
        String q10 = cVar.q();
        o(cVar.f() ? new d(q10) : new n(q10));
    }

    /* JADX WARNING: type inference failed for: r3v3, types: [org.jsoup.nodes.o] */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void m(org.jsoup.parser.Token.d r3) {
        /*
            r2 = this;
            org.jsoup.nodes.e r0 = new org.jsoup.nodes.e
            java.lang.String r1 = r3.p()
            r0.<init>(r1)
            boolean r3 = r3.f103069c
            if (r3 == 0) goto L_0x001a
            boolean r3 = r0.p0()
            if (r3 == 0) goto L_0x001a
            org.jsoup.nodes.o r3 = r0.n0()
            if (r3 == 0) goto L_0x001a
            r0 = r3
        L_0x001a:
            r2.o(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.j.m(org.jsoup.parser.Token$d):void");
    }

    /* access modifiers changed from: package-private */
    public void n(Token.e eVar) {
        g gVar = new g(this.f103179h.c(eVar.p()), eVar.r(), eVar.s());
        gVar.o0(eVar.q());
        o(gVar);
    }

    /* access modifiers changed from: package-private */
    public Document p(Reader reader, String str) {
        return d(reader, str, new e(this));
    }

    /* access modifiers changed from: package-private */
    public Document q(String str, String str2) {
        return d(new StringReader(str), str2, new e(this));
    }

    /* access modifiers changed from: package-private */
    public List<k> r(String str, String str2, e eVar) {
        c(new StringReader(str), str2, eVar);
        j();
        return this.f103175d.q();
    }
}
