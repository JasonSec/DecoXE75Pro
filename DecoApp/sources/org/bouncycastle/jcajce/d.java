package org.bouncycastle.jcajce;

import java.security.cert.CRL;
import java.util.Collection;
import org.bouncycastle.util.StoreException;
import org.bouncycastle.util.q;
import org.bouncycastle.util.s;

public interface d<T extends CRL> extends s<T> {
    Collection<T> b(q<T> qVar) throws StoreException;
}
