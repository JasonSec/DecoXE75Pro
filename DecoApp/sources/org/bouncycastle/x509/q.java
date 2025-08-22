package org.bouncycastle.x509;

import java.util.ArrayList;
import java.util.Collection;

public class q implements s {

    /* renamed from: a  reason: collision with root package name */
    private Collection f102534a;

    public q(Collection collection) {
        if (collection != null) {
            this.f102534a = collection;
            return;
        }
        throw new NullPointerException("collection cannot be null");
    }

    public Collection a() {
        return new ArrayList(this.f102534a);
    }

    public Object clone() {
        return new q(this.f102534a);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("X509CollectionStoreParameters: [\n");
        stringBuffer.append("  collection: " + this.f102534a + "\n");
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
