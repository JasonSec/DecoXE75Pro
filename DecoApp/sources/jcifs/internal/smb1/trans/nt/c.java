package jcifs.internal.smb1.trans.nt;

import java.util.ArrayList;
import java.util.List;
import jcifs.internal.SMBProtocolDecodingException;
import tl.g;
import tl.n;
import ul.e;

public class c extends h implements e {
    private List<n> T1 = new ArrayList();

    public c(g gVar) {
        super(gVar);
    }

    public final List<n> V() {
        return this.T1;
    }

    /* access modifiers changed from: protected */
    public int l1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int m1(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
        a aVar = new a();
        int f10 = aVar.f(bArr, i10, i11) + i10;
        this.T1.add(aVar);
        int i12 = i10;
        while (aVar.d() > 0) {
            i12 += aVar.d();
            aVar = new a();
            f10 = aVar.f(bArr, i12, i11) + i12;
            this.T1.add(aVar);
        }
        return f10 - i10;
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
}
