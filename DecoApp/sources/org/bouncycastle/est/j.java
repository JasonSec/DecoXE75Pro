package org.bouncycastle.est;

import java.io.IOException;
import java.io.OutputStream;
import java.net.URL;
import java.util.Map;
import org.bouncycastle.est.HttpUtil;

public class j {

    /* renamed from: a  reason: collision with root package name */
    final String f98118a;

    /* renamed from: b  reason: collision with root package name */
    final URL f98119b;

    /* renamed from: c  reason: collision with root package name */
    HttpUtil.Headers f98120c;

    /* renamed from: d  reason: collision with root package name */
    final byte[] f98121d;

    /* renamed from: e  reason: collision with root package name */
    final i f98122e;

    /* renamed from: f  reason: collision with root package name */
    final f f98123f;

    /* renamed from: g  reason: collision with root package name */
    final o f98124g;

    j(String str, URL url, byte[] bArr, i iVar, o oVar, HttpUtil.Headers headers, f fVar) {
        new HttpUtil.Headers();
        this.f98118a = str;
        this.f98119b = url;
        this.f98121d = bArr;
        this.f98122e = iVar;
        this.f98124g = oVar;
        this.f98120c = headers;
        this.f98123f = fVar;
    }

    public f a() {
        return this.f98123f;
    }

    public Map<String, String[]> b() {
        return (Map) this.f98120c.clone();
    }

    public i c() {
        return this.f98122e;
    }

    public o d() {
        return this.f98124g;
    }

    public String e() {
        return this.f98118a;
    }

    public URL f() {
        return this.f98119b;
    }

    public void g(OutputStream outputStream) throws IOException {
        byte[] bArr = this.f98121d;
        if (bArr != null) {
            outputStream.write(bArr);
        }
    }
}
