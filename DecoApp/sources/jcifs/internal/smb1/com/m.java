package jcifs.internal.smb1.com;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import jcifs.RuntimeCIFSException;
import jcifs.internal.smb1.c;
import jcifs.util.f;
import tl.g;
import ul.k;

public class m extends c implements k {

    /* renamed from: t1  reason: collision with root package name */
    private final boolean f91153t1;

    /* renamed from: u1  reason: collision with root package name */
    private String[] f91154u1;

    public m(g gVar, boolean z10) {
        super(gVar, c.f91093l1);
        this.f91153t1 = z10;
        U0(gVar.q0());
        if (gVar.p().isSMB2()) {
            this.f91154u1 = new String[]{"SMB 2.???", "SMB 2.002"};
        } else if (gVar.p0().isSMB2()) {
            this.f91154u1 = new String[]{"NT LM 0.12", "SMB 2.???", "SMB 2.002"};
        } else {
            this.f91154u1 = new String[]{"NT LM 0.12"};
        }
    }

    /* access modifiers changed from: protected */
    public int K0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int M0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int a1(byte[] bArr, int i10) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        String[] strArr = this.f91154u1;
        int length = strArr.length;
        int i11 = 0;
        while (i11 < length) {
            String str = strArr[i11];
            byteArrayOutputStream.write(2);
            try {
                byteArrayOutputStream.write(f.e(str));
                byteArrayOutputStream.write(0);
                i11++;
            } catch (IOException e10) {
                throw new RuntimeCIFSException((Throwable) e10);
            }
        }
        System.arraycopy(byteArrayOutputStream.toByteArray(), 0, bArr, i10, byteArrayOutputStream.size());
        return byteArrayOutputStream.size();
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        return 0;
    }

    public boolean i() {
        return this.f91153t1;
    }

    public String toString() {
        return new String("SmbComNegotiate[" + super.toString() + ",wordCount=" + this.f91111t0 + ",dialects=NT LM 0.12]");
    }
}
