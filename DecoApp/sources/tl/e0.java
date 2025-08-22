package tl;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import jcifs.CIFSException;

public interface e0 {
    d0 a(d dVar, b bVar, int i10, InetAddress inetAddress, int i11, String str, boolean z10, boolean z11);

    d0 b(d dVar, b bVar, int i10, boolean z10);

    d0 c(d dVar, b bVar, int i10, InetAddress inetAddress, int i11, String str, boolean z10);

    boolean close() throws CIFSException;

    byte[] d(d dVar, b bVar, int i10) throws CIFSException;

    byte[] e(d dVar, b bVar) throws CIFSException;

    void f(d dVar, b bVar) throws CIFSException;

    void g(d0 d0Var);

    d0 h(d dVar, String str, int i10, boolean z10, boolean z11) throws UnknownHostException, IOException;

    d0 i(d dVar, b bVar, int i10, boolean z10, boolean z11);

    void j(d dVar, b bVar, int i10) throws CIFSException;
}
