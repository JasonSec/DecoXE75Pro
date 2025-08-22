package org.jsoup.parser;

import java.io.Reader;
import java.io.StringReader;
import java.util.List;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.k;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private i f103127a;

    /* renamed from: b  reason: collision with root package name */
    private ParseErrorList f103128b = ParseErrorList.noTracking();

    /* renamed from: c  reason: collision with root package name */
    private d f103129c;

    public e(i iVar) {
        this.f103127a = iVar;
        this.f103129c = iVar.b();
    }

    public static e c() {
        return new e(new b());
    }

    public static Document e(String str, String str2) {
        b bVar = new b();
        return bVar.d(new StringReader(str), str2, new e(bVar));
    }

    public static Document f(String str, String str2) {
        Document p22 = Document.p2(str2);
        Element k22 = p22.k2();
        List<k> h10 = h(str, k22, str2);
        k[] kVarArr = (k[]) h10.toArray(new k[0]);
        for (int length = kVarArr.length - 1; length > 0; length--) {
            kVarArr[length].S();
        }
        for (k r02 : kVarArr) {
            k22.r0(r02);
        }
        return p22;
    }

    public static Document g(String str, String str2) {
        return e(str, str2);
    }

    public static List<k> h(String str, Element element, String str2) {
        b bVar = new b();
        return bVar.e(str, element, str2, new e(bVar));
    }

    public static List<k> i(String str, Element element, String str2, ParseErrorList parseErrorList) {
        b bVar = new b();
        e eVar = new e(bVar);
        eVar.f103128b = parseErrorList;
        return bVar.e(str, element, str2, eVar);
    }

    public static List<k> m(String str, String str2) {
        j jVar = new j();
        return jVar.r(str, str2, new e(jVar));
    }

    public static String r(String str, boolean z10) {
        return new h(new a(str), ParseErrorList.noTracking()).y(z10);
    }

    public static e s() {
        return new e(new j());
    }

    public ParseErrorList a() {
        return this.f103128b;
    }

    public i b() {
        return this.f103127a;
    }

    public boolean d() {
        return this.f103128b.getMaxSize() > 0;
    }

    public List<k> j(String str, Element element, String str2) {
        return this.f103127a.e(str, element, str2, this);
    }

    public Document k(Reader reader, String str) {
        return this.f103127a.d(reader, str, this);
    }

    public Document l(String str, String str2) {
        return this.f103127a.d(new StringReader(str), str2, this);
    }

    public e n(int i10) {
        this.f103128b = i10 > 0 ? ParseErrorList.tracking(i10) : ParseErrorList.noTracking();
        return this;
    }

    public e o(i iVar) {
        this.f103127a = iVar;
        iVar.f103172a = this;
        return this;
    }

    public d p() {
        return this.f103129c;
    }

    public e q(d dVar) {
        this.f103129c = dVar;
        return this;
    }
}
