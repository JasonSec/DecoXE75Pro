package org.bouncycastle.mime;

import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.mime.encoding.c;

public class a implements i {

    /* renamed from: a  reason: collision with root package name */
    private final InputStream f100423a;

    /* renamed from: b  reason: collision with root package name */
    private final j f100424b;

    /* renamed from: c  reason: collision with root package name */
    private final String f100425c;

    /* renamed from: d  reason: collision with root package name */
    private e f100426d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f100427e;

    /* renamed from: f  reason: collision with root package name */
    private final String f100428f;

    public a(InputStream inputStream) throws IOException {
        this((j) null, new e(inputStream, "7bit"), inputStream);
    }

    public a(e eVar, InputStream inputStream) {
        this((j) null, eVar, inputStream);
    }

    public a(j jVar, InputStream inputStream) throws IOException {
        this(jVar, new e(inputStream, jVar.a()), inputStream);
    }

    public a(j jVar, e eVar, InputStream inputStream) {
        String str;
        this.f100427e = false;
        if (eVar.p()) {
            this.f100427e = true;
            str = eVar.f();
        } else {
            str = null;
        }
        this.f100428f = str;
        this.f100426d = eVar;
        this.f100424b = jVar;
        this.f100423a = inputStream;
        this.f100425c = jVar != null ? jVar.a() : "7bit";
    }

    private InputStream c(e eVar, InputStream inputStream) {
        return eVar.i().equals(HttpHeaders.Values.BASE64) ? new org.bouncycastle.mime.encoding.a(inputStream) : eVar.i().equals(HttpHeaders.Values.QUOTED_PRINTABLE) ? new c(inputStream) : inputStream;
    }

    public void a(k kVar) throws IOException {
        g a10 = kVar.a(this.f100424b, this.f100426d);
        if (this.f100427e) {
            h hVar = (h) a10;
            String str = "--" + this.f100428f;
            f fVar = new f(this.f100423a);
            boolean z10 = false;
            int i10 = 0;
            while (true) {
                String a11 = fVar.a();
                if (a11 != null && !"--".equals(a11)) {
                    if (z10) {
                        b bVar = new b(this.f100423a, this.f100428f);
                        e eVar = new e((InputStream) bVar, this.f100425c);
                        int i11 = i10 + 1;
                        InputStream b10 = hVar.a(i10).b(eVar, bVar);
                        kVar.b(this.f100424b, eVar, c(eVar, b10));
                        if (b10.read() < 0) {
                            i10 = i11;
                        } else {
                            throw new IOException("MIME object not fully processed");
                        }
                    } else if (str.equals(a11)) {
                        b bVar2 = new b(this.f100423a, this.f100428f);
                        e eVar2 = new e((InputStream) bVar2, this.f100425c);
                        int i12 = i10 + 1;
                        InputStream b11 = hVar.a(i10).b(eVar2, bVar2);
                        kVar.b(this.f100424b, eVar2, c(eVar2, b11));
                        if (b11.read() < 0) {
                            z10 = true;
                            i10 = i12;
                        } else {
                            throw new IOException("MIME object not fully processed");
                        }
                    } else {
                        continue;
                    }
                } else {
                    return;
                }
            }
        } else {
            InputStream b12 = a10.b(this.f100426d, this.f100423a);
            j jVar = this.f100424b;
            e eVar3 = this.f100426d;
            kVar.b(jVar, eVar3, c(eVar3, b12));
        }
    }

    public boolean b() {
        return this.f100427e;
    }
}
