package ao;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.r;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.t;
import org.bouncycastle.util.a;
import org.bouncycastle.util.o;

public class f implements t {

    /* renamed from: a  reason: collision with root package name */
    private final s f22417a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f22418b;

    /* renamed from: c  reason: collision with root package name */
    private int f22419c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f22420d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f22421e;

    public f(s sVar) {
        this.f22417a = sVar;
        this.f22421e = new byte[sVar.e()];
    }

    public void a(r rVar) {
        if (rVar instanceof e) {
            e eVar = (e) rVar;
            this.f22418b = eVar.c();
            this.f22419c = eVar.b();
            this.f22420d = eVar.a();
            return;
        }
        throw new IllegalArgumentException("unkown parameters type");
    }

    public int b(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalArgumentException {
        if (i10 + i11 <= bArr.length) {
            s sVar = this.f22417a;
            byte[] bArr2 = this.f22418b;
            sVar.update(bArr2, 0, bArr2.length);
            int i12 = this.f22419c;
            this.f22419c = i12 + 1;
            byte[] k10 = o.k(i12);
            this.f22417a.update(k10, 0, k10.length);
            byte[] bArr3 = this.f22420d;
            if (bArr3 != null) {
                this.f22417a.update(bArr3, 0, bArr3.length);
            }
            this.f22417a.doFinal(this.f22421e, 0);
            System.arraycopy(this.f22421e, 0, bArr, i10, i11);
            a.n(this.f22421e);
            return i11;
        }
        throw new DataLengthException("output buffer too small");
    }

    public s c() {
        return this.f22417a;
    }
}
