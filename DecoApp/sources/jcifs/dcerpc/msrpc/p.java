package jcifs.dcerpc.msrpc;

import java.io.IOException;
import jcifs.dcerpc.msrpc.w;
import jcifs.internal.dtyp.a;
import jcifs.internal.dtyp.b;

public class p extends w.e {
    public p(String str, String str2) {
        super(str, str2, 502, new w.h());
        this.f90702a = 0;
        this.f90703b = 3;
    }

    public a[] D() throws IOException {
        w.h hVar = (w.h) this.f90924k;
        byte[] bArr = hVar.f90938j;
        if (bArr != null) {
            return new b(bArr, 0, hVar.f90937i).a();
        }
        return null;
    }
}
