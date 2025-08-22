package ho;

import io.b;
import java.io.OutputStream;
import org.bouncycastle.asn1.eac.c;
import org.bouncycastle.asn1.eac.d;
import org.bouncycastle.asn1.eac.e;
import org.bouncycastle.asn1.eac.f;
import org.bouncycastle.asn1.eac.k;
import org.bouncycastle.asn1.eac.l;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.eac.EACException;

public class a {

    /* renamed from: g  reason: collision with root package name */
    private static final byte[] f86991g = {0};

    /* renamed from: a  reason: collision with root package name */
    private l f86992a;

    /* renamed from: b  reason: collision with root package name */
    private d f86993b;

    /* renamed from: c  reason: collision with root package name */
    private k f86994c;

    /* renamed from: d  reason: collision with root package name */
    private k f86995d;

    /* renamed from: e  reason: collision with root package name */
    private e f86996e;

    /* renamed from: f  reason: collision with root package name */
    private f f86997f;

    public a(f fVar, l lVar, e eVar, d dVar, k kVar, k kVar2) {
        this.f86997f = fVar;
        this.f86992a = lVar;
        this.f86996e = eVar;
        this.f86993b = dVar;
        this.f86994c = kVar;
        this.f86995d = kVar2;
    }

    private c b() {
        return new c(new s1(41, f86991g), this.f86997f, this.f86992a, this.f86996e, this.f86993b, this.f86994c, this.f86995d);
    }

    public b a(b bVar) throws EACException {
        try {
            c b10 = b();
            OutputStream outputStream = bVar.getOutputStream();
            outputStream.write(b10.G(j.f96487a));
            outputStream.close();
            return new b(new org.bouncycastle.asn1.eac.a(b10, bVar.getSignature()));
        } catch (Exception e10) {
            throw new EACException("unable to process signature: " + e10.getMessage(), e10);
        }
    }
}
