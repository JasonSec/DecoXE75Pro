package org.bouncycastle.est;

import java.net.URL;
import org.bouncycastle.est.HttpUtil;
import org.bouncycastle.util.a;

public class k {

    /* renamed from: a  reason: collision with root package name */
    private final String f98172a;

    /* renamed from: b  reason: collision with root package name */
    private URL f98173b;

    /* renamed from: c  reason: collision with root package name */
    private HttpUtil.Headers f98174c;

    /* renamed from: d  reason: collision with root package name */
    i f98175d;

    /* renamed from: e  reason: collision with root package name */
    o f98176e;

    /* renamed from: f  reason: collision with root package name */
    f f98177f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f98178g;

    public k(String str, URL url) {
        this.f98172a = str;
        this.f98173b = url;
        this.f98174c = new HttpUtil.Headers();
    }

    public k(j jVar) {
        this.f98172a = jVar.f98118a;
        this.f98173b = jVar.f98119b;
        this.f98176e = jVar.f98124g;
        this.f98178g = jVar.f98121d;
        this.f98175d = jVar.f98122e;
        this.f98174c = (HttpUtil.Headers) jVar.f98120c.clone();
        this.f98177f = jVar.a();
    }

    public k a(String str, String str2) {
        this.f98174c.e(str, str2);
        return this;
    }

    public j b() {
        return new j(this.f98172a, this.f98173b, this.f98178g, this.f98175d, this.f98176e, this.f98174c, this.f98177f);
    }

    public k c(String str, String str2) {
        this.f98174c.l(str, str2);
        return this;
    }

    public k d(f fVar) {
        this.f98177f = fVar;
        return this;
    }

    public k e(o oVar) {
        this.f98176e = oVar;
        return this;
    }

    public k f(byte[] bArr) {
        this.f98178g = a.p(bArr);
        return this;
    }

    public k g(i iVar) {
        this.f98175d = iVar;
        return this;
    }

    public k h(URL url) {
        this.f98173b = url;
        return this;
    }
}
