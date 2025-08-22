package org.bouncycastle.mime.smime;

import com.amazon.identity.auth.device.dataobject.AppInfo;
import dp.d;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.mime.e;
import org.bouncycastle.mime.g;
import org.bouncycastle.mime.h;
import org.bouncycastle.mime.j;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.o;

public class c implements h {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final d f100495a;

    /* renamed from: b  reason: collision with root package name */
    private o[] f100496b;

    class a implements g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f100497a;

        a(int i10) {
            this.f100497a = i10;
        }

        public InputStream b(e eVar, InputStream inputStream) throws IOException {
            if (this.f100497a != 0) {
                return inputStream;
            }
            OutputStream f10 = c.this.f();
            eVar.d(f10);
            f10.write(13);
            f10.write(10);
            return new d(inputStream, new org.bouncycastle.mime.c(c.this.f100495a, eVar, f10));
        }
    }

    public c(j jVar, e eVar) {
        this.f100495a = (d) jVar;
        this.f100496b = d(eVar);
    }

    private o[] d(e eVar) {
        try {
            String str = eVar.m().get("micalg");
            if (str != null) {
                String[] split = str.substring(str.indexOf(61) + 1).split(AppInfo.f17638o);
                o[] oVarArr = new o[split.length];
                for (int i10 = 0; i10 < split.length; i10++) {
                    oVarArr[i10] = this.f100495a.b().a(new b(g.d(g.f(split[i10]).trim())));
                }
                return oVarArr;
            }
            throw new IllegalStateException("No micalg field on content-type header");
        } catch (OperatorCreationException unused) {
            return null;
        }
    }

    public g a(int i10) throws IOException {
        return new a(i10);
    }

    public InputStream b(e eVar, InputStream inputStream) throws IOException {
        return inputStream;
    }

    /* access modifiers changed from: package-private */
    public o[] e() {
        return this.f100496b;
    }

    /* access modifiers changed from: package-private */
    public OutputStream f() {
        o[] oVarArr = this.f100496b;
        int i10 = 1;
        if (oVarArr.length == 1) {
            return oVarArr[0].getOutputStream();
        }
        OutputStream outputStream = oVarArr[0].getOutputStream();
        while (i10 < this.f100496b.length) {
            i10++;
            outputStream = new dp.e(this.f100496b[i10].getOutputStream(), outputStream);
        }
        return outputStream;
    }
}
