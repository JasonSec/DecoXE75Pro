package org.bouncycastle.cms;

import dp.e;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Collections;
import java.util.Map;
import org.bouncycastle.asn1.cms.f;
import org.bouncycastle.asn1.cms.k;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.e1;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.o;
import org.bouncycastle.operator.p;
import org.bouncycastle.operator.y;

public class i extends l {

    class a implements p {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o f21903a;

        a(o oVar) {
            this.f21903a = oVar;
        }

        public o a(b bVar) throws OperatorCreationException {
            return this.f21903a;
        }
    }

    public h g(r0 r0Var, y yVar) throws CMSException {
        return h(r0Var, yVar, (o) null);
    }

    public h h(r0 r0Var, y yVar, o oVar) throws CMSException {
        f fVar;
        r0 r0Var2 = r0Var;
        o oVar2 = oVar;
        org.bouncycastle.asn1.i iVar = new org.bouncycastle.asn1.i();
        for (w1 a10 : this.f21729a) {
            iVar.a(a10.a(yVar.getKey()));
        }
        l1 l1Var = null;
        if (oVar2 != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                e eVar = new e(oVar.getOutputStream(), byteArrayOutputStream);
                r0Var2.b(eVar);
                eVar.close();
                e1 e1Var = new e1(byteArrayOutputStream.toByteArray());
                Map unmodifiableMap = Collections.unmodifiableMap(d(r0Var.getContentType(), oVar.a(), yVar.a(), oVar.c()));
                if (this.f22088y == null) {
                    this.f22088y = new u0();
                }
                l2 l2Var = new l2(this.f22088y.a(unmodifiableMap).h());
                try {
                    OutputStream outputStream = yVar.getOutputStream();
                    outputStream.write(l2Var.G(j.f96487a));
                    outputStream.close();
                    f2 f2Var = new f2(yVar.getMac());
                    if (this.f22089z != null) {
                        l1Var = new l1(this.f22089z.a(unmodifiableMap).h());
                    }
                    n nVar = new n(r0Var.getContentType(), e1Var);
                    fVar = new f(this.f21731c, new l2(iVar), yVar.a(), oVar.a(), nVar, l2Var, f2Var, l1Var);
                } catch (IOException e10) {
                    throw new CMSException("unable to perform MAC calculation: " + e10.getMessage(), e10);
                }
            } catch (IOException e11) {
                throw new CMSException("unable to perform digest calculation: " + e11.getMessage(), e11);
            }
        } else {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                e eVar2 = new e(byteArrayOutputStream2, yVar.getOutputStream());
                r0Var2.b(eVar2);
                eVar2.close();
                e1 e1Var2 = new e1(byteArrayOutputStream2.toByteArray());
                f2 f2Var2 = new f2(yVar.getMac());
                if (this.f22089z != null) {
                    l1Var = new l1(this.f22089z.a(Collections.EMPTY_MAP).h());
                }
                n nVar2 = new n(r0Var.getContentType(), e1Var2);
                fVar = new f(this.f21731c, new l2(iVar), yVar.a(), (b) null, nVar2, (h0) null, f2Var2, l1Var);
            } catch (IOException e12) {
                throw new CMSException("unable to perform MAC calculation: " + e12.getMessage(), e12);
            }
        }
        return new h(new n(k.f95927z4, fVar), (p) new a(oVar2));
    }
}
