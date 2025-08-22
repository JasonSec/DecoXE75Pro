package jcifs.smb;

import java.io.IOException;
import jcifs.CIFSException;
import tl.c0;
import tl.d;
import tl.d0;
import tl.j;

public interface u0 extends d0 {
    boolean B1();

    boolean I3() throws IOException;

    j L3(d dVar, String str, String str2, String str3, int i10) throws CIFSException;

    boolean S1() throws SmbException;

    byte[] e1();

    boolean h1(boolean z10, boolean z11) throws IOException;

    boolean i() throws SmbException;

    c0 n3(d dVar, String str, String str2);

    int q3();

    boolean t() throws SmbException;

    c0 u3(d dVar);

    boolean w(int i10) throws SmbException;
}
