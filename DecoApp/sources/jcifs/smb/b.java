package jcifs.smb;

import javax.security.auth.Subject;
import jcifs.CIFSException;
import tl.d;
import tl.h;

public interface b extends Cloneable, h {
    b clone();

    w createContext(d dVar, String str, String str2, byte[] bArr, boolean z10) throws SmbException;

    Subject getSubject();

    void refresh() throws CIFSException;
}
