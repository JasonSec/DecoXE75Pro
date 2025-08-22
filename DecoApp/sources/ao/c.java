package ao;

import java.io.IOException;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.q;
import org.bouncycastle.crypto.r;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.o;

public class c implements q {

    /* renamed from: a  reason: collision with root package name */
    private final s f22405a;

    /* renamed from: b  reason: collision with root package name */
    private y f22406b;

    /* renamed from: c  reason: collision with root package name */
    private int f22407c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f22408d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f22409e;

    public c(s sVar) {
        this.f22405a = sVar;
    }

    public void a(r rVar) {
        b bVar = (b) rVar;
        this.f22406b = bVar.a();
        this.f22407c = bVar.c();
        this.f22408d = bVar.d();
        this.f22409e = bVar.b();
    }

    public int b(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalArgumentException {
        boolean z10;
        byte[] bArr2 = bArr;
        int i12 = i11;
        int i13 = i10;
        if (bArr2.length - i12 >= i13) {
            long j10 = (long) i12;
            int e10 = this.f22405a.e();
            if (j10 <= 8589934591L) {
                long j11 = (long) e10;
                int i14 = (int) (((j10 + j11) - 1) / j11);
                byte[] bArr3 = new byte[this.f22405a.e()];
                int i15 = 0;
                int i16 = 0;
                int i17 = 1;
                while (i16 < i14) {
                    s sVar = this.f22405a;
                    byte[] bArr4 = this.f22408d;
                    sVar.update(bArr4, i15, bArr4.length);
                    i iVar = new i();
                    i iVar2 = new i();
                    iVar2.a(this.f22406b);
                    iVar2.a(new f2(o.k(i17)));
                    iVar.a(new j2(iVar2));
                    if (this.f22409e != null) {
                        z10 = true;
                        iVar.a(new n2(true, i15, (h) new f2(this.f22409e)));
                    } else {
                        z10 = true;
                    }
                    iVar.a(new n2(z10, 2, (h) new f2(o.k(this.f22407c))));
                    try {
                        byte[] G = new j2(iVar).G(j.f96487a);
                        this.f22405a.update(G, 0, G.length);
                        this.f22405a.doFinal(bArr3, 0);
                        if (i12 > e10) {
                            System.arraycopy(bArr3, 0, bArr2, i13, e10);
                            i13 += e10;
                            i12 -= e10;
                        } else {
                            System.arraycopy(bArr3, 0, bArr2, i13, i12);
                        }
                        i17++;
                        i16++;
                        i15 = 0;
                    } catch (IOException e11) {
                        throw new IllegalArgumentException("unable to encode parameter info: " + e11.getMessage());
                    }
                }
                this.f22405a.reset();
                return (int) j10;
            }
            throw new IllegalArgumentException("Output length too large");
        }
        throw new OutputLengthException("output buffer too small");
    }

    public s c() {
        return this.f22405a;
    }
}
