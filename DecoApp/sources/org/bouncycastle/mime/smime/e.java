package org.bouncycastle.mime.smime;

import dp.c;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.e2;
import org.bouncycastle.cms.l0;
import org.bouncycastle.cms.n1;
import org.bouncycastle.cms.y;
import org.bouncycastle.cms.y1;
import org.bouncycastle.mime.MimeIOException;
import org.bouncycastle.mime.d;
import org.bouncycastle.mime.g;
import org.bouncycastle.mime.j;
import org.bouncycastle.mime.k;
import org.bouncycastle.operator.o;
import org.bouncycastle.util.s;

public abstract class e implements k {

    /* renamed from: a  reason: collision with root package name */
    private o[] f100501a;

    /* renamed from: b  reason: collision with root package name */
    private c f100502b;

    public g a(j jVar, org.bouncycastle.mime.e eVar) {
        if (!eVar.p()) {
            return new d();
        }
        c cVar = new c(jVar, eVar);
        this.f100502b = cVar;
        this.f100501a = cVar.e();
        return this.f100502b;
    }

    public void b(j jVar, org.bouncycastle.mime.e eVar, InputStream inputStream) throws IOException {
        try {
            if (!eVar.k().equals("application/pkcs7-signature")) {
                if (!eVar.k().equals("application/x-pkcs7-signature")) {
                    if (!eVar.k().equals("application/pkcs7-mime")) {
                        if (!eVar.k().equals("application/x-pkcs7-mime")) {
                            c(jVar, eVar, inputStream);
                            return;
                        }
                    }
                    y yVar = new y(inputStream);
                    d(jVar, eVar, yVar.f(), yVar.g());
                    yVar.a();
                    return;
                }
            }
            HashMap hashMap = new HashMap();
            int i10 = 0;
            while (true) {
                o[] oVarArr = this.f100501a;
                if (i10 != oVarArr.length) {
                    oVarArr[i10].getOutputStream().close();
                    hashMap.put(this.f100501a[i10].a().J(), this.f100501a[i10].c());
                    i10++;
                } else {
                    l0 l0Var = new l0((Map) hashMap, c.e(inputStream));
                    e(jVar, eVar, l0Var.d(), l0Var.c(), l0Var.b(), l0Var.k());
                    return;
                }
            }
        } catch (CMSException e10) {
            throw new MimeIOException("CMS failure: " + e10.getMessage(), e10);
        }
    }

    public void c(j jVar, org.bouncycastle.mime.e eVar, InputStream inputStream) throws IOException {
        throw new IllegalStateException("content handling not implemented");
    }

    public void d(j jVar, org.bouncycastle.mime.e eVar, n1 n1Var, y1 y1Var) throws IOException, CMSException {
        throw new IllegalStateException("envelopedData handling not implemented");
    }

    public void e(j jVar, org.bouncycastle.mime.e eVar, s sVar, s sVar2, s sVar3, e2 e2Var) throws IOException, CMSException {
        throw new IllegalStateException("signedData handling not implemented");
    }
}
