package ao;

import java.io.IOException;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.generators.z;
import org.bouncycastle.crypto.params.m1;
import org.bouncycastle.crypto.r;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.t;
import org.bouncycastle.util.o;

public class d implements t {

    /* renamed from: a  reason: collision with root package name */
    private t f22410a;

    /* renamed from: b  reason: collision with root package name */
    private y f22411b;

    /* renamed from: c  reason: collision with root package name */
    private int f22412c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f22413d;

    public d(s sVar) {
        this.f22410a = new z(sVar);
    }

    public void a(r rVar) {
        b bVar = (b) rVar;
        this.f22411b = bVar.a();
        this.f22412c = bVar.c();
        this.f22413d = bVar.d();
    }

    public int b(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalArgumentException {
        if (i10 + i11 <= bArr.length) {
            i iVar = new i();
            iVar.a(new b(this.f22411b, d2.f96091b));
            iVar.a(new n2(true, 2, (h) new f2(o.k(this.f22412c))));
            try {
                this.f22410a.a(new m1(this.f22413d, new j2(iVar).G(j.f96487a)));
                return this.f22410a.b(bArr, i10, i11);
            } catch (IOException e10) {
                throw new IllegalArgumentException("unable to initialise kdf: " + e10.getMessage());
            }
        } else {
            throw new DataLengthException("output buffer too small");
        }
    }

    public s c() {
        return this.f22410a.c();
    }
}
