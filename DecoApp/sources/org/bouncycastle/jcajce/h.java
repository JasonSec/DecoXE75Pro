package org.bouncycastle.jcajce;

import java.security.cert.Certificate;
import java.util.Collection;
import org.bouncycastle.util.StoreException;
import org.bouncycastle.util.q;
import org.bouncycastle.util.s;

public interface h<T extends Certificate> extends s<T> {
    Collection<T> b(q<T> qVar) throws StoreException;
}
