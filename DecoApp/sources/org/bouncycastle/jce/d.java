package org.bouncycastle.jce;

import java.security.cert.CertStoreParameters;
import java.util.Collection;

public class d implements CertStoreParameters {

    /* renamed from: a  reason: collision with root package name */
    private Collection f99525a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f99526b;

    public d(Collection collection) {
        this(collection, true);
    }

    public d(Collection collection, boolean z10) {
        this.f99525a = collection;
        this.f99526b = z10;
    }

    public Collection a() {
        return this.f99525a;
    }

    public boolean b() {
        return this.f99526b;
    }

    public Object clone() {
        return this;
    }
}
