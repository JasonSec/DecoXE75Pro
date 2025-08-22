package jcifs.internal.smb2.notify;

import java.util.ArrayList;
import java.util.List;
import jcifs.internal.SMBProtocolDecodingException;
import jcifs.internal.smb2.d;
import tl.g;
import tl.n;
import ul.e;
import wl.a;

public class b extends d implements e {

    /* renamed from: n1  reason: collision with root package name */
    private List<n> f91571n1 = new ArrayList();

    public b(g gVar) {
        super(gVar);
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        return N0() != 268 && super.Q0();
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        if (a.a(bArr, i10) == 9) {
            int a10 = a.a(bArr, i10 + 2) + H0();
            int i11 = i10 + 4;
            int b10 = a.b(bArr, i11);
            jcifs.internal.smb1.trans.nt.a aVar = new jcifs.internal.smb1.trans.nt.a();
            int f10 = i11 + 4 + aVar.f(bArr, a10, b10);
            this.f91571n1.add(aVar);
            int i12 = a10;
            while (aVar.d() > 0 && f10 < a10 + b10) {
                i12 += aVar.d();
                aVar = new jcifs.internal.smb1.trans.nt.a();
                f10 = aVar.f(bArr, i12, b10) + i12;
                this.f91571n1.add(aVar);
            }
            return f10 - i10;
        }
        throw new SMBProtocolDecodingException("Expected structureSize = 9");
    }

    public List<n> V() {
        return this.f91571n1;
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        return 0;
    }
}
