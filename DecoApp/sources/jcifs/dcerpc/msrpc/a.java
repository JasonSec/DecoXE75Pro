package jcifs.dcerpc.msrpc;

import java.io.IOException;
import jcifs.dcerpc.e;
import jcifs.dcerpc.k;
import jcifs.smb.SmbException;

public class a extends k.a implements AutoCloseable {

    /* renamed from: c  reason: collision with root package name */
    private final e f90728c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f90729d;

    public a(e eVar, String str, int i10) throws IOException {
        this.f90728c = eVar;
        h hVar = new h(str == null ? "\\\\" : str, i10, this);
        eVar.D(hVar);
        if (hVar.f90774g == 0) {
            this.f90729d = true;
            return;
        }
        throw new SmbException(hVar.f90774g, false);
    }

    public synchronized void close() throws IOException {
        if (this.f90729d) {
            this.f90729d = false;
            g gVar = new g(this);
            this.f90728c.D(gVar);
            if (gVar.f90752g != 0) {
                throw new SmbException(gVar.f90752g, false);
            }
        }
    }
}
