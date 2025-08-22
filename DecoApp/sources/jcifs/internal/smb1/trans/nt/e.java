package jcifs.internal.smb1.trans.nt;

import java.io.IOException;
import jcifs.RuntimeCIFSException;
import jcifs.internal.dtyp.b;
import tl.g;
import wl.a;

public class e extends h {
    private b T1;

    public e(g gVar) {
        super(gVar);
    }

    /* access modifiers changed from: protected */
    public int l1(byte[] bArr, int i10, int i11) {
        if (getErrorCode() != 0) {
            return 4;
        }
        try {
            b bVar = new b();
            this.T1 = bVar;
            return (bVar.f(bArr, i10, i11) + i10) - i10;
        } catch (IOException e10) {
            throw new RuntimeCIFSException(e10.getMessage());
        }
    }

    /* access modifiers changed from: protected */
    public int m1(byte[] bArr, int i10, int i11) {
        this.f91104m0 = a.b(bArr, i10);
        return 4;
    }

    /* access modifiers changed from: protected */
    public int n1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    public String toString() {
        return new String("NtTransQuerySecurityResponse[" + super.toString() + "]");
    }

    /* access modifiers changed from: protected */
    public int v1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int w1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int x1(byte[] bArr, int i10) {
        return 0;
    }

    public final b y1() {
        return this.T1;
    }
}
