package jcifs.dcerpc.msrpc;

import java.io.IOException;
import jcifs.dcerpc.DcerpcException;
import jcifs.dcerpc.e;
import jcifs.dcerpc.k;
import jcifs.smb.SmbException;

public class s extends k.a implements AutoCloseable {

    /* renamed from: c  reason: collision with root package name */
    private final e f90735c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f90736d;

    public s(e eVar, String str, int i10) throws IOException {
        this.f90735c = eVar;
        str = str == null ? "\\\\" : str;
        try {
            eVar.D(new l(str, i10, this));
        } catch (DcerpcException e10) {
            if (e10.getErrorCode() == 469827586) {
                eVar.D(new k(str, i10, this));
            } else {
                throw e10;
            }
        }
        this.f90736d = true;
    }

    public synchronized void close() throws IOException {
        if (this.f90736d) {
            this.f90736d = false;
            j jVar = new j(this);
            this.f90735c.D(jVar);
            if (jVar.f90866g != 0) {
                throw new SmbException(jVar.f90866g, false);
            }
        }
    }
}
