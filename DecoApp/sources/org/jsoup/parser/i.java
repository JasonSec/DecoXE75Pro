package org.jsoup.parser;

import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import org.jsoup.helper.c;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.b;
import org.jsoup.nodes.k;
import org.jsoup.parser.Token;

abstract class i {

    /* renamed from: a  reason: collision with root package name */
    protected e f103172a;

    /* renamed from: b  reason: collision with root package name */
    a f103173b;

    /* renamed from: c  reason: collision with root package name */
    h f103174c;

    /* renamed from: d  reason: collision with root package name */
    protected Document f103175d;

    /* renamed from: e  reason: collision with root package name */
    protected ArrayList<Element> f103176e;

    /* renamed from: f  reason: collision with root package name */
    protected String f103177f;

    /* renamed from: g  reason: collision with root package name */
    protected Token f103178g;

    /* renamed from: h  reason: collision with root package name */
    protected d f103179h;

    /* renamed from: i  reason: collision with root package name */
    private Token.h f103180i = new Token.h();

    /* renamed from: j  reason: collision with root package name */
    private Token.g f103181j = new Token.g();

    i() {
    }

    /* access modifiers changed from: protected */
    public Element a() {
        int size = this.f103176e.size();
        if (size > 0) {
            return this.f103176e.get(size - 1);
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public abstract d b();

    /* access modifiers changed from: protected */
    public void c(Reader reader, String str, e eVar) {
        c.k(reader, "String input must not be null");
        c.k(str, "BaseURI must not be null");
        Document document = new Document(str);
        this.f103175d = document;
        document.B2(eVar);
        this.f103172a = eVar;
        this.f103179h = eVar.p();
        this.f103173b = new a(reader);
        this.f103178g = null;
        this.f103174c = new h(this.f103173b, eVar.a());
        this.f103176e = new ArrayList<>(32);
        this.f103177f = str;
    }

    /* access modifiers changed from: package-private */
    public Document d(Reader reader, String str, e eVar) {
        c(reader, str, eVar);
        j();
        return this.f103175d;
    }

    /* access modifiers changed from: package-private */
    public abstract List<k> e(String str, Element element, String str2, e eVar);

    /* access modifiers changed from: protected */
    public abstract boolean f(Token token);

    /* access modifiers changed from: protected */
    public boolean g(String str) {
        Token token = this.f103178g;
        Token.g gVar = this.f103181j;
        return f((token == gVar ? new Token.g() : gVar.m()).C(str));
    }

    /* access modifiers changed from: protected */
    public boolean h(String str) {
        Token token = this.f103178g;
        Token.h hVar = this.f103180i;
        return f((token == hVar ? new Token.h() : hVar.m()).C(str));
    }

    public boolean i(String str, b bVar) {
        Token.h hVar;
        Token token = this.f103178g;
        Token.h hVar2 = this.f103180i;
        if (token == hVar2) {
            hVar = new Token.h().H(str, bVar);
        } else {
            hVar2.m();
            this.f103180i.H(str, bVar);
            hVar = this.f103180i;
        }
        return f(hVar);
    }

    /* access modifiers changed from: protected */
    public void j() {
        Token w10;
        do {
            w10 = this.f103174c.w();
            f(w10);
            w10.m();
        } while (w10.f103066a != Token.TokenType.EOF);
    }
}
